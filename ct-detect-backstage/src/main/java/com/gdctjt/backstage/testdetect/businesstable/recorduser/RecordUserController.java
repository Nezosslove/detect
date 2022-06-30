package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

/**
 * 记录人
 * @author zhangke
 * @date 2022/3/17 14:18
 */
@Api(value = "业务-记录人模块",tags = "业务-记录人模块")
@RestController
@RequestMapping("/recorduser")
@RequiredArgsConstructor
@Slf4j
public class RecordUserController extends BackController<ReviewUser>
{
	private final IRecordReviewService recordReviewService;

	@Ignore
	@PostMapping(value = "saveRecordUser")
	@ApiOperation(value = "保存记录人签名")
	public RestResult saveRecordUser(@Validated @RequestBody RecordUser recordUser)
	{
		recordReviewService.updateRecordReviewStatus(recordUser.getRecordReviewId(), DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW);
		RecordReview recordReview = recordReviewService.getOne(recordUser.getRecordReviewId());
		recordReview.setRecord(recordUser.getUserName());
		recordReviewService.saveOrUpdate(recordReview);
		revise(recordUser);
		return toAddEdit(recordUser);
	}
}
