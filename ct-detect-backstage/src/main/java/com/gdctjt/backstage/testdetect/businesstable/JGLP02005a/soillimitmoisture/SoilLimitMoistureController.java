package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.soillimitmoisture;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewService;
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
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/soillimitmoisture")
@AllArgsConstructor
@Api(value = "土的界限含水率试验检测表",tags = "土的界限含水率试验检测表")
public class SoilLimitMoistureController extends BackController<SoilLimitMoisture>
{
	private final ISoilLimitMoistureService soilLimitMoistureService;
	private final IRecordService recordService;
	private final IReviewService reviewService;

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		// 处理默认值信息
		SoilLimitMoisture soilLimitMoisture = getDefaultValueEntity();
		return toAddEdit(soilLimitMoisture);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody SoilLimitMoisture soilLimitMoisture)
	{
		revise(soilLimitMoisture);
		return toAddEdit(soilLimitMoisture);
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
		SoilLimitMoisture soilLimitMoisture = soilLimitMoistureService.getOne(id);
		RecordUser recordUser = recordService.getByBusKey(id);
		ReviewUser reviewUser = reviewService.getByBusKey(id);
		soilLimitMoisture.setRecordUser(recordUser);
		soilLimitMoisture.setReviewUser(reviewUser);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		return toAddEditExt(soilLimitMoisture, extMap);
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
		soilLimitMoistureService.removeByIds(ids);
		return toOpSuccess();
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "saveRecordUser")
	@ApiOperation(value = "保存记录人签名")
	public RestResult saveRecordUser(@RequestBody RecordUser recordUser)
	{
		recordUser.setClassName(SoilLimitMoisture.class.getSimpleName());
		revise(recordUser);
		return toAddEdit(recordUser);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "saveReviewUser")
	@ApiOperation(value = "保存复核人签名")
	public RestResult saveReviewUser(@RequestBody ReviewUser reviewUser)
	{
		reviewUser.setClassName(SoilLimitMoisture.class.getSimpleName());
		revise(reviewUser);
		return toAddEdit(reviewUser);
	}
}
