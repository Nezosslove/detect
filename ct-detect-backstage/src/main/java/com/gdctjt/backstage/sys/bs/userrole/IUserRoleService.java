package com.gdctjt.backstage.sys.bs.userrole;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.sys.bs.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * 用户角色接口
 * 
 * @author chenguang
 * @date 2019-06-25 14:52:28
 */
public interface IUserRoleService extends IBackService<UserRole>
{

	/**
	 * 根据用户id查询用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-11 16:33:24
	 *       </p>
	 * @param userId
	 * @return
	 *         </p>
	 */
	List<UserRole> findByUserId(String userId);

	/**
	 * 保存更新用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-20 11:03:27
	 *       </p>
	 * @param id
	 * @param roleIds
	 *                </p>
	 */
	void saveOrUpdateByUserIdAndRoleIds(String id, String roleIds);

	/**
	 * 根据用户id删除对应的用户角色信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-20 11:21:57
	 *       </p>
	 * @param listId
	 *               </p>
	 */
	void removeByUserIds(List<String> listId);

	/**
	 * 根据角色id查询用户成员
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年10月3日下午4:20:36
	 *       </p>
	 * @param roleId
	 * @param buildPageRequest
	 * @return
	 * </p>
	 */
	Page<User> findByRoleId(String roleId, Pageable buildPageRequest);

	/**
	 * 保存用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-23 14:28:47
	 *       </p>
	 * @param id
	 * @param userIds
	 *                </p>
	 */
	void saveOrUpdateByRoleIdAndUserIds(String id, String userIds);

	/**
	 * 根据角色Id统计用户角色关系
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-29 09:40:22
	 *       </p>
	 * @param asList
	 * @return
	 *         </p>
	 */
	int countByRoleIdIn(List<String> asList);

	List<UserRole> findAll();

	/**
	 * 设置默认角色
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2021年1月26日上午10:43:32
	 *       </p>
	 * @param id
	 * </p>
	 */
	void saveDefaultRole(String id) throws Exception;

	List<UserRole> findByRoleId(String roleId);

	/**
	 * 根据id删除用户角色数据
	 * 
	 * @param id
	 */
	void deleteById(String id);

	/**
	 * 根据角色id和用户id删除角色用户数据
	 * 
	 * @param roleId
	 * @param userId
	 */
	void deleteByRoleIdAndUserId(String roleId, String userId);

	/**
	 * 根据角色idList查询用户角色关系
	 * 
	 * @author durenniu
	 * @date 2021-11-19 16:35:46
	 * @param ids
	 * @return
	 */
	public List<UserRole> findByRoleIdInAndDelFlag(List<String> ids);

	/**
	 * 查询
	 * 
	 * @author durenniu
	 * @date 2021-12-25 14:50:59
	 * @param roleIdList
	 * @return
	 */
	List<UserRole> findByRoleIdIn(List<String> roleIdList);

	/**
	 * 获取指定角色对应的用户Id
	 * @author houxiaohui
	 * @date 2022/3/24 16:02
	 * @param roleIdList	角色Id列表
	 * @return java.util.List<java.lang.String>
	 */
	List<String> findUserIdByRoleIdIn(List<String> roleIdList);

	/**
	 * 根据用户Id列表获取用户角色
	 * @author houxiaohui
	 * @date 2022/3/25 10:58
	 * @param userIdList	用户Id列表
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.userrole.UserRole>
	 */
	List<UserRole> findByUserIdIn(List<String> userIdList);

	/**
	 * 删除指定roleId数据
	 * @author houxiaohui
	 * @date 2022/3/28 16:51
	 * @param roleIds
	 * @return void
	 */
	void removeByRoleIdIn(List<String> roleIds);

	/**
	 * 删除指定roleId数据
	 * @author houxiaohui
	 * @date 2022/3/29 9:48
	 * @param roleId
	 * @return void
	 */
	void removeByRoleId(String roleId);

	/**
	 * 保存列表数据
	 * @author houxiaohui
	 * @date 2022/3/29 9:50
	 * @param userRoleList
	 * @return void
	 */
	void saveList(List<UserRole> userRoleList);

	/**
	 *
	 * @author houxiaohui
	 * @date 2022/3/29 9:54
	 * @param userIds
	 * @return java.util.Map<java.lang.String,java.util.List<java.lang.String>>
	 */
	Map<String, List<String>> getUserIdRoleIdsMap(List<String> userIds);
}
