package com.gdctjt.backstage.testdetect.tablecategory;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
public interface UseRecordRepository extends IBaseRepository<UseRecord, String>
{
	/**
	 * 获取使用记录列表
	 * @author zhangke
	 * @date 2022/4/1 16:11
	 * @param userId 用户id
	 * @return List<UseRecord>
	 */
	List<UseRecord> findByUserId(String userId);
}
