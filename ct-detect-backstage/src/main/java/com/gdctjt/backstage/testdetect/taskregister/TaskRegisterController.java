package com.gdctjt.backstage.testdetect.taskregister;

import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.originalrecordexport.IOriginalRecordExportService;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.Date;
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
	private final IDeptAuthorityService deptAuthorityService;
	private final IOriginalRecordExportService originalRecordExportService;

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询", required = true),
			@ApiImplicitParam(name = "projectName", value = "工程名称", required = true),
			@ApiImplicitParam(name = "trustDept", value = "委托单位", required = true),
			@ApiImplicitParam(name = "deptIds", value = "所属机构", required = true),
			@ApiImplicitParam(name = "trustDateStart", value = "委托日期-起", required = true),
			@ApiImplicitParam(name = "trustDateEnd", value = "委托日期-止", required = true),
			@ApiImplicitParam(name = "createBy", value = "任务登记id", required = true)})
	public RestPageResult listJson(String search, String projectName, String trustDept, String deptIds,
								   Date trustDateStart, Date trustDateEnd, String createBy, GridPageInfo gridPageInfo )
	{
		Page<TaskRegister> page = taskRegisterService.listJson(search, projectName, trustDept, deptIds, trustDateStart, trustDateEnd, createBy, buildPageRequest(gridPageInfo));
		Map<String, Object> extMap = new HashMap<>();
		List<String> deptIdList = deptAuthorityService.findByParentDeptIdIn(getDeptIds());
		List<Dept> deptList = deptService.findByDeptIdIn(deptIdList);
		extMap.put("deptList", deptList);
		return toListExt(page, extMap);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		TaskRegister taskRegister = new TaskRegister();
		taskRegister.setTrustDate(DateUtil.date());
		return toAddEdit(taskRegister);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody TaskRegister register)
	{
		TaskRegister taskRegister = taskRegisterService.saveOrUpdate(register);
		// 同步保存至原始记录导出模块
		originalRecordExportService.saveByTaskRegister(register);
		return toAddEdit(taskRegister);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
	public RestResult show(@NotBlank String id)
	{
		return edit(id);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
	public RestResult edit(@NotBlank String id)
	{
		TaskRegister taskRegister = taskRegisterService.getOne(id);
		return toAddEdit(taskRegister);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true, paramType = "query")})
	public RestResult remove(@NotBlank String ids)
	{
		taskRegisterService.removeByIds(ids);
		return toOpSuccess();
	}
}
