package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface ReviewUserRepository extends IBaseRepository<ReviewUser, String>
{
	/**
	 * 获取复核人信息
	 * @author zhangke
	 * @date 2022/4/13 9:58
	 * @param busKey 业务id
	 * @return RecordUser
	 */
	ReviewUser findTopByBusKey(String busKey);

	/**
	 * 获取复核人信息
	 * @author houxiaohui
	 * @date 2022/6/13 15:56
	 * @param recordReviewId	试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser
	 */
	List<ReviewUser> findByRecordReviewId(String recordReviewId);

	/**
	 * 获取记录人信息
	 * @author houxiaohui
	 * @date 2022/6/13 15:59
	 * @param idList 试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser
	 */
	List<ReviewUser> findByRecordReviewIdIn(List<String> idList);
}
