package com.gdctjt.backstage.testdetect.monitormanager;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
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
 * 监控设备管理 Controller
 * @author leiyunhong
 * @date 2023-02-21 10:09:41
 */
@Validated
@RestController
@RequestMapping("/monitormanager")
@AllArgsConstructor
@Api(value = "监控设备管理模块",tags = "监控设备管理模块")
public class MonitorManagerController extends BackController<MonitorManager>
{
    private final IMonitorManagerService monitorManagerService;
    private final IDeptAuthorityService deptAuthorityService;
    private final ILaboratoryManagerService laboratoryManagerService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "deptName", value = "实验室名称"),
            @ApiImplicitParam(name = "name", value = "设备名称"),
            @ApiImplicitParam(name = "code", value = "设备编码"),
            @ApiImplicitParam(name = "location", value = "设备连接地址")})
    public RestPageResult listJson(String deptName, String name, String code, String location, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        Page<MonitorManager> page = monitorManagerService.listJson(deptName, name, code ,location, rangDeptIdOriginList, buildNativePageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        MonitorManager monitorManager = new MonitorManager();
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List<DictionaryData> deptList = this.laboratoryManagerService.dictList(rangDeptIdOriginList);
        map.put("deptList", deptList);
        return toAddEditExt(monitorManager, map);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "新增")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "监控设备管理id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        MonitorManager monitorManager = this.monitorManagerService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List<DictionaryData> deptList = this.laboratoryManagerService.dictList(rangDeptIdOriginList);
        map.put("deptList", deptList);
        return toAddEditExt(monitorManager, map);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "监控设备管理id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        MonitorManager monitorManager = this.monitorManagerService.getOne(id);
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        List<DictionaryData> deptList = this.laboratoryManagerService.dictList(rangDeptIdOriginList);
        map.put("deptList", deptList);
        return toAddEditExt(monitorManager, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody MonitorManager monitorManager)
    {
        this.monitorManagerService.saveMonitorManager(monitorManager);
        return toOpSuccess();
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "监控设备管理ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        this.monitorManagerService.removeMonitorManager(ids);
        return toOpSuccess();
    }

    @GetMapping(value = "/showVideo")
    @ApiOperation(value = "观看监控")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "监控设备管理id", required = true)})
    public RestResult showVideo(@NotBlank @RequestParam(value = "id") String id)
    {
        return toOp(this.monitorManagerService.getVideoUrl(id));
    }
}
