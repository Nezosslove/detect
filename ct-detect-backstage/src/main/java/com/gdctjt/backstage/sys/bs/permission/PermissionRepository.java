package com.gdctjt.backstage.sys.bs.permission;

import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 权限repository
 * @author chenguang
 * @date 2019-06-25 14:21:49
 */
public interface PermissionRepository extends IBaseRepository<Permission, String> 
{
	/**
	 * 根据角色Id查询权限
	 * @author chenguang </p>
	 * @date 2019-10-03 18:20:48 </p>
	 * @param roleId
	 * @param delFlag
	 * @return </p>
	 */
	public List<Permission> findByRoleIdAndDelFlag(String roleId, String delFlag);

	@Transactional
	@Modifying
	@Query("delete from Permission where id in (?1)")
	public void removePermissionHardByIds(@Param("ids")List<String> ids);

	/**
	 * 查询所有相同类型的权限数据(模块或者url)
	 * @author chenguang </p>
	 * @date 2019-10-21 09:06:05 </p>
	 * @param delFlag
	 * @param type
	 * @return </p>
	 */
	public List<Permission> findByDelFlagAndTypeIn(String delFlag, List<String> type);

	/**
	 * 根据角色Id列表查询相关联的权限数据
	 * @author chenguang </p>
	 * @date 2019-10-21 15:59:33 </p>
	 * @param delFlag
	 * @param roleIds
	 * @return </p>
	 */
	@Query("select resourceDataId from Permission where delFlag=:delFlag and type=:type and roleId in :roleId")
	public List<String> findByDelFlagAndTypeAndRoleIdIn(@Param("delFlag")String delFlag,@Param("type")String type, @Param("roleId")List<String> roleIds);

	/**
	 * 根据角色Id删除所有对应的权限关系
	 * @author chenguang </p>
	 * @date 2019-10-29 09:49:32 </p>
	 * @param id </p>
	 */
	@Transactional
	@Modifying
	public void deleteByRoleId(String id);

	/**
	 * 根据资源数据Id硬删除
	 * @author chenguang </p>
	 * @date 2019-10-29 14:20:46 </p>
	 * @param needToDeletePermissions </p>
	 */
	@Modifying
	@Query(value = "UPDATE ct_sys_permission SET del_flag = '0' WHERE resource_data_id IN :needToDeletePermissions ", nativeQuery = true)
	public void deleteByResourceDataIdIn(@Param("needToDeletePermissions") List<String> needToDeletePermissions);

	/**
	 * 根据菜单Id删除杂七杂八的权限数据
	 * @author chenguang </p>
	 * @date 2019-10-29 14:54:37 </p>
	 * @param menuId </p>
	 */
	@Transactional
	@Modifying
	@Query(value = "UPDATE ct_sys_permission SET del_flag = '0' WHERE resource_data_id LIKE CONCAT('%',:menuId,'%') ", nativeQuery = true)
	public void deleteByResourceDataIdContaining(@Param("menuId")String menuId);

	public List<Permission> findByResourceDataIdIn(List<String> needToDeletePermissions);

	/**
	 * 根据角色Id查询权限数据
	 * @author chenguang </p>
	 * @date 2020-07-16 16:28:37 </p>
	 * @param roleIds
	 * @param delFlag
	 * @return </p>
	 */
	List<Permission> findByRoleIdInAndDelFlag(List<String> roleIds, String delFlag);

	List<Permission> findByDelFlagAndResourceDataIdContaining(String yes, String btnStr);

	/**
	 * 根据用户Id删除权限
	 * @author houxiaohui
	 * @date 2022/3/28 16:13
	 * @param roleIdList
	 * @return void
	 */
	@Modifying
	@Query(value = "UPDATE ct_sys_permission SET del_flag = '0' where role_id IN :roleIdList", nativeQuery = true)
	void removeByRoleIdIn(@Param("roleIdList") List<String> roleIdList);
}
