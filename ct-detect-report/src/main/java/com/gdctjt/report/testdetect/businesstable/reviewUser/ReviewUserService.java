package com.gdctjt.report.testdetect.businesstable.reviewUser;

import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.report.common.CommonService;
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
public class ReviewUserService extends BaseService<ReviewUser> implements IReviewUserService
{
	private final ReviewUserRepository reviewUserRepository;
	private final CommonService commonService;

	@Override
	public List<byte[]> getSignData(String busKey)
	{
		ReviewUser reviewUser = reviewUserRepository.findTopByBusKey(busKey);
		if(Util.blank.isNotBlank(reviewUser))
		{
			return commonService.getImages(reviewUser.getSignSessionId());
		}
		return new ArrayList<>();
	}
}
