package com.gdctjt.backstage.testdetect.testcheck;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegisterService;
import com.gdctjt.core.annotation.Ignore;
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
 * app试验检测模块
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/testcheck")
@AllArgsConstructor
@Api(value = "app试验检测模块",tags = "app试验检测模块")
public class TestCheckController extends BackController<TestCheck>
{
	private final ITestCheckService testCheckService;
	private final TaskRegisterService taskRegisterService;
	private final IDeptAuthorityService deptAuthorityService;


	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询", required = true),
			@ApiImplicitParam(name = "recordCode", value = "记录编号", required = true),
			@ApiImplicitParam(name = "status", value = "状态", required = true),
			@ApiImplicitParam(name = "tableName", value = "表名称", required = true),
			@ApiImplicitParam(name = "userNames", value = "检测人", required = true),
			@ApiImplicitParam(name = "recordDateStart", value = "记录日期-起", required = true),
			@ApiImplicitParam(name = "recordDateEnd", value = "记录日期-止", required = true)})
	public RestPageResult listJson(String search, String recordCode, String status, String tableName, String userNames,
								   Date recordDateStart, Date recordDateEnd, GridPageInfo gridPageInfo )
	{
		Page<TestCheck> page = testCheckService.listJson(search, recordCode, status, tableName, userNames, recordDateStart, recordDateEnd, buildPageRequest(gridPageInfo));
		return toList(page);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@Ignore
	@GetMapping(value = "taskList")
	@ApiOperation(value = "任务登记列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询")})
	public RestPageResult taskList(String search, GridPageInfo gridPageInfo)
	{
		List<String> deptIds = getDeptIds();
		List<String> deptIdList = deptAuthorityService.findByParentDeptIdIn(deptIds);
		String deptId = StrUtil.join(StrUtil.COMMA, deptIdList);
		Page<TaskRegister> page = taskRegisterService.listJson(search, null, null, deptId, null, null, null, buildPageRequest(gridPageInfo));
		return toList(page);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		TestCheck testCheck = new TestCheck();
		testCheck.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT);
		return toAddEdit(testCheck);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody TestCheck testCheck)
	{
		testCheck.setRecordDate(DateUtil.date());
		testCheckService.saveOrUpdate(testCheck);
		return toAddEdit(testCheck);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true)})
	public RestResult show(@NotBlank String id)
	{
		return edit(id);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true)})
	public RestResult edit(@NotBlank String id)
	{
		TestCheck testCheck = testCheckService.getOne(id);
		return toAddEdit(testCheck);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true)})
	public RestResult remove(@NotBlank String ids)
	{
		testCheckService.removeByIds(ids);
		return toOpSuccess();
	}
}
