package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.ICulvertTechnicalStatusService;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.Map;

/**
 * 涵洞技术状况试验检测记录表 Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/culverttechnicalstatusrow")
@AllArgsConstructor
@Api(value = "业务-涵洞技术状况试验检测记录表行数据", tags = "业务-涵洞技术状况试验检测记录表行数据")
public class CulvertTechnicalStatusRowController extends BackController<CulvertTechnicalStatusRow>
{
	private final ICulvertTechnicalStatusRowService culvertTechnicalStatusRowService;
	private final ICulvertTechnicalStatusService culvertTechnicalStatusService;

	@GetMapping(value = "addRow")
	@ApiOperation(value = "新增行")
	public RestResult addRow(@NotBlank @RequestParam("recordReviewId") String recordReviewId, @NotBlank @RequestParam("rowParentId") String rowParentId)
	{
		CulvertTechnicalStatusRow culvertTechnicalStatusRow = this.culvertTechnicalStatusRowService.addRow(recordReviewId, rowParentId);
		return toAddEdit(culvertTechnicalStatusRow);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody CulvertTechnicalStatusRow culvertTechnicalStatusRow)
	{
		culvertTechnicalStatusService.updateTotalPage(culvertTechnicalStatusRow.getRecordReviewId(),culvertTechnicalStatusRow.getRowParentId());
		revise(culvertTechnicalStatusRow);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(culvertTechnicalStatusRow.getId());
		return toAddEditExt(culvertTechnicalStatusRow, extMap);
	}
}
