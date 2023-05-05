package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.Map;

/**
 * JGLP05017桥梁技术状况试验检测记录表Controller
 * @author qianxinghui
 * @date 2022/06/17 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/bridgetechnicalconditionrow")
@AllArgsConstructor
@Api(value = "业务-桥梁技术状况试验检测记录表行数据",tags = "业务-桥梁技术状况试验检测行数据")
public class BridgeTechnicalConditionRowController extends BackController<BridgeTechnicalConditionRow>
{
	private final IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService;
	private final IBridgeTechnicalConditionService bridgeTechnicalConditionService;

	@GetMapping(value = "addRow")
	@ApiOperation(value = "新增行")
	public RestResult addRow(@NotBlank @RequestParam("recordReviewId") String recordReviewId, @NotBlank @RequestParam("rowParentId") String rowParentId)
	{
		BridgeTechnicalConditionRow bridgeTechnicalConditionRow = this.bridgeTechnicalConditionRowService.addRow(recordReviewId, rowParentId);
		return toAddEdit(bridgeTechnicalConditionRow);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody BridgeTechnicalConditionRow bridgeTechnicalConditionRow)
	{
		bridgeTechnicalConditionService.updateTotalPage(bridgeTechnicalConditionRow.getRecordReviewId(),bridgeTechnicalConditionRow.getRowParentId());
		revise(bridgeTechnicalConditionRow);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(bridgeTechnicalConditionRow.getId());
		return toAddEditExt(bridgeTechnicalConditionRow, extMap);
	}
}
