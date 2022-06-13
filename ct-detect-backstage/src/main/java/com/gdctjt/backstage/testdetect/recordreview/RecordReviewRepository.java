package com.gdctjt.backstage.testdetect.recordreview;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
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

	/**
	 * 获取创建人试验检测数剧更新时间降序
	 * @author houxiaohui
	 * @date 2022/6/10 15:28
	 * @param createUserId
	 * @return java.util.List<com.gdctjt.backstage.testdetect.recordreview.RecordReview>
	 */
	List<RecordReview> findByCreateUserIdOrderByUpdateDateDesc(String createUserId);
}
