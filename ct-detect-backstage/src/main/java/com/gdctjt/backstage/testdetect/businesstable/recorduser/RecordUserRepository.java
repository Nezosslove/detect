package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface RecordUserRepository extends IBaseRepository<RecordUser, String>
{
	/**
	 * 获取记录人信息
	 * @author zhangke
	 * @date 2022/4/13 9:58
	 * @param busKey 业务id
	 * @return RecordUser
	 */
	RecordUser findTopByBusKey(String busKey);

	/**
	 * 获取记录人信息
	 * @author houxiaohui
	 * @date 2022/6/13 15:59
	 * @param recordReviewId 试验检测Id
	 * @return com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser
	 */
	RecordUser findTopByRecordReviewId(String recordReviewId);
}
