package com.gdctjt.backstage.testdetect.businesstable.detectuser;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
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
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 检测人
 * @author qianxinghui
 * @date 2022/8/16 14:18
 */
@Api(value = "业务-检测人模块",tags = "业务-检测人模块")
@RestController
@RequestMapping("/detectuser")
@RequiredArgsConstructor
@Slf4j
public class DetectUserController extends BackController<DetectUser>
{
	private final IRecordReviewService recordReviewService;
	private final IUserService userService;
	private final IDetectUserService detectUserService;

	@GetMapping(value = "/getOldData")
	@ApiOperation(value = "获取旧数据")
	@Ignore
	public RestResult add(@RequestParam("recordReviewId") String recordReviewId)
	{
		DetectUser detectUser = detectUserService.getByRecordReviewId(recordReviewId);
		//记录人存在
		if(Util.blank.isNotBlank(detectUser))
		{
			return toAddEdit(detectUser);
		}
		//记录人不存在
		else
		{
			RecordReview recordReview = recordReviewService.getOne(recordReviewId);
			detectUser = new DetectUser();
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
					//设置检测人为当前用户
					User user = userService.getOne(currentUserId);
					detectUser.setUserId(currentUserId);
					detectUser.setUserName(user.getUsername());
					detectUser.setSignSessionId(user.getSignSessionId());
				}
			}
			return toAddEdit(detectUser);
		}
	}

	@Ignore
	@PostMapping(value = "saveDetectUser")
	@ApiOperation(value = "保存检测人签名")
	public RestResult saveDetectUser(@Validated @RequestBody DetectUser detectUser)
	{
		RecordReview recordReview = recordReviewService.getOne(detectUser.getRecordReviewId());
		recordReview.setRecord(detectUser.getUserName());
		recordReviewService.saveOrUpdate(recordReview);
		revise(detectUser);
		return toAddEdit(detectUser);
	}
}
