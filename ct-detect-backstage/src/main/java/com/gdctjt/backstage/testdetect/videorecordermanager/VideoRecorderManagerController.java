package com.gdctjt.backstage.testdetect.videorecordermanager;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import springfox.documentation.annotations.ApiIgnore;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Validated
@RestController
@RequestMapping("/videorecordermanager")
@Api(value = "录像机管理",tags = "录像机管理")
public class VideoRecorderManagerController extends BackController<VideoRecorderManager>
{
	@Autowired
	private IVideoRecorderManagerService videoRecorderManagerService;
	@Autowired
	private IDictionaryService dictionaryService;
	@Autowired
	private ILaboratoryManagerService laboratoryManagerService;

    @PostMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "laboratoryManagerName", value = "场所名称"),
            @ApiImplicitParam(name = "name", value = "录像机名称"),
            @ApiImplicitParam(name = "ip", value = "ip地址"),
            @ApiImplicitParam(name = "brandModel", value = "品牌型号")})
    public RestPageResult listJson(String search, String laboratoryManagerName, String name, String ip, String brandModel, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(rangDeptIdOriginList);
        List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
        Page<VideoRecorderManager> page = videoRecorderManagerService.listJson(search, laboratoryManagerName, name, ip ,brandModel, laboratoryManagerIdList, buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @PostMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
    	Map<String, Object> map = new HashMap<String, Object>(1);
    	map.put("deptTree", getLaboratoryManagerTree());
    	VideoRecorderManager videoRecorderManager = new VideoRecorderManager();
    	// 取消默认值
//    	Map<String, List<Dictionary>> mapByValues = dictionaryService.getMapByValues(Arrays.asList(VideoRecorderManagerConstant.DIC_DEFAULT_DEVICE_PORT, VideoRecorderManagerConstant.DIC_DEFAULT_PORT));
//    	videoRecorderManager.setPort(mapByValues.get(VideoRecorderManagerConstant.DIC_DEFAULT_PORT).get(0).getDisplayValue());
//    	videoRecorderManager.setDevicePort(mapByValues.get(VideoRecorderManagerConstant.DIC_DEFAULT_DEVICE_PORT).get(0).getDisplayValue());
        return toAddEditExt(videoRecorderManager, map);
    }

    /**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月21日
	 * @return List<LaboratoryManager>
	 */
	private List<LaboratoryManager> getLaboratoryManagerTree()
	{
		List<String> deptIdList = getCurUserDeptAuthorityDeptId();
		List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(deptIdList);
		if (Util.blank.isNotBlank(laboratoryManagerList))
		{
			laboratoryManagerList = laboratoryManagerList.stream().sorted(Comparator.comparing(LaboratoryManager::getCreateDate).reversed()).collect(Collectors.toList());
		}
		return laboratoryManagerList;
	}

	@PostMapping(value = "/edit")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult edit(@NotBlank @RequestParam String id)
    {
    	VideoRecorderManager videoRecorderManager = this.videoRecorderManagerService.getOne(id);
    	System.err.println(videoRecorderManager.toString());
        Map<String, Object> map = new HashMap<String, Object>(1);
    	map.put("deptTree", getLaboratoryManagerTree());
        return toAddEditExt(videoRecorderManager, map);
    }

    @PostMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult show(@NotBlank @RequestParam String id)
    {
    	VideoRecorderManager videoRecorderManager = this.videoRecorderManagerService.getOne(id);
        Map<String, Object> map = new HashMap<String, Object>(1);
    	map.put("deptTree", getLaboratoryManagerTree());
        return toShowExt(videoRecorderManager, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody VideoRecorderManager videoRecorderManager)
    {
    	System.err.println(videoRecorderManager.toString());
    	videoRecorderManager = this.videoRecorderManagerService.saveOrUpdate(videoRecorderManager);
        return toOp(videoRecorderManager);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        this.videoRecorderManagerService.removeVideoRecorderManager(ids);
        return toOpSuccess();
    }
    
    @PostMapping(value = "/common/getChannelTree")
    @ApiOperation(value = "获取录像机及其通道树")
    public RestResult getChannelTree()
    {
    	List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
    	List<LaboratoryManager> laboratoryManagerList = laboratoryManagerService.findByDeptIdIn(rangDeptIdOriginList);
        List<String> laboratoryManagerIdList = laboratoryManagerList.stream().map(LaboratoryManager::getId).collect(Collectors.toList());
    	List<VideoRecorderManager> videoRecorderManagerList = videoRecorderManagerService.getChannelTree(laboratoryManagerIdList);
    	return toList(videoRecorderManagerList);
    }
    
    @PostMapping(value = "/feign/updateIsOnline")
    @ApiOperation(value = "定时任务：更新录像机和通道是否在线")
    @ApiIgnore
    public RestResult updateIsOnline()
    {
    	videoRecorderManagerService.updateIsOnline();
    	return  toOpSuccess();
    }
}
