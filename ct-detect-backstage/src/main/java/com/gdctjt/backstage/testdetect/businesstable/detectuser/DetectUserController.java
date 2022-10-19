package com.gdctjt.backstage.testdetect.businesstable.detectuser;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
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
	private final IRecordReviewTableService recordReviewTableService;

	@GetMapping(value = "/getOldData")
	@ApiOperation(value = "获取旧数据")
	@Ignore
	public RestResult add(@RequestParam("recordReviewId") String recordReviewId)
	{
		List<DetectUser> detectUserList = detectUserService.getByRecordReviewId(recordReviewId);
		return toList(detectUserList);
	}

	@Ignore
	@GetMapping(value = "/remove")
	@ApiOperation(value = "删除")
	public RestResult remove(@NotBlank String id)
	{
		DetectUser detectUser = detectUserService.getOne(id);
		DetectUser detectUserNew = new DetectUser();
		BeanUtils.copyProperties(detectUser,detectUserNew);
		//留痕
		revise(detectUserNew);
		detectUserService.remove(id);
		return toOpSuccess();
	}


	@Ignore
	@PostMapping(value = "saveDetectUser")
	@ApiOperation(value = "保存检测人签名")
	public RestResult saveDetectUser(@Validated @RequestBody DetectUser detectUser)
	{
		//批量保存
		if(detectUser.getBusKey().contains(StrUtil.COMMA))
		{
			List<String> busKeyList = Arrays.asList(detectUser.getBusKey().split(StrUtil.COMMA));
			List<String> recordReviewIdList = Arrays.asList(detectUser.getRecordReviewId().split(StrUtil.COMMA));
			for(int i=0;i<busKeyList.size();i++)
			{
				DetectUser detectUserNew = new DetectUser();
				BeanUtils.copyProperties(detectUser,detectUserNew);
				detectUserNew.setBusKey(busKeyList.get(i));
				detectUserNew.setRecordReviewId(recordReviewIdList.get(i));
				detectUserService.saveOrUpdate(detectUserNew);
				revise(detectUserNew);
			}
		}
		else
		{
			detectUserService.saveOrUpdate(detectUser);
		}
		return toAddEdit(detectUser);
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
		List<DetectUser> reviewUserList = detectUserService.getByRecordReviewIdIn(idList);
		List<String> stringList = reviewUserList.stream().map(DetectUser::getBusKey).collect(Collectors.toList());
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
