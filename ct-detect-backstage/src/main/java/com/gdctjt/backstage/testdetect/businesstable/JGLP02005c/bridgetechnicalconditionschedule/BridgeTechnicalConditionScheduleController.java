package com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg.CulvertTechnicalStatusImg;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.Map;

/**
 * JGLP02005c桥梁技术状况试验检测记录表Controller
 * @author qianxinghui
 * @date 2022/06/17 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/bridgetechnicalconditionschedule")
@AllArgsConstructor
@Api(value = "业务-桥梁技术状况试验检测记录表",tags = "业务-桥梁技术状况试验检测记录表")
public class BridgeTechnicalConditionScheduleController extends BackController<BridgeTechnicalConditionSchedule>
{
	private final IBridgeTechnicalConditionScheduleService bridgeTechnicalConditionScheduleService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		// 处理默认值信息
		BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule = getDefaultValueEntity();
		RecordUserVO recordUserVO = recordService.getDefaultData();
		ReviewUserVO reviewUserVO = reviewService.getDefaultData();
		Map<String, Object> extMap = new HashMap<>();
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule)
	{
		revise(bridgeTechnicalConditionSchedule);
		//保存中间表数据
		recordReviewTableService.save(bridgeTechnicalConditionSchedule.getRecordReviewId(), bridgeTechnicalConditionSchedule.getId(), BridgeTechnicalConditionSchedule.class.getSimpleName());
		//保存试验检测实体数据
		RecordReview recordReview = recordReviewService.getOne(bridgeTechnicalConditionSchedule.getRecordReviewId());
		recordReview.setDetection(bridgeTechnicalConditionSchedule.getDetection());
		recordReview.setReview(bridgeTechnicalConditionSchedule.getReview());
		recordReview.setRecord(bridgeTechnicalConditionSchedule.getRecord());
		// 获取修订信息
		RecordUserVO recordUserVO = recordService.getByBusKey(bridgeTechnicalConditionSchedule.getId());
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(bridgeTechnicalConditionSchedule.getId());
		Map<String, Object> extMap = getEditShowReviseMap(bridgeTechnicalConditionSchedule.getId());
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
	}

	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true, paramType = "query")})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		return edit(id);
	}

	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true, paramType = "query")})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule = bridgeTechnicalConditionScheduleService.getOne(id);
		RecordUserVO recordUserVO = recordService.getByBusKey(id);
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
	}
}
