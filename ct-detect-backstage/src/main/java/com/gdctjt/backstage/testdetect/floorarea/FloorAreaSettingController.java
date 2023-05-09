package com.gdctjt.backstage.testdetect.floorarea;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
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
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 楼层区域设置
 * @author liuxuxin
 * @date 2023-05-09 08:51:25
 */
@Validated
@RestController
@RequestMapping("/floorareasetting")
@AllArgsConstructor
@Api(value = "楼层区域设置模块",tags = "楼层区域设置模块")
public class FloorAreaSettingController extends BackController<FloorAreaSetting>
{
    private final IFloorAreaSettingService floorAreaSettingService;
    private final ILaboratoryManagerService laboratoryManagerService;
    private final IDeptAuthorityService deptAuthorityService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "name", value = "场所名称")
    })
    public RestPageResult listJson(String name, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> deptIds = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        Page<FloorAreaSetting> page = floorAreaSettingService.listJson(name, deptIds, buildNativePageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        FloorAreaSetting floorAreaSetting = new FloorAreaSetting();
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的场所信息
        List<String> deptIds = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List<LaboratoryManager> laboratoryManagerList = this.laboratoryManagerService.findByDeptIdIn(deptIds);
        map.put("laboratoryManagerList", laboratoryManagerList);
        return toAddEditExt(floorAreaSetting, map);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        FloorAreaSetting floorAreaSetting = this.floorAreaSettingService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的场所信息
        List<String> deptIds = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List<LaboratoryManager> laboratoryManagerList = this.laboratoryManagerService.findByDeptIdIn(deptIds);
        map.put("laboratoryManagerList", laboratoryManagerList);
        return toAddEditExt(floorAreaSetting, map);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        FloorAreaSetting floorAreaSetting = this.floorAreaSettingService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的场所信息
        List<String> deptIds = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List<LaboratoryManager> laboratoryManagerList = this.laboratoryManagerService.findByDeptIdIn(deptIds);
        map.put("laboratoryManagerList", laboratoryManagerList);
        return toAddEditExt(floorAreaSetting, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody FloorAreaSetting floorAreaSetting)
    {
        this.floorAreaSettingService.saveOrUpdate(floorAreaSetting);
        return toOpSuccess();
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        this.floorAreaSettingService.removeByIds(ids);
        return toOpSuccess();
    }
}
