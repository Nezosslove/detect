package com.gdctjt.backstage.sys.bs.user;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;

/**
 * 用户接口
 * @author chenguang
 * @date 2019-06-25 14:37:22
 */
public interface IUserService extends IBackService<User> 
{

	/**
	 * 通过用户名查询用户
	 * @author chenguang </p>
	 * @date 2019-07-10 17:16:53 </p>
	 * @param userAccount
	 * @return </p>
	 */
	User findByLoginname(String userAccount);

	/**
	 * 通过电话号码查询用户
	 * @author chenguang </p>
	 * @date 2019-07-10 17:17:07 </p>
	 * @param phone
	 * @return </p>
	 */
	User findByPhone(String phone);

	/**
	 * 根据部门id查询用户列表数据
	 * @author chenguang
	 * @date 2021年7月12日上午10:41:57
	 * @param search
	 * @param deptId
	 * @param buildPageRequest
	 * @return
	 */
//	Page<User> listJson(String deptId, Pageable buildPageRequest);

	/**
	 * 查询所有用户
	 * @author chenguang </p>
	 * @date 2020-06-01 10:17:28 </p>
	 * @return </p>
	 */
	List<User> findAll();

	/**
	 * 删除用户数据
	 * @author chenguang </p>
	 * @date 2020-06-01 16:19:21 </p>
	 * @param userIds </p>
	 */
	void removeByIdIn(List<String> userIds);

	/**
	 * 验证用户名唯一性
	 * @author chenguang </p>
	 * @date 2020年10月1日下午8:45:02</p>
	 * @param loginname
	 * @param id
	 * @return</p>
	 */
	Boolean validateLoginname(String loginname, String id);

	/**
	 * 验证邮箱唯一性
	 * @author chenguang </p>
	 * @date 2020年10月1日下午8:49:10</p>
	 * @param email
	 * @param id
	 * @return</p>
	 */
	Boolean validateEmail(String email, String id);

	/**
	 * 验证手机号码唯一性
	 * @author chenguang </p>
	 * @date 2020年10月1日下午8:48:39</p>
	 * @param phone
	 * @param id
	 * @return</p>
	 */
	Boolean validatePhone(String phone, String id);

	/**
	 * 保存用户信息
	 * @author chenguang </p>
	 * @date 2020年10月3日上午10:05:00</p>
	 * @param user
	 * @return</p>
	 */
	void save(User user);

	/**
	 * 根据删除标识查询用户
	 * @author chenguang </p>
	 * @date 2020年11月30日下午2:08:07</p>
	 * @return</p>
	 */
	List<User> findByDelFlag(String delFlag);

	/**
	 * 保存更新用户头像信息
	 * @author chenguang </p>
	 * @date 2020年12月27日上午10:28:39</p>
	 * @param userId
	 * @param avator</p>
	 */
	void updateAvator(String userId, String avator);

	/**
	 * 重置密码
	 * @param userId
	 * @param password
	 */
	void resetPassword(String userId, String password);

	/**
	 * 账户锁定/解除锁定
	 * @param userId
	 * @param isLock
	 */
	void forbid(String userId, String isLock);
	
	/**
	 * 通过角色id查询用户
	 * @author durenniu
	 * @date 2021-11-19 16:02:44
	 * @param roleList
	 * @return
	 */
	List<User> findByRoleIdList(List<String> roleList);
	
	
	/**
	 * 通过部门id查询用户
	 * @author durenniu
	 * @date 2021-11-19 16:02:44
	 * @param deptList
	 * @return
	 */
	List<User> findByDeptIdList(List<String> deptList);
	
	
	/**
	 * 通过ids查询用户
	 * @author durenniu
	 * @date 2021-11-19 16:02:44
	 * @param idList
	 * @return
	 */
	List<User> findByIdList(List<String> idList);

	/**
	 * 获取用户角色编码
	 * @author durenniu
	 * @date 2021-12-25 14:41:44
	 * @param userId
	 * @return
	 */
	List<String> getUserRoleCodes(String userId);

	/**
	 * 角色用户树
	 * @author durenniu
	 * @date 2021-12-25 14:46:43
	 * @param roleIds
	 * @param userIds
	 * @param nocheck
	 * @return
	 */
	List<ZtreeEntity> getRoleUserTree(String roleIds, String userIds, Boolean nocheck);

}
