package com.gdctjt.backstage.sys.bs.userdept;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 用户部门repository
 * 
 * @author chenguang
 * @date 2019-09-12 08:54:37
 */
@Transactional
@Repository
public interface UserDeptRepository extends IBaseRepository<UserDept, String>
{

	/**
	 * 查询部门下(包括子部门)的所有用户id
	 * 
	 * @author chenguang
	 * @date 2021年7月12日上午10:58:56
	 * @param deptIds
	 * @param delFlag
	 * @return
	 */
	@Query("select userId from UserDept where deptId in :deptId and delFlag=:delFlag")
	List<String> findByDeptIdInAndDelFlag(@Param("deptId") List<String> deptIds, @Param("delFlag") String delFlag);

	/**
	 * 根据用户id删除用户部门数据
	 * 
	 * @author chenguang
	 * @date 2021年7月20日上午8:36:18
	 * @param userIds
	 */
	@Modifying(clearAutomatically = true)
	@Query("update UserDept d set d.delFlag='0' where d.userId in (:ids)")
	void removeByUserIds(@Param("ids") List<String> userIds);

	int countByDelFlagAndDeptIdIn(String delFlag, List<String> deptIds);

	/**
	 * 查询部门
	 * 
	 * @author durenniu
	 * @date 2021-12-25 14:46:16
	 * @param deptIds
	 * @param delFlag
	 * @return
	 */
	@Query("from UserDept where deptId in :deptId and delFlag=:delFlag")
	List<UserDept> findUserDeptByDeptIdInAndDelFlag(@Param("deptId") List<String> deptIds,
			@Param("delFlag") String delFlag);

	/**
	 * 
	 * @author durenniu
	 * @date 2022-01-06 11:46:13
	 * @param userId
	 * @return
	 */
	List<UserDept> findByUserIdAndDelFlag(String userId, String delFlag);

	/**
	 * 软删除用户Id对应部门信息
	 * @author houxiaohui
	 * @date 2022/3/23 14:38
	 * @param userId	用户Id
	 * @return void
	 */
	@Modifying
	@Query(value = "UPDATE ct_sys_user_dept SET del_flag = '0' WHERE user_id = :userId AND del_flag = '1'", nativeQuery = true)
	void removeByUserId(@Param("userId") String userId);

	/**
	 * 根据用户Id列表获取用户部门
	 * @author houxiaohui
	 * @date 2022/3/25 11:01
	 * @param userIdList	用户Id列表
	 * @param delFlag	删除标识
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.userdept.UserDept>
	 */
	List<UserDept> findByUserIdInAndDelFlag(List<String> userIdList, String delFlag);

	@Modifying
	@Query(value = "UPDATE ct_sys_user_dept SET del_flag = '0' WHERE dept_id IN :deptIdList AND del_flag = '1'", nativeQuery = true)
	void removeByDeptId(@Param("deptIdList") List<String> deptIdList);
}
