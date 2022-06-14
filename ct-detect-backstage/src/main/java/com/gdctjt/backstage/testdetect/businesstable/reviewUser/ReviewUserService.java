package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.gdctjt.backstage.core.service.BackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class ReviewUserService extends BackService<ReviewUser> implements IReviewUserService
{
	private final ReviewUserRepository reviewUserRepository;

	@Override
	public ReviewUser getByBusKey(String busKey)
	{
		return reviewUserRepository.findTopByBusKey(busKey);
	}

	@Override
	public ReviewUser getByRecordReviewId(String recordReviewId)
	{
		return reviewUserRepository.findTopByRecordReviewId(recordReviewId);
	}
}
