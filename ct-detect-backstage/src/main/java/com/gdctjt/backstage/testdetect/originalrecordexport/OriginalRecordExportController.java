package com.gdctjt.backstage.testdetect.originalrecordexport;

import cn.hutool.core.bean.BeanUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegisterService;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.OriginalRecordExportVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.constraints.NotBlank;

/**
 * 原始记录导出Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/testdetect/originalrecordexport")
@AllArgsConstructor
@Api(value = "原始记录导出模块",tags = "原始记录导出模块")
public class OriginalRecordExportController extends BackController<OriginalRecordExport>
{
	private final IOriginalRecordExportService originalRecordExportService;
	private final TaskRegisterService taskRegisterService;

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "projectName", value = "工程名称", required = true),
			@ApiImplicitParam(name = "trustDept", value = "委托单位", required = true),
			@ApiImplicitParam(name = "trustDate", value = "委托日期", required = true)})
	public RestPageResult listJson(String projectName, String trustDept, String trustDate, GridPageInfo gridPageInfo)
	{
		return toList(taskRegisterService.listJson(projectName, trustDept, trustDate, buildPageRequest(gridPageInfo)));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult<?> add()
	{
		OriginalRecordExport export = new OriginalRecordExport();
		return toAddEdit(export);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult<?> save(@RequestBody OriginalRecordExport export)
	{
		return toAddEdit(originalRecordExportService.saveOrUpdate(export));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> show(@NotBlank String id)
	{
		return edit(id);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> edit(@NotBlank String id)
	{
		return toAddEdit(originalRecordExportService.getOne(id));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "export")
	@ApiOperation(value = "导出")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> export(@NotBlank String id)
	{

		return null;
	}

	@GetMapping(value = "showReviseRecord")
	@ApiOperation(value = "查看修改痕迹")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult<?> showReviseRecord(@NotBlank String id)
	{
		return edit(id);
	}

	@PostMapping(value = "/feign/getOne")
	@ApiOperation(value = "报表获取数据")
	@ApiIgnore
	public RestResult<?> getOne(@NotBlank String id)
	{
		OriginalRecordExport originalRecordExport = originalRecordExportService.getOne(id);
		OriginalRecordExportVO originalRecordExportVO = new OriginalRecordExportVO();
		if(Util.blank.isNotBlank(originalRecordExport))
		{
			BeanUtil.copyProperties(originalRecordExport, originalRecordExportVO);
		}
		return RestResult.ok(originalRecordExportVO);
	}
}
