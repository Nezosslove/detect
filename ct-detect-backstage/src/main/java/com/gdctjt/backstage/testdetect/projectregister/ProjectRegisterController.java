package com.gdctjt.backstage.testdetect.projectregister;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.gdctjt.backstage.core.config.ExcelExportStylerColor;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.testdetect.originalrecordexport.IOriginalRecordExportService;
import com.gdctjt.backstage.testdetect.projectregisterdept.IProjectRegisterDeptService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegisterExcelForm;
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
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.*;

/**
 * app项目登记Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/projectregister")
@AllArgsConstructor
@Api(value = "app项目登记模块",tags = "app项目登记模块")
public class ProjectRegisterController extends BackController<ProjectRegister>
{
	private final IProjectRegisterService projectRegisterService;
	private final IDeptService deptService;
	private final IProjectRegisterDeptService projectRegisterDeptService;
	private final IOriginalRecordExportService originalRecordExportService;
	private final ITaskRegisterService taskRegisterService;
	private final IRecordReviewService recordReviewService;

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
		Page<ProjectRegister> page = projectRegisterService.listJson(search, projectName, trustDept, searchDeptIds, trustDateStart, trustDateEnd, createBy, getDeptIds(), buildPageRequest(gridPageInfo));
		//机构数据
		Map<String, Object> extMap = new HashMap<>();
		extMap.putAll(deptService.getTree(null));
		return toListExt(page, extMap);
	}

	@GetMapping(value = "/listProjectRegister")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询")})
	public RestPageResult listJson(String search, GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("trustDate");
			gridPageInfo.setDirection(Constant.sortDirection.DESC);
		}
		Page<ProjectRegister> page = projectRegisterService.listProjectRegister(search, getDeptIds(), buildPageRequest(gridPageInfo));
		//机构数据
		Map<String, Object> extMap = new HashMap<>();
		extMap.putAll(deptService.getTree(null));
		return toListExt(page, extMap);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		ProjectRegister projectRegister = new ProjectRegister();
		projectRegister.setTrustDate(Util.date.date());
		//机构数据
		Map<String, Object> extMap = new HashMap<>(deptService.getTree(null));
		return toAddEditExt(projectRegister, extMap);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody ProjectRegister register)
	{
		projectRegisterService.save(register);
		// 同步保存至原始记录导出模块
		originalRecordExportService.saveByProjectRegister(register);
		// 同步项目名称到试验检测表
		recordReviewService.updateProjectName(register.getId(),register.getProjectName());
		// 同步项目名称到任务表
		taskRegisterService.updateProjectName(register.getId(),register.getProjectName());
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
		ProjectRegister projectRegister = projectRegisterService.getOne(id);
		Map<String, String> taskRegisterDeptInfoMap = projectRegisterDeptService.getProjcetRegisterDeptInfo(id);
		projectRegister.setDeptIds(taskRegisterDeptInfoMap.get("deptIds"));
		projectRegister.setDeptNames(taskRegisterDeptInfoMap.get("deptNames"));
		//机构数据
		Map<String, Object> extMap = new HashMap<>(deptService.getTree(null));
		return toAddEditExt(projectRegister, extMap);
	}

	@PostMapping(value = "/remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true, paramType = "query")})
	public RestResult remove(@NotBlank String ids)
	{
		String[] idArr = ids.split(Util.str.COMMA);
		List<String> idList = Arrays.asList(idArr);
		// T023143 优化项目登记，去除限制条件，删除项目时同时删除项目关联任务、记录表和记录表修改痕迹
//		if(taskRegisterService.isExistTaskRegister(idList))
//		{
//			return toOpFailure("项目已关联任务，不能删除。");
//		}
		projectRegisterService.removeByIds(ids);
		projectRegisterDeptService.removeByProjectRegisterIdIn(idList);
		taskRegisterService.deleteByProjectRegisterIds(idList);
		return toOpSuccess();
	}

	@GetMapping(value = "/searchTrustDept")
	@ApiOperation(value = "模糊搜索委托单位")
	@ApiImplicitParams({@ApiImplicitParam(name = "trustDept", value = "委托单位", paramType = "query")})
	public RestResult searchTrustDept(String trustDept)
	{
		List<String> trustDeptList = projectRegisterService.searchTrustDept(trustDept);
		return toList(trustDeptList);
	}

	@PostMapping("/exportTask")
	@ApiOperation(value = "导出任务")
	@ApiImplicitParams({@ApiImplicitParam(name = "projectId", value = "项目id", paramType = "string")})
	public ResponseEntity<byte[]> exportTask(@NotBlank String projectId) throws IOException
	{
		// 导出项目任务数据
		Workbook workbook;
		ExportParams exportParams = new ExportParams(null, null, "任务列表");
		exportParams.setStyle(ExcelExportStylerColor.class);
		List<TaskRegisterExcelForm> list = taskRegisterService.getExcelFormByProjectId(projectId);
		workbook = ExcelExportUtil.exportExcel(exportParams, TaskRegisterExcelForm.class, list);
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		workbook.write(os);
		byte[] b = os.toByteArray();
		String title = projectRegisterService.getNameById(projectId) + "任务列表";
		String fileName = URLEncoder.encode(title + ".xls", "UTF-8");
		HttpHeaders headers = new HttpHeaders();
		// 任务模版
		headers.add("filename", fileName);
		List<String> exposeHeaders = new ArrayList<>();
		exposeHeaders.add("filename");
		headers.setAccessControlExposeHeaders(exposeHeaders);
		HttpStatus httpStatus = HttpStatus.OK;
		return new ResponseEntity<>(b, headers, httpStatus);
	}
}
