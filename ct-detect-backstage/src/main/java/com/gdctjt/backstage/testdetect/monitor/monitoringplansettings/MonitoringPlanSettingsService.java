package com.gdctjt.backstage.testdetect.monitor.monitoringplansettings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.validation.constraints.NotEmpty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.easycvr.channel.IChannelService;
import com.gdctjt.backstage.testdetect.floorarea.FloorAreaSetting;
import com.gdctjt.backstage.testdetect.floorarea.IFloorAreaSettingService;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.IVideoRecorderManagerService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.IChannelManagerService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;

import cn.hutool.core.collection.CollectionUtil;

/**
 * @ClassName: MonitoringPlanSettingsService
 * @Description: 监控平面图设置
 * @author durenniu
 * @date 2023-05-17 01:49:26
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class MonitoringPlanSettingsService extends BackService<MonitoringPlanSettings>
		implements IMonitoringPlanSettingsService
{

	@Autowired
	private MonitoringPlanSettingsRepository repository;
	@Autowired
	private ILaboratoryManagerService laboratoryManagerService;
	@Autowired
	private IFloorAreaSettingService floorAreaSettingService;
	@Autowired
	private IVideoRecorderManagerService videoRecorderManagerService;
	@Autowired
	private IChannelManagerService channelManagerService;
	@Autowired
	private IChannelService channelService;

	@Override
	public List<ZtreeEntity> getTree(List<String> rangDeptIdOriginList)
	{
		List<ZtreeEntity> ztreeEntityList = new ArrayList<ZtreeEntity>();
		List<String> zidList = new ArrayList<String>();
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(rangDeptIdOriginList);
		if (CollectionUtil.isNotEmpty(laboratoryManagerList))
		{
			// 只显示我有权限看到的场所。如果场所类型=监测项目，则只显示项目完成状态=未完成的。
			laboratoryManagerList = laboratoryManagerList.stream()
					.filter(o -> DetectConstant.LABORATORYMANAGER_LAB.equals(o.getType())
							|| (DetectConstant.LABORATORYMANAGER_MONITORING_PROJECT.equals(o.getType())
									&& DetectConstant.PROJECT_STATUS_UNCOMPLETE.equals(o.getProjectCompleteStatus())))
					.collect(Collectors.toList());
			if (CollectionUtil.isNotEmpty(laboratoryManagerList))
			{
				laboratoryManagerList = laboratoryManagerList.stream().sorted(Comparator.comparing(LaboratoryManager::getCreateDate)).collect(Collectors.toList());
				ZtreeEntity ztree = null;
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					ztree = laboratoryManager.toTypeZtree();
					if (!zidList.contains(ztree.getId()))
					{
						zidList.add(ztree.getId());
						ztreeEntityList.add(ztree);
					}
					ztree = laboratoryManager.toZtree();
					if (!zidList.contains(ztree.getId()))
					{
						zidList.add(ztree.getId());
						ztreeEntityList.add(ztree);
					}
				}
				List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId)
						.collect(Collectors.toList());
				List<FloorAreaSetting> floorAreaSettingList = floorAreaSettingService
						.findByLaboratoryManagerId(laboratoryManagerIdList);
				if (CollectionUtil.isNotEmpty(floorAreaSettingList))
				{
					List<String> floorAreaSettingIdList = floorAreaSettingList.stream().map(FloorAreaSetting::getId)
							.collect(Collectors.toList());
					List<MonitoringPlanSettings> monitoringPlanSettingList = repository
							.findByFloorAreaSettingIdInAndDelFlag(floorAreaSettingIdList, Constant.operate.YES);
					List<MonitoringPlanSettings> monitoringPlanSettingListSub = null;
					for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
					{
						ztree = floorAreaSetting.toZtree();
						if (!zidList.contains(ztree.getId()))
						{
							zidList.add(ztree.getId());
							monitoringPlanSettingListSub = monitoringPlanSettingList.stream()
									.filter(o -> o.getFloorAreaSettingId().equals(floorAreaSetting.getId()))
									.collect(Collectors.toList());
							ztree.setFlag(String.valueOf(monitoringPlanSettingListSub.size()));
							ztreeEntityList.add(ztree);
						}
					}
				}
			}
		}
		return ztreeEntityList;
	}

	@Override
	public List<VideoRecorderManager> getVideoRecorderManager(@NotEmpty String laboratoryManagerId)
	{
		List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService
				.findByLaboratoryManagerIdAndChannelManagerList(laboratoryManagerId);
		return videoRecorderManagerList;
	}

	@Override
	public List<MonitoringPlanSettings> list(@NotEmpty String floorAreaSettingId)
	{
		List<MonitoringPlanSettings> monitoringPlanSettingList = repository
				.findByFloorAreaSettingIdAndDelFlag(floorAreaSettingId, Constant.operate.YES);
		if (CollectionUtil.isNotEmpty(monitoringPlanSettingList))
		{
			List<String> videoRecorderManagerIdList = monitoringPlanSettingList.stream()
					.map(MonitoringPlanSettings::getVideoRecorderManagerId).collect(Collectors.toList());
			List<String> channelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getChannelId)
					.collect(Collectors.toList());
			List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService
					.findByIdIn(videoRecorderManagerIdList);
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoInfoByIdIn(channelIdList);
			for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
			{
				for (VideoRecorderManager videoRecorderManager : videoRecorderManagerList)
				{
					if (monitoringPlanSettings.getVideoRecorderManagerId().equals(videoRecorderManager.getId()))
					{
						monitoringPlanSettings.setVideoRecorderManagerName(videoRecorderManager.getName());
					}
				}
				for (ChannelManager channelManager : channelManagerList)
				{
					if (monitoringPlanSettings.getChannelId().equals(channelManager.getId()))
					{
						monitoringPlanSettings.setChannelName(channelManager.getChannelName());
						monitoringPlanSettings.setChannelManager(channelManager);
					}
				}
			}
		}

		return monitoringPlanSettingList;
	}

	@Override
	public List<ZtreeEntity> getSiteMonitoringTree(List<String> rangDeptIdOriginList)
	{
		List<ZtreeEntity> ztreeEntityList = new ArrayList<ZtreeEntity>();
		List<String> zidList = new ArrayList<String>();
		// 权限场所
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(rangDeptIdOriginList);
		if (CollectionUtil.isNotEmpty(laboratoryManagerList))
		{
			// 只显示我有权限看到的场所。如果场所类型=监测项目，则只显示项目完成状态=未完成的。
			laboratoryManagerList = laboratoryManagerList.stream()
					.filter(o -> DetectConstant.LABORATORYMANAGER_LAB.equals(o.getType())
							|| (DetectConstant.LABORATORYMANAGER_MONITORING_PROJECT.equals(o.getType())
									&& DetectConstant.PROJECT_STATUS_UNCOMPLETE.equals(o.getProjectCompleteStatus())))
					.collect(Collectors.toList());
			if (CollectionUtil.isNotEmpty(laboratoryManagerList))
			{
				laboratoryManagerList = laboratoryManagerList.stream().sorted(Comparator.comparing(LaboratoryManager::getCreateDate)).collect(Collectors.toList());
				// 获取场所关联的摄像机（通道）
				List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId)
						.collect(Collectors.toList());
				List<MonitoringPlanSettings> monitoringPlanSettingList = repository.findByLaboratoryManagerIdInAndDelFlag(laboratoryManagerIdList, Constant.operate.YES);
				// 通道信息
				List<String> channelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getChannelId).collect(Collectors.toList());
				List<ChannelManager> channelManagerList = channelManagerService.findByIdIn(channelIdList);
				// 通道在线状态
				for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
				{
					for (ChannelManager channelManager : channelManagerList)
					{
						if (monitoringPlanSettings.getChannelId().equals(channelManager.getId()))
						{
							monitoringPlanSettings.setChannelName(channelManager.getChannelName());
							monitoringPlanSettings.setIsOnline(channelManager.getIsOnline());
						}
					}
				}
				// 拼装ztree
				ZtreeEntity ztree = null;
				List<LaboratoryManager> laboratoryManagerSub = null;
				Integer size = 0;
				String path = "(0/0)";
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					// 拼装分类ztree
					ztree = laboratoryManager.toTypeZtree();
					if (!zidList.contains(ztree.getId()))
					{
						zidList.add(ztree.getId());
						// 设置数量
						laboratoryManagerSub = laboratoryManagerList.stream()
								.filter(o -> o.getType().equals(laboratoryManager.getType()))
								.collect(Collectors.toList());
						if (CollectionUtil.isNotEmpty(laboratoryManagerSub))
						{
							List<String> laboratoryManagerIdSubList = laboratoryManagerSub.stream()
									.map(LaboratoryManager::getId).collect(Collectors.toList());
							List<MonitoringPlanSettings> monitoringPlanSettingSub = monitoringPlanSettingList.stream()
									.filter(o -> laboratoryManagerIdSubList.contains(o.getLaboratoryManagerId()))
									.collect(Collectors.toList());
							if (CollectionUtil.isNotEmpty(monitoringPlanSettingSub))
							{
								size = monitoringPlanSettingSub.size();
								path = "(" + size + "/";
								monitoringPlanSettingSub = monitoringPlanSettingSub.stream()
										.filter(o -> Constant.operate.YES.equals(o.getIsOnline()))
										.collect(Collectors.toList());
								path += monitoringPlanSettingSub.size() + ")";
							}
							else 
							{
								path = "(0/0)";
							}
						}
						ztree.setText(ztree.getText() + path);
						ztreeEntityList.add(ztree);
					}
					// 封装场所
					ztree = laboratoryManager.toZtree();
					if (!zidList.contains(ztree.getId()))
					{
						zidList.add(ztree.getId());
						List<MonitoringPlanSettings> monitoringPlanSettingSub = monitoringPlanSettingList.stream()
								.filter(o -> laboratoryManager.getId().contains(o.getLaboratoryManagerId()))
								.collect(Collectors.toList());
						if (CollectionUtil.isNotEmpty(monitoringPlanSettingSub))
						{
							size = monitoringPlanSettingSub.size();
							path = "(" + size + "/";
							monitoringPlanSettingSub = monitoringPlanSettingSub.stream()
									.filter(o -> Constant.operate.YES.equals(o.getIsOnline()))
									.collect(Collectors.toList());
							path += monitoringPlanSettingSub.size() + ")";
						}
						else 
						{
							path = "(0/0)";
						}
						ztree.setText(ztree.getText() + path);
						ztreeEntityList.add(ztree);
					}
				}
				// 楼层区域
				List<FloorAreaSetting> floorAreaSettingList = floorAreaSettingService
						.findByLaboratoryManagerId(laboratoryManagerIdList);
				if (CollectionUtil.isNotEmpty(floorAreaSettingList))
				{
					List<MonitoringPlanSettings> monitoringPlanSettingListSub = null;
					for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
					{
						ztree = floorAreaSetting.toZtree();
						if (!zidList.contains(ztree.getId()))
						{
							zidList.add(ztree.getId());
							monitoringPlanSettingListSub = monitoringPlanSettingList.stream()
									.filter(o -> o.getFloorAreaSettingId().equals(floorAreaSetting.getId()))
									.collect(Collectors.toList());
							if (CollectionUtil.isNotEmpty(monitoringPlanSettingListSub))
							{
								size = monitoringPlanSettingListSub.size();
								path = "(" + size + "/";
								monitoringPlanSettingListSub = monitoringPlanSettingListSub.stream()
										.filter(o -> Constant.operate.YES.equals(o.getIsOnline()))
										.collect(Collectors.toList());
								path += monitoringPlanSettingListSub.size() + ")";
							}
							else 
							{
								path = "(0/0)";
							}
							ztree.setText(ztree.getText() + path);
							ztreeEntityList.add(ztree);
						}
					}
				}
			}
		}
		return ztreeEntityList;
	}

	@Override
	public List<MonitoringPlanSettings> siteMonitoringlist(@NotEmpty String floorAreaSettingId)
	{
		List<MonitoringPlanSettings> monitoringPlanSettingList = repository
				.findByFloorAreaSettingIdAndDelFlag(floorAreaSettingId, Constant.operate.YES);
		if (CollectionUtil.isNotEmpty(monitoringPlanSettingList))
		{
			List<String> videoRecorderManagerIdList = monitoringPlanSettingList.stream()
					.map(MonitoringPlanSettings::getVideoRecorderManagerId).collect(Collectors.toList());
			List<String> channelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getChannelId)
					.collect(Collectors.toList());
			List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService
					.findByIdIn(videoRecorderManagerIdList);
//			List<ChannelManager> channelManagerList = channelManagerService.findByIdIn(channelIdList);
			List<ChannelManager> channelManagerList = channelManagerService.findByVideoInfoByIdIn(channelIdList);
			for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
			{
				for (VideoRecorderManager videoRecorderManager : videoRecorderManagerList)
				{
					if (monitoringPlanSettings.getVideoRecorderManagerId().equals(videoRecorderManager.getId()))
					{
						monitoringPlanSettings.setVideoRecorderManagerName(videoRecorderManager.getName());
					}
				}
				for (ChannelManager channelManager : channelManagerList)
				{
					if (monitoringPlanSettings.getChannelId().equals(channelManager.getId()))
					{
						monitoringPlanSettings.setChannelName(channelManager.getChannelName());
						monitoringPlanSettings.setIsOnline(channelManager.getIsOnline());
						monitoringPlanSettings.setChannelManager(channelManager);
					}
				}
			}
		}
		return monitoringPlanSettingList;
	}

	@Override
	public List<MonitoringPlanSettings> findByLaboratoryManagerIdIn(List<String> laboratoryManagerId)
	{
		return repository.findByLaboratoryManagerIdInAndDelFlag(laboratoryManagerId, Constant.operate.YES);
	}

	@Override
	public List<LaboratoryManager> getAppList(List<String> rangDeptIdOriginList, String search)
	{
		// 权限场所
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdInAndDeptNameContaining(rangDeptIdOriginList, search);
		if(CollectionUtil.isNotEmpty(laboratoryManagerList)) 
		{
			//只显示我有权限看到的场所。如果场所类型=监测项目，则只显示项目完成状态=未完成的。
			laboratoryManagerList = laboratoryManagerList.stream().filter(o -> DetectConstant.LABORATORYMANAGER_LAB.equals(o.getType()) 
					|| (DetectConstant.LABORATORYMANAGER_MONITORING_PROJECT.equals(o.getType()) 
							&& DetectConstant.PROJECT_STATUS_UNCOMPLETE.equals(o.getProjectCompleteStatus()))).collect(Collectors.toList());
			if(CollectionUtil.isNotEmpty(laboratoryManagerList)) 
			{
				laboratoryManagerList = laboratoryManagerList.stream().sorted(Comparator.comparing(LaboratoryManager::getType).thenComparing(LaboratoryManager::getDeptName)).collect(Collectors.toList());
				List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
				// 楼层区域
				List<FloorAreaSetting> floorAreaSettingList = floorAreaSettingService.findByLaboratoryManagerId(laboratoryManagerIdList);
				List<String> floorAreaSettingIdList = floorAreaSettingList.stream().map(FloorAreaSetting::getId).collect(Collectors.toList());
				// 获取场所楼层关联的摄像机（通道）
				List<MonitoringPlanSettings> monitoringPlanSettingList = repository.findByFloorAreaSettingIdInAndDelFlag(floorAreaSettingIdList, Constant.operate.YES);
				// 通道信息
				List<String> channelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getChannelId).collect(Collectors.toList());
				List<ChannelManager> channelManagerList = channelManagerService.findByVideoInfoByIdIn(channelIdList);
				// 通道在线状态
				for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
				{
					for (ChannelManager channelManager : channelManagerList)
					{
						if(monitoringPlanSettings.getChannelId().equals(channelManager.getId())) 
						{
							monitoringPlanSettings.setChannelName(channelManager.getChannelName());
							monitoringPlanSettings.setIsOnline(channelManager.getIsOnline());
							monitoringPlanSettings.setChannelManager(channelManager);
						}
					}
				}
				// 设置楼层摄像头数据
				List<ChannelManager> channelManagerListSub = null;
				for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
				{
					channelManagerListSub = new ArrayList<ChannelManager>();
					for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
					{
						if(floorAreaSetting.getId().equals(monitoringPlanSettings.getFloorAreaSettingId())) 
						{
							for (ChannelManager channelManager : channelManagerList)
							{
								if(channelManager.getId().equals(monitoringPlanSettings.getChannelId())) 
								{
									channelManagerListSub.add(channelManager);
								}
							}
						}
					}
					if(CollectionUtil.isNotEmpty(channelManagerListSub)) 
					{
						channelManagerListSub = channelManagerListSub.stream().sorted(Comparator.comparing(ChannelManager::getChannelName)).collect(Collectors.toList());
					}
					floorAreaSetting.setChannelManagerList(channelManagerListSub);
				}
				// 设置场所楼层
				List<FloorAreaSetting> floorAreaSettingListSub = null;
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					floorAreaSettingListSub = new ArrayList<FloorAreaSetting>();
					for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
					{
						if(laboratoryManager.getId().equals(floorAreaSetting.getLaboratoryManagerId())) 
						{
							floorAreaSettingListSub.add(floorAreaSetting);
						}
					}
					laboratoryManager.setFloorAreaSettingList(floorAreaSettingListSub);
				}
				List<MonitoringPlanSettings> monitoringPlanSettingSub = null;
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					monitoringPlanSettingSub = monitoringPlanSettingList.stream().filter(o -> laboratoryManager.getId().contains(o.getLaboratoryManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(monitoringPlanSettingSub)) 
					{
						int size = monitoringPlanSettingSub.size();
						monitoringPlanSettingSub = monitoringPlanSettingSub.stream().filter(o -> Constant.operate.YES.equals(o.getIsOnline())).collect(Collectors.toList());
						laboratoryManager.setOnlineChannel(monitoringPlanSettingSub.size());
						laboratoryManager.setOffLineChannel(size - monitoringPlanSettingSub.size());
					}
					
				}
			}
			
		}
		return laboratoryManagerList;
	}

	@Override
	public List<EasycvrChannelVO> getVideoRecorderManager2(String laboratoryManagerId)
	{
		List<EasycvrChannelVO> list = null;
		List<Channel> channelList = channelService.findAllOrderByParentDeviceIdAsc();
		if (BaseUtils.blank.isNotBlank(channelList))
		{
			List<MonitoringPlanSettings> monitoringPlanSettingList = this.findByLaboratoryManagerIdIn(Arrays.asList(laboratoryManagerId));
			for (Channel channel : channelList)
			{
				channel.setSortChannelId(Long.valueOf(channel.getChannelID()));
				channel.setSortParentDeviceId(Long.valueOf(channel.getParentDeviceID()));
				if (CollectionUtil.isNotEmpty(monitoringPlanSettingList))
				{
					for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
					{						
						if (channel.getId().equals(monitoringPlanSettings.getEasycvrChannelId()))
						{
							channel.setIsUsed(Constant.operate.YES);
						}
					}
				}
			}
			List<Long> parentDeviceIDList = channelList.stream().sorted(Comparator.comparing(Channel::getSortParentDeviceId)).map(Channel::getSortParentDeviceId).distinct().collect(Collectors.toList());
			list = new ArrayList<>(parentDeviceIDList.size());
			Map<String, List<Channel>> map = channelList.stream().collect(Collectors.groupingBy(Channel::getParentDeviceID));
			for (Long parentDeviceID : parentDeviceIDList)
			{
				EasycvrChannelVO easycvrChannelVO = new EasycvrChannelVO();
				easycvrChannelVO.setParentDeviceID(String.valueOf(parentDeviceID));
				List<Channel> collect = map.get(String.valueOf(parentDeviceID)).stream().sorted(Comparator.comparing(Channel::getSortChannelId)).collect(Collectors.toList());
				easycvrChannelVO.setParentDeviceName(collect.get(0).getParentDeviceName());
				easycvrChannelVO.setChannelList(collect);
				list.add(easycvrChannelVO);
			}
		}
		return list;
	}

	@Override
	public List<MonitoringPlanSettings> list2(@NotEmpty String floorAreaSettingId)
	{
		List<MonitoringPlanSettings> monitoringPlanSettingList = repository
				.findByFloorAreaSettingIdAndDelFlag(floorAreaSettingId, Constant.operate.YES);
		if (CollectionUtil.isNotEmpty(monitoringPlanSettingList))
		{
			List<String> easycvrChannelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getEasycvrChannelId).collect(Collectors.toList());
			List<Channel> channelList = channelService.findByIdIn(easycvrChannelIdList);
			Map<String, Channel> map = null;
			if (BaseUtils.blank.isNotBlank(channelList))
			{
				map = channelList.stream().collect(Collectors.toMap(Channel::getChannelID, Function.identity()));
			}
			for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
			{
				if (BaseUtils.blank.isNotBlank(map) && map.containsKey(monitoringPlanSettings.getEasycvrChannelId()))
				{
					monitoringPlanSettings.setChannelName(map.get(monitoringPlanSettings.getEasycvrChannelId()).getName());
					monitoringPlanSettings.setEasycvrChannel(map.get(monitoringPlanSettings.getEasycvrChannelId()));
				}
			}
		}
		return monitoringPlanSettingList;
	}

	@Override
	public List<ZtreeEntity> getSiteMonitoringTree2(List<String> rangDeptIdOriginList)
	{
		List<ZtreeEntity> ztreeEntityList = new ArrayList<ZtreeEntity>();
		List<String> zidList = new ArrayList<String>();
		// 权限场所
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(rangDeptIdOriginList);
		if (CollectionUtil.isNotEmpty(laboratoryManagerList))
		{
			// 只显示我有权限看到的场所。如果场所类型=监测项目，则只显示项目完成状态=未完成的。
			laboratoryManagerList = laboratoryManagerList.stream()
					.filter(o -> DetectConstant.LABORATORYMANAGER_LAB.equals(o.getType())
							|| (DetectConstant.LABORATORYMANAGER_MONITORING_PROJECT.equals(o.getType())
									&& DetectConstant.PROJECT_STATUS_UNCOMPLETE.equals(o.getProjectCompleteStatus())))
					.collect(Collectors.toList());
			if (CollectionUtil.isNotEmpty(laboratoryManagerList))
			{
				laboratoryManagerList = laboratoryManagerList.stream().sorted(Comparator.comparing(LaboratoryManager::getCreateDate)).collect(Collectors.toList());
				// 获取场所关联的摄像机（通道）
				List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId)
						.collect(Collectors.toList());
				List<MonitoringPlanSettings> monitoringPlanSettingList = repository.findByLaboratoryManagerIdInAndDelFlag(laboratoryManagerIdList, Constant.operate.YES);
				// 通道信息
				List<String> esaycvrChannelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getEasycvrChannelId).collect(Collectors.toList());
				List<Channel> channelList = channelService.findByIdIn(esaycvrChannelIdList);
				Map<String, Channel> channelMap = null;
				if (BaseUtils.blank.isNotBlank(channelList))
				{
					channelMap = channelList.stream().collect(Collectors.toMap(Channel::getId, Function.identity()));
				}
				// 通道在线状态
				for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
				{
					if (BaseUtils.blank.isNotBlank(channelMap) && channelMap.containsKey(monitoringPlanSettings.getEasycvrChannelId()))
					{
						Channel channel = channelMap.get(monitoringPlanSettings.getEasycvrChannelId());
						monitoringPlanSettings.setIsOnline(channel.getOnline());
						monitoringPlanSettings.setChannelName(channel.getName());
						monitoringPlanSettings.setEasycvrChannel(channel);
					}
				}
				// 拼装ztree
				ZtreeEntity ztree = null;
				List<LaboratoryManager> laboratoryManagerSub = null;
				Integer size = 0;
				String path = "(监控0/在线0)";
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					// 拼装分类ztree
					ztree = laboratoryManager.toTypeZtree();
					if (!zidList.contains(ztree.getId()))
					{
						zidList.add(ztree.getId());
						// 设置数量
						laboratoryManagerSub = laboratoryManagerList.stream()
								.filter(o -> o.getType().equals(laboratoryManager.getType()))
								.collect(Collectors.toList());
						if (CollectionUtil.isNotEmpty(laboratoryManagerSub))
						{
							List<String> laboratoryManagerIdSubList = laboratoryManagerSub.stream()
									.map(LaboratoryManager::getId).collect(Collectors.toList());
							List<MonitoringPlanSettings> monitoringPlanSettingSub = monitoringPlanSettingList.stream()
									.filter(o -> laboratoryManagerIdSubList.contains(o.getLaboratoryManagerId()))
									.collect(Collectors.toList());
							if (CollectionUtil.isNotEmpty(monitoringPlanSettingSub))
							{
								size = monitoringPlanSettingSub.size();
								path = "(监控" + size + "/在线";
								monitoringPlanSettingSub = monitoringPlanSettingSub.stream()
										.filter(o -> Constant.operate.YES.equals(o.getIsOnline()))
										.collect(Collectors.toList());
								path += monitoringPlanSettingSub.size() + ")";
							}
							else 
							{
								path = "(监控0/在线0)";
							}
						}
						ztree.setText(ztree.getText() + path);
						ztreeEntityList.add(ztree);
					}
					// 封装场所
					ztree = laboratoryManager.toZtree();
					if (!zidList.contains(ztree.getId()))
					{
						zidList.add(ztree.getId());
						List<MonitoringPlanSettings> monitoringPlanSettingSub = monitoringPlanSettingList.stream()
								.filter(o -> laboratoryManager.getId().contains(o.getLaboratoryManagerId()))
								.collect(Collectors.toList());
						if (CollectionUtil.isNotEmpty(monitoringPlanSettingSub))
						{
							size = monitoringPlanSettingSub.size();
							path = "(监控" + size + "/在线";
							monitoringPlanSettingSub = monitoringPlanSettingSub.stream()
									.filter(o -> Constant.operate.YES.equals(o.getIsOnline()))
									.collect(Collectors.toList());
							path += monitoringPlanSettingSub.size() + ")";
						}
						else 
						{
							path = "(监控0/在线0)";
						}
						ztree.setText(ztree.getText() + path);
						ztreeEntityList.add(ztree);
					}
				}
				// 楼层区域
				List<FloorAreaSetting> floorAreaSettingList = floorAreaSettingService
						.findByLaboratoryManagerId(laboratoryManagerIdList);
				if (CollectionUtil.isNotEmpty(floorAreaSettingList))
				{
					List<MonitoringPlanSettings> monitoringPlanSettingListSub = null;
					for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
					{
						ztree = floorAreaSetting.toZtree();
						if (!zidList.contains(ztree.getId()))
						{
							zidList.add(ztree.getId());
							monitoringPlanSettingListSub = monitoringPlanSettingList.stream()
									.filter(o -> o.getFloorAreaSettingId().equals(floorAreaSetting.getId()))
									.collect(Collectors.toList());
							if (CollectionUtil.isNotEmpty(monitoringPlanSettingListSub))
							{
								size = monitoringPlanSettingListSub.size();
								path = "(监控" + size + "/在线";
								monitoringPlanSettingListSub = monitoringPlanSettingListSub.stream()
										.filter(o -> Constant.operate.YES.equals(o.getIsOnline()))
										.collect(Collectors.toList());
								path += monitoringPlanSettingListSub.size() + ")";
							}
							else 
							{
								path = "(监控0/在线0)";
							}
							ztree.setText(ztree.getText() + path);
							ztreeEntityList.add(ztree);
						}
					}
				}
			}
		}
		return ztreeEntityList;
	}

	@Override
	public List<LaboratoryManager> getAppList2(List<String> rangDeptIdOriginList, String search)
	{
		// 权限场所
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdInAndDeptNameContaining(rangDeptIdOriginList, search);
		if(CollectionUtil.isNotEmpty(laboratoryManagerList)) 
		{
			//只显示我有权限看到的场所。如果场所类型=监测项目，则只显示项目完成状态=未完成的。
			laboratoryManagerList = laboratoryManagerList.stream().filter(o -> DetectConstant.LABORATORYMANAGER_LAB.equals(o.getType()) 
					|| (DetectConstant.LABORATORYMANAGER_MONITORING_PROJECT.equals(o.getType()) 
							&& DetectConstant.PROJECT_STATUS_UNCOMPLETE.equals(o.getProjectCompleteStatus()))).collect(Collectors.toList());
			if(CollectionUtil.isNotEmpty(laboratoryManagerList)) 
			{
				laboratoryManagerList = laboratoryManagerList.stream().sorted(Comparator.comparing(LaboratoryManager::getType).thenComparing(LaboratoryManager::getDeptName)).collect(Collectors.toList());
				List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
				// 楼层区域
				List<FloorAreaSetting> floorAreaSettingList = floorAreaSettingService.findByLaboratoryManagerId(laboratoryManagerIdList);
				List<String> floorAreaSettingIdList = floorAreaSettingList.stream().map(FloorAreaSetting::getId).collect(Collectors.toList());
				// 获取场所楼层关联的摄像机（通道）
				List<MonitoringPlanSettings> monitoringPlanSettingList = repository.findByFloorAreaSettingIdInAndDelFlag(floorAreaSettingIdList, Constant.operate.YES);
				// 通道信息
				List<String> easycvrChannelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getEasycvrChannelId).collect(Collectors.toList());
				List<Channel> channelList = channelService.findByIdIn(easycvrChannelIdList);
				Map<String, Channel> channelMap = null;
				if (BaseUtils.blank.isNotBlank(channelList))
				{
					channelMap = channelList.stream().collect(Collectors.toMap(Channel::getId, Function.identity()));
				}
				// 通道在线状态
				for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
				{
					if (BaseUtils.blank.isNotBlank(channelMap) && channelMap.containsKey(monitoringPlanSettings.getEasycvrChannelId()))
					{
						Channel channel = channelMap.get(monitoringPlanSettings.getEasycvrChannelId());
						monitoringPlanSettings.setIsOnline(channel.getOnline());
						monitoringPlanSettings.setChannelName(channel.getName());
						monitoringPlanSettings.setEasycvrChannel(channel);
					}
				}
				// 设置楼层摄像头数据
				List<Channel> channelListSub = null;
				for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
				{
					channelListSub = new ArrayList<Channel>();
					for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
					{
						if(floorAreaSetting.getId().equals(monitoringPlanSettings.getFloorAreaSettingId())
								&& BaseUtils.blank.isNotBlank(channelList)) 
						{
							for (Channel channel : channelList)
							{
								if(channel.getId().equals(monitoringPlanSettings.getEasycvrChannelId())) 
								{
									channelListSub.add(channel);
								}
							}
						}
					}
					if(CollectionUtil.isNotEmpty(channelListSub)) 
					{
						channelListSub = channelListSub.stream().sorted(Comparator.comparing(Channel::getName)).collect(Collectors.toList());
					}
					floorAreaSetting.setChannelList(channelListSub);
				}
				// 设置场所楼层
				List<FloorAreaSetting> floorAreaSettingListSub = null;
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					floorAreaSettingListSub = new ArrayList<FloorAreaSetting>();
					for (FloorAreaSetting floorAreaSetting : floorAreaSettingList)
					{
						if(laboratoryManager.getId().equals(floorAreaSetting.getLaboratoryManagerId())) 
						{
							floorAreaSettingListSub.add(floorAreaSetting);
						}
					}
					laboratoryManager.setFloorAreaSettingList(floorAreaSettingListSub);
				}
				List<MonitoringPlanSettings> monitoringPlanSettingSub = null;
				for (LaboratoryManager laboratoryManager : laboratoryManagerList)
				{
					monitoringPlanSettingSub = monitoringPlanSettingList.stream().filter(o -> laboratoryManager.getId().contains(o.getLaboratoryManagerId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(monitoringPlanSettingSub)) 
					{
						int size = monitoringPlanSettingSub.size();
						monitoringPlanSettingSub = monitoringPlanSettingSub.stream().filter(o -> Constant.operate.YES.equals(o.getIsOnline())).collect(Collectors.toList());
						laboratoryManager.setOnlineChannel(monitoringPlanSettingSub.size());
						laboratoryManager.setOffLineChannel(size - monitoringPlanSettingSub.size());
					}
					
				}
			}
		}
		return laboratoryManagerList;
	}

	@Override
	public List<MonitoringPlanSettings> siteMonitoringlist2(@NotEmpty String floorAreaSettingId)
	{
		List<MonitoringPlanSettings> monitoringPlanSettingList = repository
				.findByFloorAreaSettingIdAndDelFlag(floorAreaSettingId, Constant.operate.YES);
		if (CollectionUtil.isNotEmpty(monitoringPlanSettingList))
		{
			List<String> easycvrChannelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getEasycvrChannelId)
					.collect(Collectors.toList());
			List<Channel> channelList = channelService.findByIdIn(easycvrChannelIdList);
			for (MonitoringPlanSettings monitoringPlanSettings : monitoringPlanSettingList)
			{
				for (Channel channel : channelList)
				{
					if (monitoringPlanSettings.getEasycvrChannelId().equals(channel.getId()))
					{
						monitoringPlanSettings.setChannelName(channel.getName());
						monitoringPlanSettings.setIsOnline(channel.getOnline());
						monitoringPlanSettings.setEasycvrChannel(channel);
					}
				}
			}
		}
		return monitoringPlanSettingList;
	}
}
