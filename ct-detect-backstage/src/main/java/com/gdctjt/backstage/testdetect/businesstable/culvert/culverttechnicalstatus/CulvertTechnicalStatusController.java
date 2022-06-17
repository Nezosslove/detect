package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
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
@RequestMapping("/businesstable/culverttechnicalstatus")
@AllArgsConstructor
@Api(value = "业务-涵洞技术状况试验检测记录表", tags = "业务-涵洞技术状况试验检测记录表")
public class CulvertTechnicalStatusController extends BackController<CulvertTechnicalStatus> {
	private final ICulvertTechnicalStatusService culvertTechnicalStatusService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		// 处理默认值信息
		CulvertTechnicalStatus culvertTechnicalStatus = getDefaultValueEntity();
		return toAddEdit(culvertTechnicalStatus);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody CulvertTechnicalStatus culvertTechnicalStatus)
	{
		revise(culvertTechnicalStatus);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(culvertTechnicalStatus.getId());
		return toAddEditExt(culvertTechnicalStatus, extMap);
	}

	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		return edit(id);
	}

	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		CulvertTechnicalStatus culvertTechnicalStatus = culvertTechnicalStatusService.getOne(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUser recordUser = recordService.getByBusKey(id);
		ReviewUser reviewUser = reviewService.getByBusKey(id);
		extMap.put("recordUser", recordUser);
		extMap.put("reviewUser", reviewUser);
		return toAddEditExt(culvertTechnicalStatus, extMap);
	}
}
