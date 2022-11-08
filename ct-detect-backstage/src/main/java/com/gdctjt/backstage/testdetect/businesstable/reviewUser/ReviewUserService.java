package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.reviseconfig.reviserecord.IReviseRecordService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class ReviewUserService extends BackService<ReviewUser> implements IReviewUserService
{
	private final ReviewUserRepository reviewUserRepository;
	private final IReviseRecordService reviseRecordService;

	@Override
	public ReviewUserVO getByBusKey(String busKey)
	{
		ReviewUserVO reviewUserVO = new ReviewUserVO();
		ReviewUser reviewUser = reviewUserRepository.findTopByBusKey(busKey);
		if(Util.blank.isBlank(reviewUser))
		{
			reviewUser = new ReviewUser();
		}
		reviewUserVO.setReviewUser(reviewUser);
		List<String> reviseFieldNames = new ArrayList<>();
		if(Util.blank.isNotBlank(reviewUser.getId()))
		{
			reviseFieldNames = reviseRecordService.listFieldName(ReviewUser.class.getSimpleName(), reviewUser.getId());
		}
		reviewUserVO.setReviseFieldNames(reviseFieldNames);
		return reviewUserVO;
	}

	@Override
	public List<ReviewUser> getByRecordReviewId(String recordReviewId)
	{
		return reviewUserRepository.findByRecordReviewId(recordReviewId);
	}

	@Override
	public List<ReviewUser> getByRecordReviewIdIn(List<String> idList)
	{
		return reviewUserRepository.findByRecordReviewIdIn(idList);
	}

	@Override
	public ReviewUserVO getDefaultData()
	{
		ReviewUserVO reviewUserVO = new ReviewUserVO();
		reviewUserVO.setReviewUser(new ReviewUser());
		reviewUserVO.setReviseFieldNames(new ArrayList<>());
		return reviewUserVO;
	}

	@Override
	public List<ReviewUser> saveAll(List<ReviewUser> reviewUserList)
	{
		return this.reviewUserRepository.saveAll(reviewUserList);
	}
}
