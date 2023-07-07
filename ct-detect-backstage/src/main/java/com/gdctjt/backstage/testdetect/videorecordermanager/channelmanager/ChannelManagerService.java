package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;


import java.net.HttpCookie;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.constant.DetectRedisConstant;
import com.gdctjt.backstage.core.hikvision.vo.GPSDataVO;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.WvpApiUtil;
import com.gdctjt.backstage.properties.WvpConfigPropertier;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.IVideoRecorderManagerService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.IMonitoringObjectService;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.MonitoringObject;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;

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
            	this.delStreamProxy(channelManager.getId());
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

	@Async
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
    	// 直播：rtsp://admin:Ct123456@192.1.40.221:554/Streaming/Channels/102
    	// 回放：rtsp://admin:Ct123456@192.1.40.221:554/Streaming/tracks/101?starttime={}&endtime={}
    	String url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/Streaming/Channels/" + channelCode + "0" + codeStream;
//    	if (isPlayback)
//		{			
//    		url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/Streaming/tracks/" +  channelCode + "0" + codeStream + "?starttime={}&endtime={}";
//		}
//    	else 
//    	{
//		}
        // 录像机管理id
        app = Util.blank.isBlank(app) ? channelManager.getVideoRecorderManagerId() : app;
        // 通道id
        stream = Util.blank.isBlank(stream) ? channelManager.getId() : stream;
        return WvpApiUtil.saveStreamProxy(address, saveApi, httpCookie, wvpConfigPropertier.getMediaServerId(), app, stream, stream, url);
	}

	@Async
	@Override
	public boolean delStreamProxy(String id)
	{
		ChannelManager channelManager = this.getOne(id);
		String address = wvpConfigPropertier.getAddress();
	    String delApi = wvpConfigPropertier.getDelApi();
	    HttpCookie httpCookie = WvpApiUtil.login(address, wvpConfigPropertier.getLoginApi(), wvpConfigPropertier.getUsername(), wvpConfigPropertier.getPassword());
		return WvpApiUtil.delStreamProxy(address, delApi, httpCookie, channelManager.getVideoRecorderManagerId(), channelManager.getId());
	}

	@Override
	public void removeChannelManagerByIdList(@NotNull List<String> idList)
	{
		monitoringObjectService.removeByChannelManagerIdIn(idList);
		this.removeByIds(idList);
		// 删除拉流代理
		for (String id : idList)
		{
			this.delStreamProxy(id);
		}
	}

	@Override
	public List<ChannelManager> findByVideoRecorderManagerIdIn(@NotNull List<String> videoRecorderManagerIdList)
	{
		return channelManagerRepository.findByVideoRecorderManagerIdInAndDelFlagOrderByChannelName(videoRecorderManagerIdList, Constant.entity.YES);
	}

//	@Override
//	public String live(@NotBlank String id)
//	{
//		ChannelManager channelManager = this.getOne(id);
//		HttpServletRequest request = Util.request.getRequest();
//        Enumeration<String> headerNames = request.getHeaderNames();
//        String mediaServerAddress = wvpConfigPropertier.getMediaServerIntranetAddress();
//        boolean isHostIp = false;
//        while (headerNames.hasMoreElements())
//        {
//            String hostIp = headerNames.nextElement();
//            if ("outerip".equalsIgnoreCase(hostIp))
//            {
//                isHostIp = true;
//                break;
//            }
//        }
//        if (isHostIp)
//        {
//            String hostIp = Util.request.getRequest().getHeader("outerIp");
//            if (wvpConfigPropertier.getMediaServerPublicAddress().contains(hostIp))
//            {
//                mediaServerAddress = wvpConfigPropertier.getMediaServerPublicAddress();
//            }
//        }
//        // 媒体服务器地址 + 桥梁id + 流id + .flv
//        String videoUrl = mediaServerAddress + StrUtil.SLASH + channelManager.getVideoRecorderManagerId() + StrUtil.SLASH + channelManager.getId() + ".flv";
//        return videoUrl;
//	}

//	@Override
//	public String playback(@NotBlank String id, String userId, LocalDateTime startTime, LocalDateTime endTime)
//	{
//		/**
//		 * rtsp://username:password@<ip>:<port>/Streaming/tracks/<id>(?starttime=...&endtime=...)
//		 */
//		// 2、保存现在的流
//		
//		// 3、获取摄像头播放地址
//		return null;
//	}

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
    	// 回放：rtsp://admin:Ct123456@192.1.40.221:554/Streaming/tracks/101?starttime={}&endtime={}
    	String url = "rtsp://" + userName + ":" + password + "@" + ip + ":" + rtsp + "/Streaming/tracks/" +  channelCode + "0" + streamCode + "?starttime={}&endtime={}";
        // 录像机管理id
        app = Util.blank.isBlank(app) ? channelManager.getVideoRecorderManagerId() : app;
        // 通道id
        stream = Util.blank.isBlank(stream) ? channelManager.getId() : stream;
        ZoneId zoneId = ZoneId.systemDefault();
        Date startDate = Date.from(startTime.atZone(zoneId).toInstant());
        Date endDate = Date.from(endTime.atZone(zoneId).toInstant());
        return WvpApiUtil.saveTracksProxy(address, saveApi, httpCookie, wvpConfigPropertier.getMediaServerId(), app + "-playback", stream + "-" + userId, stream, url, startDate, endDate);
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
}
