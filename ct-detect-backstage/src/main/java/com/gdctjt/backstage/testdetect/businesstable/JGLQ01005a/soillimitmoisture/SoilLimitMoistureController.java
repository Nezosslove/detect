package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/soillimitmoisture")
@AllArgsConstructor
@Api(value = "土的界限含水率试验检测表",tags = "土的界限含水率试验检测表")
public class SoilLimitMoistureController extends BackController<SoilLimitMoisture>
{
	private final ISoilLimitMoistureService soilLimitMoistureService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		// 处理默认值信息
		SoilLimitMoisture soilLimitMoisture = getDefaultValueEntity();
		return toAddEdit(soilLimitMoisture);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody SoilLimitMoisture soilLimitMoisture)
	{
		revise(soilLimitMoisture);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(soilLimitMoisture.getId());
		return toAddEditExt(soilLimitMoisture, extMap);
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
		SoilLimitMoisture soilLimitMoisture = soilLimitMoistureService.getOne(id);
		RecordUser recordUser = recordService.getByBusKey(id);
		ReviewUser reviewUser = reviewService.getByBusKey(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		extMap.put("recordUser", recordUser);
		extMap.put("reviewUser", reviewUser);
		return toAddEditExt(soilLimitMoisture, extMap);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true, paramType = "query")})
	public RestResult remove(@NotBlank @RequestParam(value = "ids") String ids)
	{
		soilLimitMoistureService.removeByIds(ids);
		return toOpSuccess();
	}

	@GetMapping("/recommend")
	@ApiOperation(value = "自动推荐")
	@ApiImplicitParams({@ApiImplicitParam(name = "fieldName", value = "字段名称", paramType ="query"),
			@ApiImplicitParam(name = "search", value = "搜索值", paramType ="query")})
	public RestResult recommend(@NotBlank String fieldName, String search)
	{
		if(Util.str.startWith(fieldName, "boxNumber"))
		{
			List<String> fileNames = new ArrayList<>();
			String filed1 = "boxNumberFirst";
//			String filed2 = "boxNumberSecond";
			for (int i = 1;  i <= 6; i++) {
				fileNames.add(filed1 + i);
//				fileNames.add(filed2 + i);
			}
			return toList(soilLimitMoistureService.getRecommend(fileNames, search));
		}
		return toList(soilLimitMoistureService.getRecommend(fieldName,search));
	}
}
