package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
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
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IRecordReviewTableService recordReviewTableService;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		// 处理默认值信息
		CementWaterCondense cementWaterCondense = getDefaultValueEntity();
		return toAddEdit(cementWaterCondense);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody CementWaterCondense cementWaterCondense)
	{
		revise(cementWaterCondense);
		//保存中间表数据
		recordReviewTableService.save(cementWaterCondense.getRecordReviewId(), cementWaterCondense.getId(), CementWaterCondense.class.getSimpleName());
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(cementWaterCondense.getId());
		return toAddEditExt(cementWaterCondense, extMap);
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
		CementWaterCondense cementWaterCondense = cementWaterCondenseService.getOne(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUser recordUser = recordService.getByBusKey(id);
		ReviewUser reviewUser = reviewService.getByBusKey(id);
		extMap.put("recordUser", recordUser);
		extMap.put("reviewUser", reviewUser);
		return toAddEditExt(cementWaterCondense, extMap);
	}

	@GetMapping("/recommend")
	@ApiOperation(value = "自动推荐")
	@ApiImplicitParams({@ApiImplicitParam(name = "fieldName", value = "字段名称", paramType ="query"),
			@ApiImplicitParam(name = "search", value = "搜索值", paramType ="query")})
	public RestResult recommend(@NotBlank String fieldName, String search)
	{
		return toList(cementWaterCondenseService.getRecommend(fieldName,search));
	}
}
