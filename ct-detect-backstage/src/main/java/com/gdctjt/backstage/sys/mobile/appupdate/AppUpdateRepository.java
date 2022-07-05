
package com.gdctjt.backstage.sys.mobile.appupdate;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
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
	AppUpdate findFirstByUserIdOrderByCreateDateDesc(String userId);

	/**
	 * 删除版本
	 * @author zhangke
	 * @date 2021/8/14 16:21
	 * @param objectId 对象id
	 * @return void
	 */
	@Modifying
	void deleteByObjectId(String objectId);
}
