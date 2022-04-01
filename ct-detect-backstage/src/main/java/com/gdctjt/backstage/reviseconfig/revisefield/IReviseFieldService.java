package com.gdctjt.backstage.reviseconfig.revisefield;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.Set;

/**
 * .
 * @author liyuci
 * @date 2022-03-20 11:12:31
 */
public interface IReviseFieldService extends IBackService<ReviseField>
{

	/**
	 * 获取填报过的字段信息.
	 * @author liyuci
	 * @date 2022-03-20 11:36:38
	 * @param type
	 * @param objId
	 * @return
	 */
	public Set<String> getFieldNameSet(String type, String objId);
	
	/**
	 * 获取修订字段信息.
	 * @author liyuci
	 * @date 2022-03-20 13:12:52
	 * @param type
	 * @param objId
	 * @return
	 */
	public ReviseField getByTypeAndObjId(String type, String objId);
	
	/**
	 * 保存修订字段信息.
	 * @author liyuci
	 * @date 2022-03-20 13:15:33
	 * @param type
	 * @param objId
	 * @param fieldNameSet
	 */
	public void saveOrUpdate(String type, String objId, Set<String> fieldNameSet);
}
