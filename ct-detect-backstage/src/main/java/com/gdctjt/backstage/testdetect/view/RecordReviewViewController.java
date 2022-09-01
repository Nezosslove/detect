package com.gdctjt.backstage.testdetect.view;

import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.UserSimpleVo;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 试验检测Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/recordreviewview")
@AllArgsConstructor
@Api(value = "app试验检测模块",tags = "app试验检测模块")
public class RecordReviewViewController extends BackController<RecordReviewView>
{
	private final IRecordReviewViewService recordReviewViewService;

	@GetMapping(value = "/listJsonTable")
	@ApiOperation(value = "原始记录查重列表")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "equipmentNo", value = "主要仪器"),
			@ApiImplicitParam(name = "userNames", value = "检测人"),
			@ApiImplicitParam(name = "record", value = "记录人"),
			@ApiImplicitParam(name = "review", value = "复核人"),
			@ApiImplicitParam(name = "recordDateStart", value = "记录日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "记录日期-止")})
	public RestPageResult listJsonTable(String equipmentNo, String userNames, String record, String review,
										String recordDateStart, String recordDateEnd, GridPageInfo gridPageInfo)
	{
		Page<RecordReviewView> page = recordReviewViewService.listJsonTable(getDeptIds(),equipmentNo, userNames, record, review, recordDateStart, recordDateEnd, buildPageRequest(gridPageInfo));
		//试验检测数据状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("detectStatus", "detectStatus");
		return toList(page, fieldNameAndDictValueMap);
	}


}
