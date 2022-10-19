package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.recordreview.SignVO;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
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
	private final IRecordReviewTableService recordReviewTableService;

	@GetMapping(value = "/getOldData")
	@ApiOperation(value = "获取旧数据")
	@Ignore
	public RestResult add(@RequestParam("recordReviewId") String recordReviewId)
	{
		List<RecordUser> recordUserList = recordUserService.getByRecordReviewId(recordReviewId);
		//记录人存在
		if(Util.blank.isNotBlank(recordUserList))
		{
			return toAddEdit(recordUserList);
		}
		//记录人不存在
		else
		{
			RecordReview recordReview = recordReviewService.getOne(recordReviewId);
			RecordUser recordUser = new RecordUser();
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
	@GetMapping(value = "/remove")
	@ApiOperation(value = "删除")
	public RestResult remove(@NotBlank String id)
	{
		RecordUser recordUserNew = new RecordUser();
		RecordUser recordUser = recordUserService.getOne(id);
		BeanUtils.copyProperties(recordUser,recordUserNew);
		//留痕
		revise(recordUserNew);
		recordUserService.remove(id);
		return toOpSuccess();
	}

	@Ignore
	@PostMapping(value = "saveRecordUser")
	@ApiOperation(value = "保存记录人签名")
	public RestResult saveRecordUser(@Validated @RequestBody RecordUser recordUser)
	{
		//批量保存
		if(recordUser.getBusKey().contains(StrUtil.COMMA))
		{
			List<String> busKeyList = Arrays.asList(recordUser.getBusKey().split(StrUtil.COMMA));
			List<String> recordReviewIdList = Arrays.asList(recordUser.getRecordReviewId().split(StrUtil.COMMA));
			for(int i=0;i<busKeyList.size();i++)
			{
				RecordUser recordUserNew = new RecordUser();
				BeanUtils.copyProperties(recordUser,recordUserNew);
				recordUserNew.setBusKey(busKeyList.get(i));
				recordUserNew.setRecordReviewId(recordReviewIdList.get(i));
				recordUserService.saveOrUpdate(recordUserNew);
				revise(recordUserNew);
			}
		}
		else
		{
			recordUserService.saveOrUpdate(recordUser);
		}

		RecordReview recordReview = recordReviewService.getOne(recordUser.getRecordReviewId());
		recordReview.setReviewUserName(recordUser.getUserName());
		recordReview.setRecordUserId(recordUser.getUserId());
		recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW);
		recordReviewService.saveOrUpdate(recordReview);
		revise(recordUser);
		return toAddEdit(recordUser);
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
		List<RecordReview> recordReviewList = recordReviewService.findByRecordUserId(userId);
		for(RecordReview recordReview:recordReviewList)
		{
			map.put(recordReview.getId(),recordReview);
		}
		List<String> idList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList = recordReviewTableService.findByRecordReviewIdInAndStatus(idList,"正常");
		List<RecordUser> recordUserList = recordUserService.getByRecordReviewIdIn(idList);
		List<String> stringList = recordUserList.stream().map(RecordUser::getBusKey).collect(Collectors.toList());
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
