package com.gdctjt.backstage.reviseconfig.reviserecord;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * .
 * @author liyuci
 * @date 2022-03-20 10:14:57
 */
public interface IReviseRecordService extends IBackService<ReviseRecord>
{
	
	/**
	 * 获取修订的字段信息.
	 * @author liyuci
	 * @date 2022-03-20 17:35:36
	 * @param type
	 * @param objId
	 * @return
	 */
	List<String> listFieldName(String type, String objId);
	
	/**
	 * 获取修订记录信息.
	 * @author liyuci
	 * @date 2022-03-20 18:10:16
	 * @param type
	 * @param objId
	 * @param fieldName
	 * @return
	 */
	List<ReviseRecord> listReviseRecord(String type, String objId, String fieldName);
}
