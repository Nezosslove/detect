package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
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
import java.util.Arrays;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
@Validated
@RestController
@RequestMapping("/taskregister")
@AllArgsConstructor
@Api(value = "app任务登记模块",tags = "app任务登记模块")
public class TaskRegisterController extends BackController<TaskRegister>
{
    private final ITaskRegisterService taskRegisterService;
    private final IRecordReviewService recordReviewService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    public RestPageResult listJson(String search, String projectId, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        Page<TaskRegister> page = taskRegisterService.listJson(search, projectId, buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/listTaskRegister")
    @ApiOperation(value = "查询项目下的任务列表")
    public RestResult listTaskRegister(String projectId,String taskRegisterName)
    {
        List<TaskRegister> taskRegisterList = taskRegisterService.findByProjectIdAndTaskRegisterName(projectId,taskRegisterName);
        return toList(taskRegisterList);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        TaskRegister taskRegister = new TaskRegister();
        return toAddEdit(taskRegister);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@RequestBody TaskRegister register)
    {
        taskRegisterService.saveOrUpdate(register);
        return toOpSuccess();
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult show(@NotBlank String id)
    {
        return edit(id);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult edit(@NotBlank String id)
    {
        TaskRegister taskRegister = taskRegisterService.getOne(id);
        return toAddEdit(taskRegister);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true, paramType = "query")})
    public RestResult remove(@NotBlank String ids)
    {
        String[] idArr = ids.split(Util.str.COMMA);
        List<String> idList = Arrays.asList(idArr);
        if(recordReviewService.isExistRecordReview(idList))
        {
            return toOpFailure("任务已关联记录表，不能删除。");
        }
        taskRegisterService.removeByIds(ids);
        return toOpSuccess();
    }
}
