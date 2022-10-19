package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.recordreview.SignVO;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.*;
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
	private final IRecordReviewTableService recordReviewTableService;

	@GetMapping(value = "/getOldData")
	@ApiOperation(value = "获取旧数据")
	@Ignore
	public RestResult add(@RequestParam("busKey") String busKey)
	{
		//获取是否存在记录人
		RecordUserVO recordUserVO = recordUserService.getByBusKey(busKey);
		//不存在记录人
		if(Util.blank.isBlank(recordUserVO))
		{
			return toOpFailure("请先完成试验检测与记录人签名");
		}
		ReviewUserVO reviewUserVO = reviewUserService.getByBusKey(busKey);
		//存在复核人
		if(Util.blank.isNotBlank(reviewUserVO))
		{
			return toAddEdit(reviewUserVO);
		}
		//不存在复核人
		else
		{
			RecordReview recordReview = recordReviewService.getOne(recordUserVO.getRecordUser().getRecordReviewId());
			ReviewUser reviewUser = new ReviewUser();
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
	@GetMapping(value = "/remove")
	@ApiOperation(value = "删除")
	public RestResult remove(@NotBlank String id)
	{
		ReviewUser reviewUserNew = new ReviewUser();
		ReviewUser reviewUser = reviewUserService.getOne(id);
		BeanUtils.copyProperties(reviewUser,reviewUserNew);
		//留痕
		revise(reviewUserNew);
		reviewUserService.remove(id);
		return toOpSuccess();
	}

	@Ignore
	@PostMapping(value = "saveReviewUser")
	@ApiOperation(value = "批量保存/保存复核人签名")
	public RestResult saveReviewUser(@Validated @RequestBody ReviewUser reviewUser)
	{
		//批量保存
		if(reviewUser.getBusKey().contains(StrUtil.COMMA))
		{
			List<String> busKeyList = Arrays.asList(reviewUser.getBusKey().split(StrUtil.COMMA));
			List<String> recordReviewIdList = Arrays.asList(reviewUser.getRecordReviewId().split(StrUtil.COMMA));
			for(int i=0;i<busKeyList.size();i++)
			{
				ReviewUser reviewUserNew = new ReviewUser();
				BeanUtils.copyProperties(reviewUser,reviewUserNew);
				reviewUserNew.setBusKey(busKeyList.get(i));
				reviewUserNew.setRecordReviewId(recordReviewIdList.get(i));
				reviewUserService.saveOrUpdate(reviewUserNew);
				revise(reviewUserNew);
			}
		}
		//保存
		else
		{
			reviewUserService.saveOrUpdate(reviewUser);
		}
		RecordReview recordReview = recordReviewService.getOne(reviewUser.getRecordReviewId());
		recordReview.setReviewUserName(reviewUser.getUserName());
		recordReview.setRecordUserId(reviewUser.getUserId());
		recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE);
		recordReviewService.saveOrUpdate(recordReview);
		return toAddEdit(reviewUser);
	}

	@GetMapping(value = "/viewList")
	@ApiOperation(value = "签名列表")
	@Ignore
	public RestResult viewList(String userId)
	{
		if(Util.blank.isBlank(userId))
		{
			userId = getUserId();
		}
		Map<String,RecordReview> map = new HashMap<>();
		List<RecordReview> recordReviewList = recordReviewService.findByReviewUserId(userId);
		for(RecordReview recordReview:recordReviewList)
		{
			map.put(recordReview.getId(),recordReview);
		}
		List<String> idList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList = recordReviewTableService.findByRecordReviewIdInAndStatus(idList,"正常");
		List<ReviewUser> reviewUserList = reviewUserService.getByRecordReviewIdIn(idList);
		List<String> stringList = reviewUserList.stream().map(ReviewUser::getBusKey).collect(Collectors.toList());
		String join = StringUtils.join(stringList,",");
		List<SignVO> signVOList = new ArrayList<>();
		for(RecordReviewTable recordReviewTable:recordReviewTableList)
		{
			if(!join.contains(recordReviewTable.getObjId()))
			{
				SignVO signVO = new SignVO();
				RecordReview recordReview = map.getOrDefault(recordReviewTable.getRecordReviewId(),new RecordReview());
				if(Util.blank.isNotBlank(recordReview.getId()))
				{
					signVO.setRecordCode(recordReview.getRecordCode());
					signVO.setUserName(recordReview.getRecordUserName());
				}
				signVO.setReportName(recordReviewTable.getReportName());
				signVO.setStatus(recordReviewTable.getStatus());
				signVO.setBusKey(recordReviewTable.getObjId());
				signVO.setType(recordReviewTable.getType());
				signVO.setRecordReviewId(recordReviewTable.getRecordReviewId());
				signVO.setUserId(userId);
				signVOList.add(signVO);
			}
		}
		return toAddEdit(signVOList);
	}
}
