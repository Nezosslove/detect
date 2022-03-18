package com.gdctjt.authority.security.userDetailService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.gdctjt.authority.sys.bs.user.IUserService;
import com.gdctjt.authority.sys.bs.user.User;
import com.gdctjt.core.enums.RestCode;

/**
 * 用户密码认证userDetailService
 * @author chenguang
 * @date 2018-06-27 14:03:39
 */
@Component
public class UsernameUserDetailService extends BaseUserDetailService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UsernameUserDetailService.class);

	@Autowired
	private IUserService userService;

	@Override
	protected User getUser(String userAccount) {
		User user = userService.findByLoginname(userAccount);
		if(user == null) {
			throw new UsernameNotFoundException(RestCode.WRONG_CREDENTIAL.getMessage());
		}
		LOGGER.info("用户'" + user.getUsername() + "'登陆成功");
		return user;
	}
}
