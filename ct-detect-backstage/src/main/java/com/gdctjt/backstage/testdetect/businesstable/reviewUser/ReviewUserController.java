package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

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
	private final IUserService userService;
	private final IRecordUserService recordUserService;
	private final IReviewUserService reviewUserService;

	@GetMapping(value = "/getOldData")
	@ApiOperation(value = "获取旧数据")
	@Ignore
	public RestResult add(@RequestParam("recordReviewId") String recordReviewId)
	{
		//获取是否存在记录人
		RecordUser recordUser = recordUserService.getByRecordReviewId(recordReviewId);
		//不存在记录人
		if(Util.blank.isBlank(recordUser))
		{
			return toOpFailure("请先完成试验检测与记录人签名");
		}
		ReviewUser reviewUser = reviewUserService.getByRecordReviewId(recordReviewId);
		//存在复核人
		if(Util.blank.isNotBlank(reviewUser))
		{
			return toAddEdit(reviewUser);
		}
		//不存在复核人
		else
		{
			RecordReview recordReview = recordReviewService.getOne(recordReviewId);
			reviewUser = new ReviewUser();
			if(Util.blank.isNotBlank(recordReview))
			{
				//获取试验检测检测人
				String userIds = recordReview.getUserIds();
				Set<String> userIdSet = Arrays.stream(userIds.split(Util.str.COMMA)).collect(Collectors.toSet());
				//目前用户
				String currentUserId = getUserId();
				//检测人包含目前用户
				if(userIdSet.contains(currentUserId))
				{
					//设置记录人为当前用户
					User user = userService.getOne(currentUserId);
					reviewUser.setUserId(currentUserId);
					reviewUser.setUserName(user.getUsername());
					reviewUser.setSignSessionId(user.getSignSessionId());
				}
			}
			return toAddEdit(reviewUser);
		}
	}

	@Ignore
	@PostMapping(value = "saveReviewUser")
	@ApiOperation(value = "保存复核人签名")
	public RestResult saveReviewUser(@Validated @RequestBody ReviewUser reviewUser)
	{
		RecordReview recordReview = recordReviewService.getOne(reviewUser.getRecordReviewId());
		recordReview.setReviewUserName(reviewUser.getUserName());
		recordReview.setRecordUserId(reviewUser.getUserId());
		recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE);
		recordReviewService.saveOrUpdate(recordReview);
		revise(reviewUser);
		return toAddEdit(reviewUser);
	}
}
