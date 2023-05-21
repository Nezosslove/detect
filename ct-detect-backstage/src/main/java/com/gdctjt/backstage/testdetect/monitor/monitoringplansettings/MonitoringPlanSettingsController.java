package com.gdctjt.backstage.testdetect.monitor.monitoringplansettings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotEmpty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;

import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;

/**
 * @ClassName: MonitoringPlanSettingsController
 * @Description: 监控平面图设置
 * @author durenniu
 * @date 2023-05-17 04:33:38
 */
@SuppressWarnings("rawtypes")
@Validated
@RestController
@RequestMapping("/testdetect/monitoringplansettings")
@Api(value = "监控平面图设置", tags = "监控平面图设置")
public class MonitoringPlanSettingsController extends BackController<MonitoringPlanSettings>
{
	@Autowired
	private IMonitoringPlanSettingsService monitoringPlanSettingsService;
	@Autowired
	private ILaboratoryManagerService laboratoryManagerService;

	@PostMapping(value = "getTree")
	@ApiOperation(value = "获取左侧场所楼层区域")
	public RestResult getTree()
	{
		//获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
		List<ZtreeEntity> list = monitoringPlanSettingsService.getTree(rangDeptIdOriginList);
		Map<String, Object> extMap = new HashMap<String, Object>(1);
		extMap.put("list", list);
		return toOpExt(extMap);
	}

	@PostMapping(value = "getVideoRecorderManager")
	@ApiOperation(value = "获取场所录像机和通道")
	@ApiImplicitParams({@ApiImplicitParam(name = "deptId", value = "场所对应的部门Id", required = true)})
	public RestResult getVideoRecorderManager(@NotEmpty @RequestParam String deptId)
	{
		List<VideoRecorderManager> list = monitoringPlanSettingsService.getVideoRecorderManager(deptId);
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(Arrays.asList(deptId));
		if(CollectionUtil.isNotEmpty(laboratoryManagerList)) 
		{
			List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
			List<MonitoringPlanSettings> monitoringPlanSettingList = monitoringPlanSettingsService.findByLaboratoryManagerIdIn(laboratoryManagerIdList);
			if(CollectionUtil.isNotEmpty(laboratoryManagerList)) 
			{
				List<String> channelIdList = monitoringPlanSettingList.stream().map(MonitoringPlanSettings::getChannelId).collect(Collectors.toList());
				List<ChannelManager> channelManagerList = null;
				for (VideoRecorderManager videoRecorderManager : list)
				{
					channelManagerList = videoRecorderManager.getChannelManagerList();
					if(CollectionUtil.isNotEmpty(channelManagerList)) 
					{
						for (ChannelManager channelManager : channelManagerList)
						{
							if(channelIdList.contains(channelManager.getId())) 
							{
								channelManager.setIsUsed(Constant.operate.YES);
							}
						}
					}
				}
			}
		}
		Map<String, Object> extMap = new HashMap<String, Object>(1);
		extMap.put("list", list);
		return toOpExt(extMap);
	}
	
	
	@PostMapping(value = "list")
	@ApiOperation(value = "获取已经配置的摄像机通道")
	@ApiImplicitParams({@ApiImplicitParam(name = "floorAreaSettingId", value = "通道Id", required = true)})
	public RestResult list(@NotEmpty @RequestParam String floorAreaSettingId)
	{
		List<MonitoringPlanSettings> list = monitoringPlanSettingsService.list(floorAreaSettingId);
		return toList(list);
	}
	
	
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody MonitoringPlanSettings monitoringPlanSettings)
	{
		monitoringPlanSettings = monitoringPlanSettingsService.saveOrUpdate(monitoringPlanSettings);
		return toOp(monitoringPlanSettings);
	}
	
	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	public RestResult remove(@RequestBody List<String> ids)
	{
		boolean result = this.monitoringPlanSettingsService.removeByIds(ids);
        return result ? toOpSuccess() : toOpFailure();
	}

}
