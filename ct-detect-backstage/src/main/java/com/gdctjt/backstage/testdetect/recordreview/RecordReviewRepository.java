package com.gdctjt.backstage.testdetect.recordreview;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
public interface RecordReviewRepository extends IBaseRepository<RecordReview, String>
{
	/**
	 * 获取列表
	 * @author zhangke
	 * @date 2022/4/7 11:19
	 * @param userId 检测人id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByUserIdsLike(String userId);
}
