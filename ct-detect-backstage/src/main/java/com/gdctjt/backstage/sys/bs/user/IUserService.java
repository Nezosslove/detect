package com.gdctjt.backstage.sys.bs.user;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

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
	 * @param
	 * @return
	 */
	Page<User> listJson(String search, UserRequest userRequest, String sort, String direction, Pageable pageable);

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
	 * @param userIds
	 * @param password
	 */
	void resetPassword(List<String> userIds, String password);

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

	/**
	 * 获取指定用户的角色信息
	 * @author houxiaohui
	 * @date 2022/3/25 14:29
	 * @param userId	用户Id
	 * @return java.lang.String
	 */
	Map<String, String> getUserRoleInfo(String userId);

	/**
	 * 获取指定用户的单位信息
	 * @author houxiaohui
	 * @date 2022/3/25 14:30
	 * @param userId	用户Id
	 * @return java.lang.String
	 */
	Map<String, String> getUserDeptInfo(String userId);

	/**
	 * 验证员工号唯一
	 * @author houxiaohui
	 * @date 2022/3/28 13:51
	 * @param userId	用户名
	 * @param employeeNumber	员工号
	 * @return java.lang.Boolean
	 */
	Boolean validateEmployeeNumber(String userId, String employeeNumber);


	/**
	 * 获取用户列表信息
	 * @author zhangke
	 * @date 2021/8/11 15:24
	 * @param search 姓名或手机号
	 * @return List<User>
	 */
	List<User> findByUserNameOrPhone(String search);

	/**
	 * 修改密码
	 * @author houxiaohui
	 * @date 2022/4/7 16:57
	 * @param userId	用户Id
	 * @param password	密码
	 * @return void
	 */
	void changePassword(String userId, String password);

	/**
	 * 根据用户idList查询对应的用户签名sessionId
	 * @author linjianhui
	 * @date 2022/6/24 14:09
	 * @param idList	用户IdList
	 */
	Map<String, String> getSignatureMap(List<String> idList);

	/**
	 * 获取指定用户简短信息
	 * @author houxiaohui
	 * @date 2022/6/30 16:30
	 * @param idList	用户IdList
	 * @return java.util.List<com.gdctjt.backstage.sys.bs.user.UserSimpleVo>
	 */
	List<UserSimpleVo> getUserSimpleVoList(List<String> idList);

	/**
	 * 更新用户电子签名
	 * @author houxiaohui
	 * @date 2022/7/1 14:10
	 * @param userId	用户Id
	 * @param signSessionId	电子签名附件Id
	 * @return void
	 */
	void updateSignatureSessionId(String userId, String signSessionId);

	/**
	 * 获取用户ids
	 * @author zhangke
	 * @date 2021/8/2 14:32
	 * @param userName 用户名
	 * @return List<String>
	 */
	List<String> findIdsByUserNameLike(String userName);

	/**
	  * 根据用户姓名获取用户list
	  * @author: yekuncai
	  * @date: 2023/2/24 11:22
	  * @param usernameList
	  * @return:
	  */
	List<User> findByUsernameIn(List<String> usernameList);
}
