package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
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
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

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
	private final IUserService userService;
	private final IRecordUserService recordUserService;

	@GetMapping(value = "/getOldData")
	@ApiOperation(value = "获取旧数据")
	@Ignore
	public RestResult add(@RequestParam("recordReviewId") String recordReviewId)
	{
		RecordUser recordUser = recordUserService.getByRecordReviewId(recordReviewId);
		//记录人存在
		if(Util.blank.isNotBlank(recordUser))
		{
			return toAddEdit(recordUser);
		}
		//记录人不存在
		else
		{
			RecordReview recordReview = recordReviewService.getOne(recordReviewId);
			recordUser = new RecordUser();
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
					recordUser.setUserId(currentUserId);
					recordUser.setUserName(user.getUsername());
					recordUser.setSignSessionId(user.getSignSessionId());
				}
			}
			return toAddEdit(recordUser);
		}
	}

	@Ignore
	@PostMapping(value = "saveRecordUser")
	@ApiOperation(value = "保存记录人签名")
	public RestResult saveRecordUser(@Validated @RequestBody RecordUser recordUser)
	{
		RecordReview recordReview = recordReviewService.getOne(recordUser.getRecordReviewId());
		recordReview.setReviewUserName(recordUser.getUserName());
		recordReview.setRecordUserId(recordUser.getUserId());
		recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW);
		recordReviewService.saveOrUpdate(recordReview);
		revise(recordUser);
		return toAddEdit(recordUser);
	}
}
