package com.gdctjt.backstage.sys.bs.userdept;

import java.util.List;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * 用户角色接口
 * 
 * @author chenguang
 * @date 2019-06-25 14:52:28
 */
public interface IUserDeptService extends IBackService<UserDept>
{

	/**
	 * 查询部门下的所有用户
	 * 
	 * @author chenguang
	 * @date 2021年7月12日上午10:52:08
	 * @param deptId
	 * @return
	 */

	List<String> findUserIdByDeptIdIn(List<String> deptId);

	/**
	 * 删除用户部门数据
	 * 
	 * @author chenguang
	 * @date 2021年7月20日上午8:33:36
	 * @param userIds
	 */
	void removeByUserIds(List<String> userIds);

	/**
	 * 根据部门id列表查询用户部门关系
	 * 
	 * @author chenguang
	 * @date 2021年7月20日上午9:24:27
	 * @param deptIds
	 * @return
	 */
	int countByDeptIdIn(List<String> deptIds);

	/**
	 * 
	 * @author durenniu
	 * @date 2022-01-06 11:45:19
	 * @param userId
	 * @return
	 */
	List<UserDept> findByUserId(String userId);

	/**
	 * 保存用户对应部门信息
	 * @author houxiaohui
	 * @date 2022/3/23 14:32
	 * @param userId	用户Id
	 * @param deptIds	部门Ids
	 * @return void
	 */
	void saveOrUpdateByUserIdAndDeptIds(String userId, String deptIds);

	/**
	 * 根据用户Id列表获取用户部门
	 * @author houxiaohui
	 * @date 2022/3/25 11:02
	 * @param userIdList	用户Id列表
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.userdept.UserDept>
	 */
	List<UserDept> findByUserIdIn(List<String> userIdList);

	/**
	 * 根据部门软删除用户-部门信息
	 * @author houxiaohui
	 * @date 2022/3/30 9:14
	 * @param deptIdList
	 * @return void
	 */
	void removeByDeptId(List<String> deptIdList);
}
