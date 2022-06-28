package com.gdctjt.report.testdetect.businesstable.reviewUser;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class ReviewUserService extends BaseService<ReviewUser> implements IReviewUserService
{
	private final ReviewUserRepository reviewUserRepository;

}
