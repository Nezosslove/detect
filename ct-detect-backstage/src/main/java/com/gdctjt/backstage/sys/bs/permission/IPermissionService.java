package com.gdctjt.backstage.sys.bs.permission;

import java.util.List;
import java.util.Map;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.core.model.PermitDetail;
import com.gdctjt.core.model.ZtreeEntity;

/**
 * 权限接口
 * @author chenguang
 * @date 2019-06-25 14:23:11
 */
public interface IPermissionService extends IBackService<Permission>
{

	/**
	 * 根据角色Id查询权限
	 * @author chenguang </p>
	 * @date 2019-10-03 18:16:38 </p>
	 * @param roleId
	 * @return </p>
	 */
	List<String> findByRoleId(String roleId);

	/**
	 * 保存角色权限
	 * @author chenguang </p>
	 * @date 2019-10-19 15:28:35 </p>
	 * @param roleId
	 * @param permitStr </p>
	 */
	void save(String roleId, List<PermitDetail> list);

	/**
	 * 查询所有的url权限
	 * @author chenguang </p>
	 * @date 2019-10-21 09:01:21 </p>
	 * @return </p>
	 */
	List<Permission> listUrlPermission();

	/**
	 * 根据角色Id列表查询所有相关的menuId权限
	 * @author chenguang </p>
	 * @date 2019-10-22 10:50:53 </p>
	 * @param roleIds 角色Id
	 * @param type 权限类型(module;url)
	 * @return </p>
	 */
	List<String> findByTypeAndRoleIdIn(List<String> roleIds,String type);

	/**
	 * 根据角色Id删除权限关系
	 * @author chenguang </p>
	 * @date 2019-10-29 09:46:31 </p>
	 * @param roleIds </p>
	 */
	void removeByRoleId(List<String> roleIds);

	/**
	 * 更新权限信息
	 * @author chenguang </p>
	 * @date 2019-10-29 12:03:06 </p>
	 * @param id
	 * @param operateBtns
	 * @param tableBtns
	 * @param oldOperateBtns
	 * @param oldTableBtns </p>
	 */
	void updatePermission(String id, String operateBtns, String tableBtns, String oldOperateBtns, String oldTableBtns);

	/**
	 * 删除资源数据id对应的所有的权限(有点累,皮一下(●′ω`●) )
	 * @author chenguang </p>
	 * @date 2019-10-29 14:51:13 </p>
	 * @param listMenuId </p>
	 */
	void deleteByResourceDataId(List<String> listMenuId);

	/**
	 * 查询所有权限
	 * @author chenguang </p>
	 * @date 2020-06-01 10:28:33 </p>
	 * @return </p>
	 */
	List<Permission> listPermission();

	/**
	 * 获取角色的权限树
	 * @author chenguang </p>
	 * @date 2020年11月24日上午9:02:59</p>
	 * @param roleId
	 * @return</p>
	 */
	Map<String, Object> getTree(String roleId);

	List<Permission> findByMenuIdContaining(String btnStr);

	List<Permission> findByDelFlagAndResourceDataIdContaining(String delFlag, String resourceDataId);

	/**
	 * 删除按钮权限(权限资源的按钮有所删除会触发此方法)
	 * @author chenguang
	 * @date 2020年12月27日下午9:27:57
	 * @param id
	 * @param delBtns
	 */
	void deleteBtnsByResourceId(String id, List<String> delBtns);

	/**
	 * 获取用户角色树
	 * @return
	 */
	List<User> getUserRole(String roleId);

	/**
	 * 添加角色用户
	 * @param roleId
	 * @param userIds
	 * @throws Exception
	 */
	void addMember(String roleId, List<String> userIds) throws Exception;

	/**
	 * 移除角色用户
	 * @param roleId
	 * @param userIds
	 * @throws Exception
	 */
	void removeMember(String roleId, List<String> userIds) throws Exception;
	/**
	 * 获取用户树
	 * @author chenguang
	 * @date 2021年7月13日上午10:32:39
	 * @param roleId
	 * @return
	 */
	List<ZtreeEntity> getUserTree(String roleId);

}
