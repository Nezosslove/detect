package com.gdctjt.backstage.sys.mobile.appdesk;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * app工作台
 * @author durenniu
 * @date 2019年7月31日
 */
@Repository
public interface AppDeskRepository extends IBaseRepository<AppDesk, String> {


	/**
	 * 根据delFlag和sortOrder顺序查询数据
	 * @author durenniu
	 * @date 2020-03-10 13:35:30
	 * @param appSystemType
	 * @return List<AppDesk>
	 */
	@Query(value = "select * from sys_bs_app_desk where del_flag = '1' and app_system_type = ?1 order by sort_order asc", nativeQuery = true)
	List<AppDesk> findByAppSystemType(String appSystemType);

	/**
	 * 根据delFlag和sortOrder顺序查询数据
	 * @author durenniu
	 * @date 2020-03-10 13:35:30
	 * @return List<AppDesk>
	 */
	@Query(value = "select * from sys_bs_app_desk where del_flag = ?1  order by sort_order asc", nativeQuery = true)
	List<AppDesk> findByDelFlag(String delFlag);

	/**
	 * 查询name和delFlag查询
	 * @author yefengfan
	 * @date 2020-09-10
	 * @param name
	 * @param delFlag
	 * @return
	 */
	AppDesk findByNameAndDelFlag(String name,String delFlag);

	/**
	 * 查询code,delFlag查询
	 * @author yefengfan
	 * @date 2020-09-10
	 * @param code
	 * @param delFlag
	 * @return
	 */
	AppDesk findByCodeAndDelFlag(String code,String delFlag);

	/**
	 * 根据ParentId或者id查询
	 * @author yefengfan
	 * @date 2020-09-10
	 * @param pid
	 * @param id
	 * @return
	 */
	List<AppDesk> findByParentIdOrId(String pid,String id);

	/**
	 * 获取工作台菜单
	 * @author zhangke
	 * @date 2021/1/22 17:06
	 * @param parentId 父节点id
	 * @return List<AppDesk>
	 */
	@Query("from AppDesk where parentIds like %:parentId%")
	List<AppDesk> findByParentIdsLike(@Param("parentId") String parentId);

	/**
	 * 获取工作台菜单
	 * @author zhangke
	 * @date 2021/1/22 17:06
	 * @param roleId 角色ids
	 * @return List<AppDesk>
	 */
	@Query("from AppDesk where role like %:roleId%")
	List<AppDesk> findByRoleIdLike(@Param("roleId")String roleId);

	/**
	 * 获取工作台菜单ids
	 * @author zhangke
	 * @date 2021/1/22 17:06
	 * @param scopeType 查看人范围类型
	 * @return List<AppDesk>
	 */
	List<AppDesk> findByScopeType(String scopeType);

	/**
	 * 获取工作台菜单
	 * @param ids ids
	 * @return List<AppDesk>
	 */
	List<AppDesk> findByIdIn(List<String> ids);

	/**
	 * 获取工作台菜单
	 * @author zhangke
	 * @date 2021/3/15 9:28
	 * @param roleId 角色id
	 * @param appSystemType 系统类型
	 * @return List<AppDesk>
	 */
	@Query(value = "select * from sys_bs_app_desk where del_flag = '1' and app_system_type = :appSystemType" +
			" and (role like concat('%', :roleId, '%') or scope_type = '0') order by sort_order asc ", nativeQuery = true)
	List<AppDesk> findByRoleIdLikeAndAppSystemType(@Param("roleId") String roleId, @Param("appSystemType")String appSystemType);

	/**
	 * 查找指定Id对象
	 * @author houxiaohui
	 * @date 2022/4/28 11:59
	 * @param id	id
	 * @param delFlag	删除标识
	 * @return com.gdctjt.backstage.sys.mobile.appdesk.AppDesk
	 */
	AppDesk findByIdAndDelFlag(String id, String delFlag);
}
