package com.gdctjt.backstage.sys.bs.userrole;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 用户角色repository
 * 
 * @author chenguang
 * @date 2019-09-12 08:54:37
 */
@Transactional
@Repository
public interface UserRoleRepository extends IBaseRepository<UserRole, String>
{

	/**
	 * 根据用户id查询用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-12 08:56:00
	 *       </p>
	 * @param delFlag
	 * @param userId
	 * @return
	 *         </p>
	 */
	public List<UserRole> findByUserIdAndDelFlag(String userId, String delFlag);

	/**
	 * 根据用户Id删除角色用户列表
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-20 11:06:07
	 *       </p>
	 * @param userId
	 *               </p>
	 */
	@Modifying
	@Query("delete from UserRole where userId=:userId")
	public void removeByUserIdForHard(@Param("userId") String userId);

	/**
	 * 软删除用户的角色
	 * @author houxiaohui
	 * @date 2022/3/23 14:25
	 * @param userId 用户Id
	 * @return void
	 */
	@Modifying
	@Query(value = "UPDATE ct_sys_user_role SET delFlag = '0' WHERE userId = :userId AND delFlag = '1'", nativeQuery = true)
	void removeByUserId(@Param("userId") String userId);

	/**
	 * 根据用户id删除对应的用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-20 11:22:51
	 *       </p>
	 * @param listId
	 *               </p>
	 */
	@Modifying(clearAutomatically = true)
	@Query("update UserRole r set r.delFlag='0' where r.userId in (:ids)")
	public void removeByUserIds(@Param("ids") List<String> listId);

	/**
	 * 根据角色Id查询用户成员
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年10月3日下午4:24:03
	 *       </p>
	 * @param roleId
	 * @param delFlag
	 * @return
	 * </p>
	 */
	@Query(countQuery = "select count(*) from ct_sys_user_role where roleId = ?1", value = "select * from ((select id,loginname,username,status from ct_sys_user where delFlag=?2) uu "
			+ "RIGHT JOIN"
			+ " (select createDate, userId from ct_sys_user_role where roleId=?1) rr on rr.userId=uu.id)", nativeQuery = true)
	Page<Object[]> findByRoleIdAndDelFlag(String roleId, String delFlag, Pageable pageable);

	/**
	 * 根据角色Id硬删除用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-23 14:30:57
	 *       </p>
	 * @param roleId
	 *               </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("delete from UserRole where roleId=:roleId")
	public void removeByRoleIdForHard(@Param("roleId") String roleId);

	/**
	 * 根据角色Id统计用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-29 09:42:38
	 *       </p>
	 * @param yes
	 * @param ids
	 * @return
	 *         </p>
	 */
	public int countByDelFlagAndRoleIdIn(String delFlag, List<String> ids);

	public List<UserRole> findAllByDelFlag(String delFlag);

	public List<UserRole> findByRoleIdAndDelFlag(String roleId, String delFlag);

	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("delete from UserRole where roleId=:roleId and userId=:userId")
	public void deleteByUserIdAndRoleId(@Param("userId") String userId, @Param("roleId") String roleId);

	/**
	 * 根据角色idList查询用户角色关系
	 * 
	 * @author durenniu
	 * @date 2021-11-19 16:34:47
	 * @param delFlag
	 * @return
	 */
	public List<UserRole> findByRoleIdInAndDelFlag(List<String> ids, String delFlag);

	/**
	 * 获取指定角色对应的用户Id
	 * @author houxiaohui
	 * @date 2022/3/24 16:00
	 * @param roleIdList	角色Id列表
	 * @param delFlag	删除标识
	 * @return java.util.List<java.lang.String>
	 */
	@Query(value = "SELECT userId FROM ct_sys_user_role WHERE roleId IN :roleIdList AND delFlag = :delFlag ", nativeQuery = true)
	List<String> findUserIdByRoleIdInAndDelFlag(@Param("roleIdList") List<String> roleIdList, @Param("delFlag") String delFlag);

	/**
	 * 根据用户Id列表获取用户角色
	 * @author houxiaohui
	 * @date 2022/3/25 10:57
	 * @param userIdList	用户Id列表
	 * @param delFlag	删除标识
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.userrole.UserRole>
	 */
	List<UserRole> findByUserIdInAndDelFlag(List<String> userIdList, String delFlag);

	/**
	 * 删除指定roleId数据
	 * @author houxiaohui
	 * @date 2022/3/28 16:48
	 * @param
	 * @return void
	 */
	@Transactional
	@Query(value = "UPDATE ct_sys_user_role SET delFlag = '0' where roleId IN :roleIdList", nativeQuery = true)
	void removeByRoleIdIn(@Param("roleIdList") List<String> roleIdList);

	/**
	 * 删除指定roleId对应数据
	 * @author houxiaohui
	 * @date 2022/3/29 9:47
	 * @param roleId
	 * @return void
	 */
	@Modifying
	@Query(value = "UPDATE ct_sys_user_role SET delFlag = '0' WHERE roleId = :roleId AND delFlag = '1'", nativeQuery = true)
	void removeByRoleId(@Param("roleId") String roleId);
}
