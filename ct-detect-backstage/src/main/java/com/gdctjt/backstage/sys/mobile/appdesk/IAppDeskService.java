package com.gdctjt.backstage.sys.mobile.appdesk;

import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * app工作台
 * @author durenniu
 * @date 2019年7月31日
 */
public interface IAppDeskService extends IService<AppDesk> {
	
	/**
	 * 获取工作台树
	 * @author durenniu
	 * @date 2020-03-10 13:31:16
	 * @param
	 * @return
	 */
	List<ZtreeEntity> findAppDeskZtree(String appSystemType);

	/**
	 * 保存
	 * @author yefengfan
	 * @date 2020/9/11
	 * @param appDesk
	 * @return
	 */
	void save(AppDesk appDesk);

	/**
	 * 查询名称查询
	 * @author yefengfan
	 * @date 2020-09-10
	 * @param name
	 * @return
	 */
	AppDesk findByName(String name);

	/**
	 * 查询code查询
	 * @author yefengfan
	 * @date 2020-09-10
	 * @param code
	 * @return
	 */
	AppDesk findByCode(String code);

	/**
	 * 条件查询
	 * @author yefengfan
	 * @date 2020-09-11
	 * @param userId
	 * @param roleUserList
	 * @param pageable
	 * @return
	 */
	List<AppDesk> search(String userId, List<String> roleUserList, String appSystemType, Pageable pageable);

	/**
	 * parentId不为'parent'条件查询
	 * @author yefengfan
	 * @date 2020-09-11
	 * @param pageable
	 * @param roleUserList
	 * @param userId
	 * @return
	 */
	List<AppDesk> searchNoParentId(String userId, List<String> roleUserList, Pageable pageable);

	/**
	 * ParentId或id查询
	 * @author yefengfan
	 * @date 2020-09-10
	 * @param pid
	 * @return
	 */
	List<AppDesk> findByParentIdOrId(String pid);

	/**
	 * 获取工作台菜单
	 * @author zhangke
	 * @date 2021/1/22 17:06
	 * @param parentId 父节点id
	 * @return List<AppDesk>
	 */
	List<AppDesk> findByParentIdsLike(String parentId);

	/**
	 * 获取工作台菜单ids
	 * @author zhangke
	 * @date 2021/1/22 17:06
	 * @param roleId 角色ids
	 * @return List<AppDesk>
	 */
	List<AppDesk> findByRoleIdLike(String roleId);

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
	 * @author zhangke 
	 * @date 2021/3/15 9:28
	 * @param roleId 角色id
	 * @param appSystemType 系统类型
	 * @return List<AppDesk>
	 */
	List<AppDesk> findByRoleIdLikeAndAppSystemType(String roleId, String appSystemType);

	/**
	 * 验证名称唯一
	 * @author houxiaohui
	 * @date 2022/4/22 10:46
	 * @param id	id
	 * @param name	名称
	 * @return java.lang.Boolean
	 */
	Boolean validateName(String id, String name);

	/**
	 * 验证编号唯一
	 * @author houxiaohui
	 * @date 2022/4/22 10:46
	 * @param id	id
	 * @param code	编号
	 * @return java.lang.Boolean
	 */
	Boolean validateCode(String id, String code);

	/**
	 * 查找指定Id对象
	 * @author houxiaohui
	 * @date 2022/4/28 12:00
	 * @param id	id
	 * @return com.gdctjt.backstage.sys.mobile.appdesk.AppDesk
	 */
	AppDesk findById(String id);
}
