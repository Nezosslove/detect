package com.gdctjt.backstage.testdetect.testcheck;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
public interface TestCheckReviewRepository extends IBaseRepository<TestCheck, String>
{
	/**
	 * 获取列表
	 * @author zhangke
	 * @date 2022/4/7 11:19
	 * @param userId 检测人id
	 * @return List<RecordReview>
	 */
	List<TestCheck> findByUserIdsLike(String userId);
}
