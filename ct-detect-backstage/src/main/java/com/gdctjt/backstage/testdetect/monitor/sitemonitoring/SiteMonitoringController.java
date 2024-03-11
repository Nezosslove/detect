package com.gdctjt.backstage.testdetect.monitor.sitemonitoring;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotEmpty;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.monitor.monitoringplansettings.IMonitoringPlanSettingsService;
import com.gdctjt.backstage.testdetect.monitor.monitoringplansettings.MonitoringPlanSettings;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;

/**
 * @ClassName: SiteMonitoringController
 * @Description: 场所监控一览
 * @author durenniu
 * @date 2023-05-18 11:33:51
 */
@SuppressWarnings("rawtypes")
@Validated
@RestController
@RequestMapping("/testdetect/sitemonitoring")
@Api(value = "场所监控一览", tags = "场所监控一览")
public class SiteMonitoringController extends BackController<MonitoringPlanSettings>
{
	@Autowired
	private IMonitoringPlanSettingsService monitoringPlanSettingsService;

	@PostMapping(value = "getTree")
	@ApiOperation(value = "获取左侧场所楼层区域")
	public RestResult getTree()
	{
		//获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
//		List<ZtreeEntity> list = monitoringPlanSettingsService.getSiteMonitoringTree(rangDeptIdOriginList);
		List<ZtreeEntity> list = monitoringPlanSettingsService.getSiteMonitoringTree2(rangDeptIdOriginList);
		Map<String, Object> extMap = new HashMap<String, Object>(1);
		extMap.put("list", list);
		return toOpExt(extMap);
	}
	
	
	@PostMapping(value = "getAppList")
	@ApiOperation(value = "获取左侧场所楼层区域")
	public RestResult getAppList(String search)
	{
		//获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
//		List<LaboratoryManager> list = monitoringPlanSettingsService.getAppList(rangDeptIdOriginList, search);
		List<LaboratoryManager> list = monitoringPlanSettingsService.getAppList2(rangDeptIdOriginList, search);
		Map<String, Object> extMap = new HashMap<String, Object>(1);
		extMap.put("list", list);
		return toOpExt(extMap);
	}

	
	@PostMapping(value = "list")
	@ApiOperation(value = "获取已经配置的摄像机通道")
	@ApiImplicitParams({@ApiImplicitParam(name = "floorAreaSettingId", value = "通道Id", required = true)})
	public RestResult list(@NotEmpty @RequestParam String floorAreaSettingId)
	{
//		List<MonitoringPlanSettings> list = monitoringPlanSettingsService.siteMonitoringlist(floorAreaSettingId);
		List<MonitoringPlanSettings> list = monitoringPlanSettingsService.siteMonitoringlist2(floorAreaSettingId);
		return toList(list);
	}
}
