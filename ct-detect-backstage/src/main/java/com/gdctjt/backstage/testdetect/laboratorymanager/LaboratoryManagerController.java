package com.gdctjt.backstage.testdetect.laboratorymanager;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 实验室信息管理 Controller
 * @author leiyunhong
 * @date 2023-02-20 11:41:45
 */
@Validated
@RestController
@RequestMapping("/laboratorymanager")
@AllArgsConstructor
@Api(value = "实验室信息管理模块",tags = "实验室信息管理模块")
public class LaboratoryManagerController extends BackController<LaboratoryManager>
{
    private final ILaboratoryManagerService laboratoryManagerService;
    private final IDeptAuthorityService deptAuthorityService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "deptName", value = "实验室名称"),
            @ApiImplicitParam(name = "location", value = "所在地")})
    public RestPageResult listJson(String deptName, String location, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        Page<LaboratoryManager> page = laboratoryManagerService.listJson(deptName, location, rangDeptIdOriginList, buildNativePageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        LaboratoryManager laboratoryManager = new LaboratoryManager();
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List deptAuthorityTree = this.deptAuthorityService.getDeptAuthorityTree(rangDeptIdOriginList, null);
        map.put("deptAuthorityTree", deptAuthorityTree);
        return toAddEditExt(laboratoryManager, map);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "实验室信息id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        LaboratoryManager laboratoryManager = this.laboratoryManagerService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List deptAuthorityTree = this.deptAuthorityService.getDeptAuthorityTree(rangDeptIdOriginList, null);
        map.put("deptAuthorityTree", deptAuthorityTree);
        return toAddEditExt(laboratoryManager, map);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "实验室信息id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        LaboratoryManager laboratoryManager = this.laboratoryManagerService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List deptAuthorityTree = this.deptAuthorityService.getDeptAuthorityTree(rangDeptIdOriginList, null);
        map.put("deptAuthorityTree", deptAuthorityTree);
        return toAddEditExt(laboratoryManager, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody LaboratoryManager laboratoryManager)
    {
        this.laboratoryManagerService.saveOrUpdate(laboratoryManager);
        return toOpSuccess();
    }

    @GetMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "实验室信息ids", required = true)})
    public RestResult remove(@NotBlank @RequestParam(value = "ids") String ids)
    {
        this.laboratoryManagerService.removeByIds(ids);
        return toOpSuccess();
    }
}
