package com.gdctjt.backstage.reviseconfig.revisefield;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * .
 * @author liyuci
 * @date 2022-03-20 11:12:47
 */
@Repository
public interface IReviseFieldRepository extends IBaseRepository<ReviseField, String>
{

	/**
	 * 获取修订字段id信息.
	 * @author liyuci
	 * @date 2022-03-20 12:44:15
	 * @param type
	 * @param objId
	 * @param delFlag
	 * @return
	 */
	ReviseField findByTypeAndObjIdAndDelFlag(String type, String objId, String delFlag);
}
