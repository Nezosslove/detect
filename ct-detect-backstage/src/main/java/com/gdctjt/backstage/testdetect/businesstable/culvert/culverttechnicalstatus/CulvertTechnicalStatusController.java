package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import cn.hutool.core.util.StrUtil;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 涵洞技术状况试验检测记录表 Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/culverttechnicalstatus")
@AllArgsConstructor
@Api(value = "涵洞技术状况试验检测记录表", tags = "涵洞技术状况试验检测记录表")
public class CulvertTechnicalStatusController extends BackController<CulvertTechnicalStatus> {
	private final ICulvertTechnicalStatusService culvertTechnicalStatusService;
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
		CulvertTechnicalStatus culvertTechnicalStatus = getDefaultValueEntity();
		return toAddEdit(culvertTechnicalStatus);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody CulvertTechnicalStatus culvertTechnicalStatus)
	{
		revise(culvertTechnicalStatus);
		return toAddEdit(culvertTechnicalStatus);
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
		CulvertTechnicalStatus culvertTechnicalStatus = culvertTechnicalStatusService.getOne(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUser recordUser = recordService.getByBusKey(id);
		ReviewUser reviewUser = reviewService.getByBusKey(id);
		extMap.put("recordUser", recordUser);
		extMap.put("reviewUser", reviewUser);
		return toAddEditExt(culvertTechnicalStatus, extMap);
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
		culvertTechnicalStatusService.removeByIds(ids);
		return toOpSuccess();
	}

	/**
	 * 自动推荐
	 * @author zhangke
	 * @date 2021/5/29 9:47
	 */
	@GetMapping("/recommend")
	@ApiOperation(value = "自动推荐")
	@ApiImplicitParams({@ApiImplicitParam(name = "fieldName", value = "字段名称", paramType ="query"),
			@ApiImplicitParam(name = "search", value = "搜索值", paramType ="query")})
	public RestResult recommend(@NotBlank String fieldName, String search)
	{

		if(StrUtil.startWith(fieldName, "widthRow") || StrUtil.startWith(fieldName, "positionRow") || StrUtil.startWith(fieldName, "photoCodeRow") ||
				StrUtil.startWith(fieldName, "lengthRow") || StrUtil.startWith(fieldName, "imgCodeRow") || StrUtil.startWith(fieldName, "diseaseTypeRow") ||
				StrUtil.startWith(fieldName, "diseaseNumRow") || StrUtil.startWith(fieldName, "componentNameRow") || StrUtil.startWith(fieldName, "componentCodeRow") ||
				StrUtil.startWith(fieldName, "areaRow"))
		{
			List<String> fileNames = new ArrayList<>();
			String filed = fieldName.replaceAll("[\\d]+", "");
		  	for (int i = 1;  i <= 17; i++) {
				fileNames.add(filed + i);
		  	}
			return toList(culvertTechnicalStatusService.getRecommend(fileNames, search));
		}
		return toList(culvertTechnicalStatusService.getRecommend(fieldName, search));
	}
}
