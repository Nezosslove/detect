package com.gdctjt.backstage.testdetect.videorecordermanager;

import java.util.*;
import java.util.stream.Collectors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.gdctjt.backstage.core.constant.VideoRecorderManagerConstant;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.IMonitoringObjectService;
import com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject.MonitoringObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.entity.HKChanStatusMessage.ChanStatus;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ISAPIUtil;
import com.gdctjt.backstage.core.util.SocketUtil;
import com.gdctjt.backstage.sys.bs.dictionary.Dictionary;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.easycvr.channel.IChannelService;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.monitor.monitoringplansettings.IMonitoringPlanSettingsService;
import com.gdctjt.backstage.testdetect.monitor.monitoringplansettings.MonitoringPlanSettings;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.IChannelManagerService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class VideoRecorderManagerService extends BackService<VideoRecorderManager> implements IVideoRecorderManagerService
{
	@Autowired
	@Lazy
	private IChannelManagerService channelManagerService;
	@Autowired
	private VideoRecorderManagerRepository repository;
	@Autowired
	private ILaboratoryManagerService laboratoryManagerService;
	@Autowired
	private IDictionaryService dictionaryService;
	@Autowired
	private IMonitoringObjectService monitoringObjectService;
	@Autowired
	private IMonitoringPlanSettingsService monitoringPlanSettingsService;
	@Autowired
	private IChannelService channelService;
	
	@Override
	public Page<VideoRecorderManager> listJson(String search, String laboratoryManagerName, String name, String ip, String brandModel, String modelNumber,
			List<String> laboratoryManagerIdList, Pageable pageable)
	{
		if (Util.blank.isBlank(laboratoryManagerIdList))
		{
			return new PageImpl<VideoRecorderManager>(new ArrayList<VideoRecorderManager>(0), pageable, 0);
		}
		StringBuffer condition = new StringBuffer();
		String collect = laboratoryManagerIdList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
		condition.append("laboratoryManagerId in (").append(collect).append(") and ");
		if (Util.blank.isNotBlank(laboratoryManagerName))
		{
			condition.append("laboratoryManagerName like '%").append(laboratoryManagerName).append("%' and ");
		}
		if (Util.blank.isNotBlank(name))
		{
			condition.append("name like '%").append(name).append("%' and ");
		}
		if (Util.blank.isNotBlank(ip))
		{
			condition.append("ip like '%").append(ip).append("%' and ");
		}
		if (Util.blank.isNotBlank(brandModel))
		{
			List<Dictionary> list = dictionaryService.listByValue("brandModel");
			if (Util.blank.isNotBlank(list))
			{
				Map<String, String> map = list.stream().collect(Collectors.toMap(Dictionary::getDisplayName, Dictionary::getDisplayValue));
				brandModel = map.getOrDefault(brandModel, brandModel);
			}
			condition.append("brandModel like '%").append(brandModel).append("%' and ");
		}
		if (Util.blank.isNotBlank(modelNumber))
		{
			condition.append("modelNumber like '%").append(modelNumber).append("%' and ");
		}
		return this.fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public void removeVideoRecorderManager(@NotNull List<String> idList)
	{
		this.removeByIds(idList);
		List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdIn(idList);
		if (Util.blank.isNotBlank(channelManagerList))
		{
			List<String> channelManagerIdList = channelManagerList.stream().map(ChannelManager::getId).collect(Collectors.toList());
			channelManagerService.removeChannelManagerByIdList(channelManagerIdList);
		}
	}

	@Override
	public List<VideoRecorderManager> findIsOutMonitorListAndChannelManagerList(List<String> rangDeptIdOriginList)
	{
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(rangDeptIdOriginList);
        List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
		List<VideoRecorderManager> list = repository.findByLaboratoryManagerIdInAndIsOutMonitorAndDelFlag(laboratoryManagerIdList, Constant.operate.YES, Constant.operate.YES);
		if(CollectionUtil.isNotEmpty(list)) 
		{
			List<String> IdList = list.stream().map(VideoRecorderManager::getId).collect(Collectors.toList());
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdIn(IdList);
			if(CollectionUtil.isNotEmpty(channelManagerList)) 
			{
				List<ChannelManager> subList = null;
				for (VideoRecorderManager videoRecorderManager : list)
				{
					subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(subList)) 
					{
						subList = subList.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
					}
					videoRecorderManager.setChannelManagerList(subList);
				}
			}
		}
		return list;
	}

	@Override
	public List<VideoRecorderManager> findByLaboratoryManagerIdAndChannelManagerList(String laboratoryManagerId)
	{
		List<VideoRecorderManager> list = repository.findByLaboratoryManagerIdAndDelFlagOrderByCreateDateDesc(laboratoryManagerId, Constant.operate.YES);
		if(CollectionUtil.isNotEmpty(list)) 
		{
			List<String> IdList = list.stream().map(VideoRecorderManager::getId).collect(Collectors.toList());
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdIn(IdList);
			if(CollectionUtil.isNotEmpty(channelManagerList)) 
			{
				List<ChannelManager> subList = null;
				for (VideoRecorderManager videoRecorderManager : list)
				{
					subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(subList)) 
					{
						subList = subList.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
					}
					videoRecorderManager.setChannelManagerList(subList);
				}
			}
		}
		return list;
	}
	
	@Override
	public List<VideoRecorderManager> findByIdIn(List<String> idList)
	{
		return repository.findByIdInAndDelFlag(idList, Constant.operate.YES);
	}
	
	@Override
	public List<VideoRecorderManager> getChannelTree(List<String> laboratoryManagerIdList)
	{
		List<VideoRecorderManager> list = repository.findByLaboratoryManagerIdInAndDelFlagOrderByCreateDateDesc(laboratoryManagerIdList, Constant.operate.YES);
		if(CollectionUtil.isNotEmpty(list)) 
		{
			List<String> IdList = list.stream().map(VideoRecorderManager::getId).collect(Collectors.toList());
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdIn(IdList);
			if(CollectionUtil.isNotEmpty(channelManagerList)) 
			{
				List<ChannelManager> subList = null;
				for (VideoRecorderManager videoRecorderManager : list)
				{
					// 离线的录像机，显示灰色，并且不显示其下级通道列表
					if (Constant.entity.NO.equals(videoRecorderManager.getIsOnline()))
					{
						continue;
					}
					Integer channelNum = 0;
					Integer channelOlineNum = 0;
					subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(subList)) 
					{
						channelNum = subList.size();
						subList = subList.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
						// 判断通道是否在线
						for (ChannelManager channelManager : subList)
						{
							if (Constant.entity.YES.equals(channelManager.getIsOnline()))
							{
								channelOlineNum++;
							}
						}
					}
					videoRecorderManager.setChannelManagerList(subList);
					videoRecorderManager.setChannelNum(channelNum);
					videoRecorderManager.setChannelOlineNum(channelOlineNum);
				}
			}
		}
		return list;
	}

	@Override
	public List<VideoRecorderManager> getInstrumentChannelTree(List<String> deptIdList, String instrumentId, Boolean isPlayback)
	{
		List<VideoRecorderManager> videoRecorderManagerList = new ArrayList<>();
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(deptIdList);
		if (Util.blank.isBlank(laboratoryManagerList))
		{
			return new ArrayList<>(0);
		}
		// 设备关联通道
		List<MonitoringObject> monitoringObjectList = this.monitoringObjectService.findByInstrumentIdIn(Collections.singletonList(instrumentId));
		// 没有关联通道返回空
		if (Util.blank.isBlank(monitoringObjectList))
		{
			return videoRecorderManagerList;
		}
		List<String> channelManagerIds = monitoringObjectList.stream().map(MonitoringObject::getChannelManagerId).collect(Collectors.toList());

		List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
		// 录像机按名称排序
		List<VideoRecorderManager> list = repository.findByLaboratoryManagerIdInAndDelFlagOrderByNameAsc(laboratoryManagerIdList, Constant.operate.YES);
		if(CollectionUtil.isNotEmpty(list))
		{
			List<String> IdList = list.stream().map(VideoRecorderManager::getId).collect(Collectors.toList());
			// 通道列表按通道号排序
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdInOrderByChannelCode(IdList);
			if(CollectionUtil.isNotEmpty(channelManagerList))
			{
				List<ChannelManager> subList = null;
				for (VideoRecorderManager videoRecorderManager : list)
				{
					subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId()) && channelManagerIds.contains(o.getId())).collect(Collectors.toList());
					// 不包含设备关联通道跳过
					if (CollectionUtil.isEmpty(subList))
					{
						continue;
					}
					// 离线的录像机，显示灰色，并且不显示其下级通道列表
					if (Constant.entity.NO.equals(videoRecorderManager.getIsOnline()))
					{
						continue;
					}
					Integer channelNum = 0;
					Integer channelOlineNum = 0;
					if(CollectionUtil.isNotEmpty(subList))
					{
						channelNum = subList.size();
						// 通道离线不影响回放
						if (!isPlayback)
						{
							subList = subList.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
							// 判断通道是否在线
							for (ChannelManager channelManager : subList)
							{
								if (Constant.entity.YES.equals(channelManager.getIsOnline()))
								{
									channelOlineNum++;
								}
							}
						}
					}
					videoRecorderManager.setChannelManagerList(subList);
					videoRecorderManager.setChannelNum(channelNum);
					videoRecorderManager.setChannelOlineNum(channelOlineNum);
					videoRecorderManagerList.add(videoRecorderManager);
				}
			}
		}
		return videoRecorderManagerList;
	}

	@Override
	public void updateIsOnline()
	{
		List<VideoRecorderManager> videoRecorderManagerList = repository.findAll();
		if (Util.blank.isNotBlank(videoRecorderManagerList))
		{
			List<String> IdList = videoRecorderManagerList.stream().map(VideoRecorderManager::getId).collect(Collectors.toList());
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdInOrderByChannelCode(IdList);
			for (VideoRecorderManager videoRecorderManager : videoRecorderManagerList)
			{
				// 判断录像机是否在线
				videoRecorderManager.setIsOnline(SocketUtil.online(videoRecorderManager.getIp(), videoRecorderManager.getPort()) ? Constant.entity.YES : Constant.entity.NO);
				List<ChannelManager> subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId())).collect(Collectors.toList());
				List<ChanStatus> chanStatuList = null;
				try
				{					
					if (!StrUtil.isNumeric(videoRecorderManager.getPort()) || VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH.equals(videoRecorderManager.getBrandModel()))
					{
						continue;
					}
					chanStatuList = ISAPIUtil.getAllChannelStatus(videoRecorderManager.getIp(), Integer.valueOf(videoRecorderManager.getPort()), videoRecorderManager.getUserName(), videoRecorderManager.getPassword());
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				Map<Integer, List<ChanStatus>> map = null;
				if (Util.blank.isNotBlank(chanStatuList))
				{
					map = chanStatuList.stream().collect(Collectors.groupingBy(ChanStatus::getChanNo));
				}
				// 判断通道是否在线
				for (ChannelManager channelManager : subList)
				{
					channelManager.setIsOnline(Util.blank.isNotBlank(map) && map.containsKey(Integer.valueOf(channelManager.getChannelCode())) && map.get(Integer.valueOf(channelManager.getChannelCode())).size() > 0 && map.get(Integer.valueOf(channelManager.getChannelCode())).get(0).getOnline() == 1? Constant.entity.YES : Constant.entity.NO);
				}
			}
			channelManagerService.batchUpdate(channelManagerList);
			this.batchUpdate(videoRecorderManagerList);
		}
		// 判断摄像头是否在线：开启经纬度
		channelManagerService.updateIsOnline();
	}
	
	@Override
	public List<ChannelManager> getVideoRecorderManager(String laboratoryManagerId)
	{
		List<ChannelManager> channelManagers = new ArrayList<>();
		List<VideoRecorderManager> videoRecorderManagerList = repository.findByLaboratoryManagerIdAndDelFlagOrderByCreateDateDesc(laboratoryManagerId, Constant.operate.YES);
		if(CollectionUtil.isNotEmpty(videoRecorderManagerList))
		{
			List<String> IdList = videoRecorderManagerList.stream().map(VideoRecorderManager::getId).collect(Collectors.toList());
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdIn(IdList);
			if(CollectionUtil.isNotEmpty(channelManagerList))
			{
				List<ChannelManager> subList;
				for (VideoRecorderManager videoRecorderManager : videoRecorderManagerList)
				{
					subList = channelManagerList.stream().filter(o -> videoRecorderManager.getId().equals(o.getVideoRecorderManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(subList))
					{
						subList = subList.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
					}
					for (ChannelManager channelManager : subList)
					{
						channelManager.setCodeStream(videoRecorderManager.getCodeStream());
						channelManager.setDevicePort(videoRecorderManager.getDevicePort());
						channelManager.setIp(videoRecorderManager.getIp());
						channelManager.setPassword(videoRecorderManager.getPassword());
						channelManager.setPort(videoRecorderManager.getPort());
						channelManager.setRtspPort(videoRecorderManager.getRtspPort());
						channelManager.setUserName(videoRecorderManager.getUserName());
					}
					channelManagers.addAll(subList);
				}
			}
		}
		return channelManagers;
	}

	@Override
	public VideoRecorderManager getOne(@NotBlank String id)
	{
		return repository.findById(id).orElse(new VideoRecorderManager());
	}

	@Override
	public List<String> findIdByLaboratoryManagerIdIn(List<String> laboratoryManagerIdList)
	{
		return repository.findIdByLaboratoryManagerIdInAndDelFlag(laboratoryManagerIdList, Constant.operate.YES);
	}

	@Override
	public List<Channel> getVideoRecorderManager2(String laboratoryManagerId)
	{
		List<Channel> resultList = null;
		List<MonitoringPlanSettings> monitoringPlanSettingList = monitoringPlanSettingsService.findByLaboratoryManagerIdIn(Arrays.asList(laboratoryManagerId));
		if(BaseUtils.blank.isNotBlank(monitoringPlanSettingList))
		{
			List<String> idList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getEasycvrChannelId).collect(Collectors.toList());
			resultList = channelService.findByIdIn(idList);
			if (BaseUtils.blank.isNotBlank(resultList))
			{
				// 按通道名称首字母排序、升序
				resultList = resultList.stream().sorted(Comparator.comparing(Channel::getName)).collect(Collectors.toList());
			}
		}
		return resultList;
	}
}
