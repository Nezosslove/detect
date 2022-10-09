package com.gdctjt.backstage.sys.bs.menu;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 菜单repository
 * @author chenguang
 * @date 2019-07-08 16:00:05
 */
@Repository
@Transactional
public interface MenuRepository extends IBaseRepository<Menu, String> 
{

	/**
	 * 查询菜单
	 * @author chenguang </p>
	 * @date 2019-07-22 11:29:57 </p>
	 * @param delFlag
	 * @param valid
	 * @return </p>
	 */
	List<Menu> findByDelFlag(String delFlag);

	/**
	 * 获取菜单列表信息
	 * @author chenguang </p>
	 * @date 2019-08-16 15:52:42 </p>
	 * @param delFlag
	 * @return </p>
	 */
	List<Menu> findByDelFlagOrderBySortOrderAsc(String delFlag);

	/**
	 * 根据菜单Id查询所有子菜单
	 * @author chenguang </p>
	 * @date 2019-10-29 14:47:11 </p>
	 * @param yes
	 * @param id
	 * @return </p>
	 */
	List<Menu> findByDelFlagAndParentIdsContaining(String yes, String id);

	/**
	 * 根据菜单Id列表软删除菜单
	 * @author chenguang </p>
	 * @date 2019-10-29 15:00:59 </p>
	 * @param yes
	 * @param listMenuId </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Menu m set m.delFlag=0 where m.delFlag=:delFlag and m.id in :ids")
	void removeByMenuIds(@Param("delFlag")String delFlag, @Param("ids")List<String> listMenuId);

	/**
	 * 根据id查询未删除的菜单
	 * @author chenguang </p>
	 * @date 2020-06-01 08:28:04 </p>
	 * @param id
	 * @param yes
	 * @return </p>
	 */
	Menu findByIdAndDelFlag(String id, String yes);

	/**
	 * 查询当前角色列表拥有的菜单模块
	 * @author chenguang </p>
	 * @date 2020-07-16 10:25:46 </p>
	 * @param delFlag
	 * @param userRole
	 * @return </p>
	 */
	@Query("select m from Menu m,Permission p where m.id=p.id and p.delFlag=:delFlag and m.delFlag=:delFlag and p.type='module' and p.roleId in :roleId")
	List<Menu> findByRoleIds(@Param("delFlag")String delFlag,@Param("roleId")List<String> userRole);

	/**
	 * 根据菜单编码及菜单类型统计菜单数量
	 * @author chenguang
	 * @date 2021年11月10日上午11:38:35
	 */
	Integer countByCodeAndDelFlagAndType(String code, String yes, String type);

	/**
	 * 根据菜单编码及菜单类型统计菜单数量（不包含当前id）
	 * @author chenguang
	 * @date 2020年9月21日下午9:14:07
	 * @param code
	 * @param id
	 * @param yes
	 * @return
	 */
	Integer countByCodeAndIdNotAndDelFlagAndType(String code, String id, String yes, String type);

	/**
	 * 查询菜单
	 * @author chenguang
	 * @date 2021年7月1日上午11:09:44
	 * @param delFlag
	 * @param moduleFlag
	 * @param menuIds
	 * @param systemId
	 * @return
	 */
	List<Menu> findByDelFlagAndTypeAndIdInAndParentIdsContainingOrderBySortOrderAsc(String delFlag, String type, List<String> menuIds, String systemId);

	/**
	 * 查询一级模块
	 * @author chenguang
	 * @date 2021年7月1日上午11:09:44
	 * @param delFlag
	 * @param moduleFlag
	 * @param menuIds
	 * @param systemId
	 * @return
	 */
	List<Menu> findByDelFlagAndTypeAndIdInAndParentIdOrderBySortOrderAsc(String delFlag, String type, List<String> menuIds, String systemId);

	/**
	 * 根据菜单编码及菜单类型查询菜单(菜单编码是唯一的)
	 * @author chenguang </p>
	 * @date 2020年11月26日下午3:03:31</p>
	 * @param code
	 * @param yes
	 * @param delFlag
	 * @return</p>
	 */
	Menu findByCodeAndTypeAndDelFlag(String code, String yes, String delFlag);

	List<Menu> findByDelFlagAndType(String delFlag, String type);

	Set<Menu> findByDelFlagAndOperateBtnsContaining(String delFlag, String btnStr);

}
