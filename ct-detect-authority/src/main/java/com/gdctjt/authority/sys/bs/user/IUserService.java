package com.gdctjt.authority.sys.bs.user;

import com.gdctjt.core.service.IService;

/**
 * 用户接口
 * @author chenguang
 * @date 2019-06-25 14:37:22
 */
public interface IUserService extends IService<User> {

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
}
