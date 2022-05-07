package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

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
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表 Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/cementwatercondense")
@AllArgsConstructor
@Api(value = "水泥标准稠度用水量、凝结时间试验检测记录表", tags = "水泥标准稠度用水量、凝结时间试验检测记录表")
public class CementWaterCondenseController extends BackController<CementWaterCondense> {
	private final ICementWaterCondenseService cementWaterCondenseService;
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
		CementWaterCondense cementWaterCondense = getDefaultValueEntity();
		return toAddEdit(cementWaterCondense);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody CementWaterCondense cementWaterCondense)
	{
		revise(cementWaterCondense);
		return toAddEdit(cementWaterCondense);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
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
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult edit(@NotBlank String id)
	{
		CementWaterCondense cementWaterCondense = cementWaterCondenseService.getOne(id);
		RecordUser recordUser = recordService.getByBusKey(id);
		ReviewUser reviewUser = reviewService.getByBusKey(id);
		cementWaterCondense.setRecordUser(recordUser);
		cementWaterCondense.setReviewUser(reviewUser);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		return toAddEditExt(cementWaterCondense, extMap);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
	public RestResult remove(@NotBlank String ids)
	{
		cementWaterCondenseService.removeByIds(ids);
		return toOpSuccess();
	}
}
