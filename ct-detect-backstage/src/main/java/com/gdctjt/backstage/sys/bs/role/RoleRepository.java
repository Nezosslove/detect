package com.gdctjt.backstage.sys.bs.role;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.gdctjt.core.repository.IBaseRepository;


/**
 * 角色repository
 * @author chenguang
 * @date 2019-08-16 08:57:48
 */
public interface RoleRepository extends IBaseRepository<Role, String>
{

	/**
	 * 移除角色
	 * @author chenguang </p>
	 * @date 2019-08-16 10:53:07 </p>
	 * @param delFlag
	 * @param id </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Role r set r.delFlag=0 where r.delFlag=:delFlag and r.id=:id")
	public void removeById(@Param("delFlag")String delFlag, @Param("id")String id);

	/**
	 * 查询所有角色
	 * @author chenguang </p>
	 * @date 2020-06-01 10:35:31 </p>
	 * @param delFlag
	 * @return </p>
	 */
	public List<Role> findByDelFlagOrderBySortOrderAsc(String delFlag);
	/**
	 * 分页查询角色列表
	 * @author chenguang
	 * @date 2021年7月4日下午12:05:04
	 * @param delFlag
	 * @param buildPageRequest
	 * @return
	 */
	public Page<Role> findByDelFlag(String delFlag, Pageable buildPageRequest);

	/**
	 * 统计角色名称
	 * @author chenguang </p>
	 * @date 2020年9月30日下午6:51:43</p>
	 * @param name
	 * @param id
	 * @param delFlag
	 * @return</p>
	 */
	public Integer countByNameAndIdNotAndDelFlag(String name, String id, String delFlag);

	public Integer countByNameAndDelFlag(String name, String yes);

	public Integer countByCodeAndDelFlag(String code, String yes);

	public Integer countByCodeAndIdNotAndDelFlag(String code, String id, String yes);
	
	/**
	 * 根据roleIds获取角色list
	 * @author durenniu
	 * @date 2021-12-25 14:51:29
	 * @param roleIdList
	 * @param delFlag
	 * @return
	 */
	List<Role> findByIdInAndDelFlag(List<String> roleIdList, String delFlag);

	@Modifying
	@Query(value = "UPDATE ct_sys_role SET del_flag = '0' where id IN :idList", nativeQuery = true)
	void removeByIdIn(@Param("idList") List<String> idList);

	/**
	 * 按名称顺序获取角色列表
	 * @author houxiaohui
	 * @date 2022/5/18 14:35
	 * @param delFlag
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.role.Role>
	 */
	@Query(value = "SELECT * FROM ct_sys_role WHERE del_flag = :delFlag ORDER BY CONVERT(`name` USING GBK) ", nativeQuery = true)
	List<Role> findByDelFlagOrderByNameAsc(@Param("delFlag") String delFlag);
}
