package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.constant.DetectRedisConstant;
import com.gdctjt.backstage.core.constant.PtzControlEnum;
import com.gdctjt.backstage.core.constant.VideoRecorderManagerConstant;
import com.gdctjt.backstage.core.dahuatech.netsdk.DHNetSDKClient;
import com.gdctjt.backstage.core.hikvision.netsdk.HCNetSDKClient;
import com.gdctjt.backstage.core.hikvision.vo.GPSDataVO;
import com.gdctjt.backstage.core.netsdkcommon.INetSDKService;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.WvpApiUtil;
import com.gdctjt.backstage.properties.WvpConfigPropertier;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.IVideoRecorderManagerService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.IMonitoringObjectService;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.MonitoringObject;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.File;
import java.net.HttpCookie;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 通道管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class ChannelManagerService extends BackService<ChannelManager> implements IChannelManagerService
{
	@Autowired
	private ChannelManagerRepository channelManagerRepository;
	@Autowired
	private IMonitoringObjectService monitoringObjectService;
	@Autowired
	private WvpConfigPropertier wvpConfigPropertier;
	@Autowired
	private IVideoRecorderManagerService videoRecorderManagerService;
	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	private ILaboratoryManagerService laboratoryManagerService;
	
	@Override
	public Page<ChannelManager> listJson(String search, Pageable pageable)
	{
		Page<ChannelManager> page = this.fuzzySearch(search, pageable, null, null, null);
		if (Util.blank.isNotBlank(page) && !page.getContent().isEmpty())
		{
			List<ChannelManager> channelManagerList = page.getContent();
			List<String> channelManagerIdList = channelManagerList.stream().map(ChannelManager::getId).collect(Collectors.toList());
			List<MonitoringObject> monitoringObjectList = monitoringObjectService.findByChannelManagerIdIn(channelManagerIdList);
			if (Util.blank.isNotBlank(monitoringObjectList))
			{
				Map<String, List<MonitoringObject>> map = monitoringObjectList.stream().collect(Collectors.groupingBy(MonitoringObject::getChannelManagerId));
				for (ChannelManager channelManager : channelManagerList)
				{
					String instrumentName = "";
					if (map.containsKey(channelManager.getId()))
					{
						instrumentName = map.get(channelManager.getId()).stream().map(MonitoringObject::getInstrumentName).collect(Collectors.joining("，"));
					}
					channelManager.setInstrumentName(instrumentName);
				}
			}
		}
		return page;
	}

	@Override
	public List<ChannelManager> findByVideoRecorderManagerId(@NotBlank String videoRecorderManagerId)
	{
		return channelManagerRepository.findByVideoRecorderManagerIdAndDelFlag(videoRecorderManagerId, Constant.entity.YES);
	}

	@Override
	public void save(ChannelManager channelManager)
	{
        boolean isUpdate = false;
        if (Util.blank.isNotBlank(channelManager.getId()))
        {
        	ChannelManager oldChannelManager = this.getOne(channelManager.getId());
            // 通道号改变，删除旧的，重新生成新的拉流代理
            if (!StrUtil.equals(oldChannelManager.getChannelCode(), channelManager.getChannelCode()))
            {
            	this.delStreamProxy(Collections.singletonList(channelManager.getId()));
                isUpdate = true;
            }
        }
        else 
        {
        	isUpdate = true;
		}
        List<String> instrumentIdList = channelManager.getInstrumentIdList();
        ChannelManager channelManager2 = this.saveOrUpdate(channelManager);
        monitoringObjectService.saveMonitoringObject(channelManager2, instrumentIdList);
        if (isUpdate)
        {
        	// 保存拉流代理
        	saveStreamProxy(channelManager2.getId(), null, null);
        }
	}

	// @Async
	@Override
	public boolean saveStreamProxy(String id, String app, String stream)
	{
		ChannelManager channelManager = this.getOne(id);
		VideoRecorderManager videoRecorderManager = videoRecorderManagerService.getOne(channelManager.getVideoRecorderManagerId());
		String address = wvpConfigPropertier.getAddress();
		HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
		// 账号
    	String userName = videoRecorderManager.getUserName();
    	// 密码
        String password = videoRecorderManager.getPassword();
        // ip
        String ip = videoRecorderManager.getIp();
        // 码流：主码流-1，子码流-2(回放地址仅支持主码流)
        String codeStream = videoRecorderManager.getCodeStream();
        // rtsp端口
        String rtsp = videoRecorderManager.getRtspPort();
        // 通道号
        String channelCode = channelManager.getChannelCode();
    	String saveApi = wvpConfigPropertier.getSaveApi();
    	// 海康直播：rtsp://admin:Ct123456@192.1.40.221:554/Streaming/Channels/102
    	String url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/Streaming/Channels/" + channelCode + "0" + codeStream;
		// 大华直播：rtsp://admin:calqgs168@192.1.40.221:554/cam/realmonitor?channel=1&subtype=0
		if (VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH.equals(videoRecorderManager.getBrandModel()))
		{
			// subtype: 码流类型，主码流为0（即subtype=0），辅码流为1（即subtype=1）
			codeStream = String.valueOf(Integer.parseInt(codeStream) - 1);
			url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/cam/realmonitor?channel=" + channelCode + "&subtype=" + codeStream;
		}
        // 录像机管理id
        app = Util.blank.isBlank(app) ? channelManager.getVideoRecorderManagerId() : app;
        // 通道id
        stream = Util.blank.isBlank(stream) ? channelManager.getId() : stream;
		// 先删除错误的拉流代理
		WvpApiUtil.delStreamProxy(address, wvpConfigPropertier.getDelApi(), httpCookie, app, stream);
		// 重新生成新的代理
        return WvpApiUtil.saveStreamProxy(address, saveApi, httpCookie, wvpConfigPropertier.getMediaServerId(), app, stream, stream, url);
	}

	// @Async
	@Override
	public boolean delStreamProxy(List<String> ids)
	{
		List<ChannelManager> channelManagerList = this.findByIdIn(ids);
		String address = wvpConfigPropertier.getAddress();
	    String delApi = wvpConfigPropertier.getDelApi();
	    String listApi = wvpConfigPropertier.getListApi();
	    HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
		List<WvpApiUtil.StreamProxyItem> streamProxyItemList = WvpApiUtil.listStreamProxy(address, listApi, httpCookie);
		Map<String, List<WvpApiUtil.StreamProxyItem>> appMap = streamProxyItemList.stream().collect(Collectors.groupingBy(WvpApiUtil.StreamProxyItem::getApp));
		for (ChannelManager channelManager : channelManagerList)
		{
			// 删除拉流代理
			WvpApiUtil.delStreamProxy(address, delApi, httpCookie, channelManager.getVideoRecorderManagerId(), channelManager.getId());
			// 删除回放代理
			if (appMap.containsKey(channelManager.getVideoRecorderManagerId() + "-playback"))
			{
				List<WvpApiUtil.StreamProxyItem> streamProxyItems = appMap.get(channelManager.getVideoRecorderManagerId() + "-playback").stream().filter(s -> s.getStream().contains(channelManager.getId())).collect(Collectors.toList());
				if (BaseUtils.blank.isNotBlank(streamProxyItems))
				{
					for (WvpApiUtil.StreamProxyItem streamProxyItem : streamProxyItems)
					{
						WvpApiUtil.delStreamProxy(address, delApi, httpCookie, streamProxyItem.getApp(), streamProxyItem.getStream());
					}
				}
			}
		}
		return true;
	}

	@Override
	public void removeChannelManagerByIdList(@NotNull List<String> idList)
	{
		monitoringObjectService.removeByChannelManagerIdIn(idList);
		// 删除拉流代理
		this.delStreamProxy(idList);
	}

	@Override
	public List<ChannelManager> findByVideoRecorderManagerIdIn(@NotNull List<String> videoRecorderManagerIdList)
	{
		return channelManagerRepository.findByVideoRecorderManagerIdInAndDelFlagOrderByChannelName(videoRecorderManagerIdList, Constant.entity.YES);
	}

	@Override
	public String live(@NotBlank String id)
	{
		ChannelManager channelManager = this.getOne(id);
		HttpServletRequest request = Util.request.getRequest();
		Enumeration<String> headerNames = request.getHeaderNames();
		String mediaServerAddress = wvpConfigPropertier.getMediaServerIntranetAddress();
		boolean isHostIp = false;
		while (headerNames.hasMoreElements())
		{
		   String hostIp = headerNames.nextElement();
		   if ("outerip".equalsIgnoreCase(hostIp))
		   {
			   isHostIp = true;
			   break;
		   }
		}
		if (isHostIp)
		{
		   String hostIp = Util.request.getRequest().getHeader("outerIp");
		   if (wvpConfigPropertier.getMediaServerPublicAddress().contains(hostIp))
		   {
			   mediaServerAddress = wvpConfigPropertier.getMediaServerPublicAddress();
		   }
		}
		// 媒体服务器地址 + 桥梁id + 流id + .flv
		String videoUrl = mediaServerAddress + StrUtil.SLASH + channelManager.getVideoRecorderManagerId() + StrUtil.SLASH + channelManager.getId() + ".flv";
		if (!Util.request.streamCheck(wvpConfigPropertier.getMediaServerIntranetAddress() + StrUtil.SLASH + channelManager.getVideoRecorderManagerId() + StrUtil.SLASH + channelManager.getId() + ".flv"))
		{
			// 播放地址检测失败，重新创建拉流地址
			this.saveStreamProxy(id, null, null);
		}
		return videoUrl;
	}

	@Override
	public String playback(@NotBlank String id, String userId, LocalDateTime startTime, LocalDateTime endTime)
	{
		ChannelManager channelManager = this.getOne(id);
		HttpServletRequest request = Util.request.getRequest();
		Enumeration<String> headerNames = request.getHeaderNames();
		String mediaServerAddress = wvpConfigPropertier.getMediaServerIntranetAddress();
		boolean isHostIp = false;
		while (headerNames.hasMoreElements())
		{
			String hostIp = headerNames.nextElement();
			if ("outerip".equalsIgnoreCase(hostIp))
			{
				isHostIp = true;
				break;
			}
		}
		if (isHostIp)
		{
			String hostIp = Util.request.getRequest().getHeader("outerIp");
			if (wvpConfigPropertier.getMediaServerPublicAddress().contains(hostIp))
			{
				mediaServerAddress = wvpConfigPropertier.getMediaServerPublicAddress();
			}
		}
		// 2、保存现在的流
		boolean b = this.savePlaybackStreamProxy(id, null, null, userId, startTime, endTime);
		// 3、获取摄像头播放地址
		return mediaServerAddress + StrUtil.SLASH + channelManager.getVideoRecorderManagerId() + "-playback" + StrUtil.SLASH + channelManager.getId() + "-" + userId + ".flv";
	}

	@Override
	public RestResult backList(String id, String startDate, String stopDate)
	{
		ChannelManager channelManager = this.getOne(id);
		Date startDateTime = DateUtil.parseDateTime(startDate);
		Date stopDateTime = DateUtil.parseDateTime(stopDate);
		VideoRecorderManager videoRecorderManager = this.videoRecorderManagerService.getOne(channelManager.getVideoRecorderManagerId());
		INetSDKService netSDKService = getSDKService(videoRecorderManager, channelManager);
		RestResult<?> restResult = netSDKService.getVideoRecordFileList(startDateTime, stopDateTime);
		netSDKService.destroy();
		return restResult;
	}

	@Override
	public boolean savePlaybackStreamProxy(String id, String app, String stream, String userId, LocalDateTime startTime, LocalDateTime endTime)
	{
		ChannelManager channelManager = this.getOne(id);
		VideoRecorderManager videoRecorderManager = videoRecorderManagerService.getOne(channelManager.getVideoRecorderManagerId());
		String address = wvpConfigPropertier.getAddress();
		HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
		// 账号
    	String userName = videoRecorderManager.getUserName();
    	// 密码
        String password = videoRecorderManager.getPassword();
        // ip
        String ip = videoRecorderManager.getIp();
        // 码流：主码流-1，子码流-2(回放地址仅支持主码流)
        String streamCode = "1";
        // rtsp端口
        String rtsp = videoRecorderManager.getRtspPort();
        // 通道号
        String channelCode = channelManager.getChannelCode();
    	String saveApi = wvpConfigPropertier.getSaveApi();
    	String delApi = wvpConfigPropertier.getDelApi();
    	// 回放：rtsp://admin:Ct123456@192.1.40.221:554/Streaming/tracks/101?starttime={}&endtime={}
    	String url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/Streaming/tracks/" +  channelCode + "0" + streamCode + "?starttime={}&endtime={}";
		// 大华：rtsp://admin:calqgs168@192.1.40.221:554/cam/playback?channel=1&subtype=0&starttime={}&endtime={}
		if (VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH.equals(videoRecorderManager.getBrandModel()))
		{
			url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/cam/playback?channel=" + channelCode + "&subtype=0" + "&starttime={}&endtime={}";
		}
        // 录像机管理id
        app = Util.blank.isBlank(app) ? channelManager.getVideoRecorderManagerId() : app;
        // 通道id
        stream = Util.blank.isBlank(stream) ? channelManager.getId() : stream;
        ZoneId zoneId = ZoneId.systemDefault();
        Date startDate = Date.from(startTime.atZone(zoneId).toInstant());
        Date endDate = Date.from(endTime.atZone(zoneId).toInstant());
		String streamId = stream + "-" + userId;
		// 删除旧的回放代理
		WvpApiUtil.delStreamProxy(address, delApi, httpCookie, app + "-playback", streamId);
        return WvpApiUtil.saveTracksProxy(address, saveApi, httpCookie, wvpConfigPropertier.getMediaServerId(), app + "-playback", streamId, IdUtil.fastSimpleUUID(), url, videoRecorderManager.getBrandModel(), startDate, endDate);
	}

	@Override
	public List<ChannelManager> findByIdIn(List<String> idList)
	{
		return channelManagerRepository.findByIdInAndDelFlag(idList, Constant.operate.YES);
	}

	@Override
	public List<ChannelManager> findByVideoInfoByIdIn(List<String> idList)
	{
		List<ChannelManager> channelManagerList = channelManagerRepository.findByIdInAndDelFlag(idList, Constant.operate.YES);
		if (Util.blank.isBlank(channelManagerList))
		{
			return channelManagerList;
		}
		List<String> videoRecorderManagerIdList = channelManagerList.stream().map(ChannelManager::getVideoRecorderManagerId).collect(Collectors.toList());
		List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.findByIdIn(videoRecorderManagerIdList);
		Map<String, VideoRecorderManager> videoMap = videoRecorderManagerList.stream().collect(Collectors.toMap(VideoRecorderManager::getId, Function.identity()));
		for (ChannelManager channelManager : channelManagerList)
		{
			VideoRecorderManager videoRecorderManager = videoMap.get(channelManager.getVideoRecorderManagerId());
			channelManager.setCodeStream(videoRecorderManager.getCodeStream());
			channelManager.setDevicePort(videoRecorderManager.getDevicePort());
			channelManager.setIp(videoRecorderManager.getIp());
			channelManager.setPassword(videoRecorderManager.getPassword());
			channelManager.setPort(videoRecorderManager.getPort());
			channelManager.setRtspPort(videoRecorderManager.getRtspPort());
			channelManager.setUserName(videoRecorderManager.getUserName());
			channelManager.setVideoName(videoRecorderManager.getName());
		}
		return channelManagerList;
	}

	@Override
	public List<ChannelManager> findByVideoRecorderManagerIdInOrderByChannelCode(List<String> videoRecorderManagerIdList)
	{
		return channelManagerRepository.findByVideoRecorderManagerIdInAndDelFlagOrderByChannelCode(videoRecorderManagerIdList, Constant.entity.YES);
	}

	@Override
	public void updateIsOnline()
	{
		List<ChannelManager> list = channelManagerRepository.findAll();
		String key = "";
		Long minute = 10L;
		for (ChannelManager channelManager : list)
		{
			key = DetectRedisConstant.VIDEO_CHANNEL_GPS_KEY + channelManager.getDeviceId();
			if(redisUtil.hasKey(key)) 
			{
				String jsonString = String.valueOf(redisUtil.get(key));
				GPSDataVO dataVO = JSONObject.parseObject(jsonString, GPSDataVO.class);
				channelManager.setLatitude(dataVO.getLatitude());
				channelManager.setLongitude(dataVO.getLongitude());
				channelManager.setDivisionEW(dataVO.getDivisionEW());
				channelManager.setDivisionNS(dataVO.getDivisionNS());
				long time1 = ChronoUnit.MINUTES.between(
						Instant.ofEpochMilli(DateUtil.parse(dataVO.getDateTime(), "yyyy-MM-dd HH:mm:ss").getTime()),
						Instant.ofEpochMilli(new Date().getTime()));
				if ((time1 >= 0 && time1 <= minute))
				{
					channelManager.setIsOnline(Constant.operate.YES);
				}
				else
				{
					channelManager.setIsOnline(Constant.operate.No);
				}
			}
			else if(Constant.operate.YES.equals(channelManager.getIsOnline()))
			{
				channelManager.setIsOnline(Constant.operate.YES);
			}
			else 
			{
				channelManager.setIsOnline(Constant.operate.No);
			}
		}
		this.batchUpdate(list);
	}
	
	@Override
	public ChannelManager getOne(@NotBlank String id)
	{
		return channelManagerRepository.findById(id).orElse(new ChannelManager());
	}

	@Override
	public List<String> getCurUserDeptAuthorityChannelManagerId(List<String> deptIdList)
	{
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(deptIdList);
        List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
        List<String> videoRecorderManagerIdList = videoRecorderManagerService.findIdByLaboratoryManagerIdIn(laboratoryManagerIdList);
		List<ChannelManager> channelManagerList = this.findByVideoRecorderManagerIdIn(videoRecorderManagerIdList);
        return channelManagerList.stream().map(ChannelManager::getId).collect(Collectors.toList());
	}
	@Override
	public RestResult<?> ptzControl(String id, String command, String stop)
	{
		ChannelManager channelManager = this.getOne(id);
		VideoRecorderManager videoRecorderManager = this.videoRecorderManagerService.getOne(channelManager.getVideoRecorderManagerId());
		INetSDKService netSDKService = getSDKService(videoRecorderManager, channelManager);
		RestResult<?> restResult = null;
		Integer value = PtzControlEnum.getCommand(videoRecorderManager.getBrandModel(), command);
		if (Util.blank.isBlank(value))
		{
			return RestResult.failure("云台控制命令错误");
		}
		if (Constant.operate.No.equals(stop))
		{
			restResult = netSDKService.controlStart(value, 3);
		}
		else
		{
			restResult = netSDKService.controlStop(value, 3);
		}
		netSDKService.destroy();
		return restResult;
	}

	@Override
	public INetSDKService getSDKService(VideoRecorderManager videoRecorderManager, ChannelManager channelManager)
	{
		String ip = videoRecorderManager.getIp();
		int port = Integer.parseInt(videoRecorderManager.getDevicePort());
		String userName = videoRecorderManager.getUserName();
		String password = videoRecorderManager.getPassword();
		int channelCode = Integer.parseInt(channelManager.getChannelCode());
		INetSDKService netSDKService = null;
		if (VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH.equals(videoRecorderManager.getBrandModel()))
		{
			netSDKService = new DHNetSDKClient(ip, port, userName, password, channelCode);
		}
		else
		{
			netSDKService = new HCNetSDKClient(ip, port, userName, password, channelCode);
		}
		return netSDKService;
	}

	@Override
	public Object getPic(String id)
	{
		ChannelManager channelManager = this.getOne(id);
		VideoRecorderManager videoRecorderManager = this.videoRecorderManagerService.getOne(channelManager.getVideoRecorderManagerId());
		INetSDKService netSDKService = this.getSDKService(videoRecorderManager, channelManager);
		String parentPath = Util.fileUtil.getFilePath() + File.separator + "pic" + File.separator;
		FileUtil.mkdir(parentPath);
		SimpleDateFormat sf = new SimpleDateFormat("yyyyMMddHHmmss");
		String newName = sf.format(new Date());
		String filePath = parentPath + newName + ".jpeg";
		RestResult<?> restResult = netSDKService.getPic(filePath);
		if (restResult.getCode() == RestCode.OK.getCode())
		{
			netSDKService.destroy();
			byte[] b = FileUtil.readBytes(filePath);
			String fileName = URLUtil.encode(DateUtil.format(LocalDateTime.now(), "yyyyMMddHHmmss") + ".jpeg", StandardCharsets.UTF_8);
			HttpHeaders headers = new HttpHeaders();
			headers.add("filename", fileName);
			List<String> exposeHeaders = new ArrayList<>();
			exposeHeaders.add("filename");
			headers.setAccessControlExposeHeaders(exposeHeaders);
			HttpStatus httpStatus = HttpStatus.OK;
			return new ResponseEntity<>(b, headers, httpStatus);
		}
		else
		{
			return restResult;
		}
	}
}
