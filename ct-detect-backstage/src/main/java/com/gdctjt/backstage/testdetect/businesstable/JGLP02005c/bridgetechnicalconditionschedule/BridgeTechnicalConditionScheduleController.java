package com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionscheduledata.BridgeTechnicalConditionScheduleData;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.ISoilLimitMoistureService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoisture;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.List;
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

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		// 处理默认值信息
		BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule = getDefaultValueEntity();
		return toAddEdit(bridgeTechnicalConditionSchedule);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule)
	{
		revise(bridgeTechnicalConditionSchedule);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(bridgeTechnicalConditionSchedule.getId());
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
		RecordUserVO recordUser = recordService.getByBusKey(id);
		ReviewUserVO reviewUser = reviewService.getByBusKey(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		extMap.put("recordUser", recordUser);
		extMap.put("reviewUser", reviewUser);
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
	}
}
