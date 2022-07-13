package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.testdetect.originalrecordexport.IOriginalRecordExportService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.taskregisterdept.ITaskRegisterDeptService;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * app任务登记Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/taskregister")
@AllArgsConstructor
@Api(value = "app任务登记模块",tags = "app任务登记模块")
public class TaskRegisterController extends BackController<TaskRegister>
{
	private final ITaskRegisterService taskRegisterService;
	private final IDeptService deptService;
	private final ITaskRegisterDeptService taskRegisterDeptService;
	private final IRecordReviewService recordReviewService;
	private final IOriginalRecordExportService originalRecordExportService;

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
			@ApiImplicitParam(name = "projectName", value = "工程名称"),
			@ApiImplicitParam(name = "trustDept", value = "委托单位"),
			@ApiImplicitParam(name = "searchDeptIds", value = "所属机构"),
			@ApiImplicitParam(name = "trustDateStart", value = "委托日期-起"),
			@ApiImplicitParam(name = "trustDateEnd", value = "委托日期-止"),
			@ApiImplicitParam(name = "createBy", value = "创建人")})
	public RestPageResult listJson(String search, String projectName, String trustDept, String searchDeptIds,
								   String trustDateStart, String trustDateEnd, String createBy, GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("trustDate");
			gridPageInfo.setDirection(Constant.sortDirection.DESC);
		}
		Page<TaskRegister> page = taskRegisterService.listJson(search, projectName, trustDept, searchDeptIds, trustDateStart, trustDateEnd, createBy, getDeptIds(), buildPageRequest(gridPageInfo));
		//机构数据
		Map<String, Object> extMap = new HashMap<>();
		extMap.putAll(deptService.getTree(null));
		return toListExt(page, extMap);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		TaskRegister taskRegister = new TaskRegister();
		taskRegister.setTrustDate(Util.date.date());
		//机构数据
		Map<String, Object> extMap = new HashMap<>(deptService.getTree(null));
		return toAddEditExt(taskRegister, extMap);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody TaskRegister register)
	{
		taskRegisterService.save(register);
		// 同步保存至原始记录导出模块
		originalRecordExportService.saveByTaskRegister(register);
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
		Map<String, String> taskRegisterDeptInfoMap = taskRegisterDeptService.getTaskRegisterDeptInfo(id);
		taskRegister.setDeptIds(taskRegisterDeptInfoMap.get("deptIds"));
		taskRegister.setDeptNames(taskRegisterDeptInfoMap.get("deptNames"));
		return toAddEdit(taskRegister);
	}

	@PostMapping(value = "/remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true, paramType = "query")})
	public RestResult remove(@NotBlank String ids)
	{
		taskRegisterService.removeByIds(ids);
		String[] idArr = ids.split(Util.str.COMMA);
		List<String> idList = Arrays.asList(idArr);
		taskRegisterDeptService.removeByTaskRegisterIdIn(idList);
		recordReviewService.removeByTaskRegisterIdIn(idList);
		return toOpSuccess();
	}

	@GetMapping(value = "/searchTrustDept")
	@ApiOperation(value = "模糊搜索委托单位")
	@ApiImplicitParams({@ApiImplicitParam(name = "trustDept", value = "委托单位", paramType = "query")})
	public RestResult searchTrustDept(String trustDept)
	{
		List<String> trustDeptList = taskRegisterService.searchTrustDept(trustDept);
		return toList(trustDeptList);
	}
}
