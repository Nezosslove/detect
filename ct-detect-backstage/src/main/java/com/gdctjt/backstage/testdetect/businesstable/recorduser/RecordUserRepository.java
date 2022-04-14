package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
public interface RecordUserRepository extends IBaseRepository<RecordUser, String>
{
	/**
	 * 获取签名信息
	 * @author zhangke
	 * @date 2022/4/13 9:58
	 * @param busKey 业务id
	 * @return RecordUser
	 */
	RecordUser findTopByBusKey(String busKey);
}
