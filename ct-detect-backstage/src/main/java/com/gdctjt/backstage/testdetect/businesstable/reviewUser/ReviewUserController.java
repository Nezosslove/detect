package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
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

/**
 * 复核人
 * @author zhangke
 * @date 2022/3/17 14:18
 */
@Api(value = "业务-复核人模块",tags = "业务-复核人模块")
@RestController
@RequestMapping("/reviewuser")
@RequiredArgsConstructor
@Slf4j
public class ReviewUserController extends BackController<ReviewUser>
{
	private final IRecordReviewService recordReviewService;

	@Ignore
	@PostMapping(value = "saveReviewUser")
	@ApiOperation(value = "保存复核人签名")
	public RestResult saveReviewUser(@Validated @RequestBody ReviewUser reviewUser)
	{
		recordReviewService.updateRecordReviewStatus(reviewUser.getRecordReviewId(), DetectConstant.RECORD_REVIEW_STATUS_COMPLETE);
		RecordReview recordReview = recordReviewService.getOne(reviewUser.getRecordReviewId());
		recordReview.setReview(reviewUser.getUserName());
		recordReviewService.saveOrUpdate(recordReview);
		revise(reviewUser);
		return toAddEdit(reviewUser);
	}
}
