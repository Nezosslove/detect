
package com.gdctjt.backstage.sys.mobile.appupdate;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author xiaoqiang
 * @date 2021年2月25日
 */
@Repository
public interface AppUpdateRepository extends IBaseRepository<AppUpdate, String>
{

	/**
	 * 根据objectId获取信息
	 * @author xiaoqiang
	 * @date 2021年2月25日
	 * @param objectId 对象id
	 * @return List<AppUpdate>
	 */
	List<AppUpdate> findByObjectId(String objectId);


	/**
	 * 获取信息
	 * @author xiaoqiang
	 * @date 2021年3月15日
	 * @param userId 用户id
	 * @return AppUpdate
	 */
	AppUpdate findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(String objectType, String userId);
	
	/**
	 * @MethodName: removeByObjectId
	 * @Description: 刪除版本
	 * @author durenniu
	 * @param objectId void
	 * @date 2023-05-15 10:23:19
	 */
	@Query("delete from AppUpdate t where t.objectId =:objectId ")
	@Modifying(clearAutomatically = true)
	void removeByObjectId(@Param("objectId")String objectId);
	
	
	/**
	 * @MethodName: removeByObjectId
	 * @Description: 刪除版本
	 * @author durenniu
	 * @param objectId void
	 * @date 2023-05-15 10:23:19
	 */
	@Query("delete from AppUpdate t where t.objectId IN :objectIdList ")
	@Modifying(clearAutomatically = true)
	void removeByObjectIdIn(@Param("objectIdList")List<String> objectId);
}
