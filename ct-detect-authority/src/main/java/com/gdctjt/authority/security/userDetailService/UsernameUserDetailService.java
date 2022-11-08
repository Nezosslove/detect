package com.gdctjt.authority.security.userDetailService;

import com.gdctjt.core.utils.Util;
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
	protected User getUser(String var1) {
		//根据账号获取用户
		User userByLoginname = userService.findByLoginname(var1);
		//根据手机号获取用户
		User userByPhone = userService.findByPhone(var1);
		//都为空抛异常
		if(Util.blank.isBlank(userByLoginname) && Util.blank.isBlank(userByPhone))
		{
			throw new UsernameNotFoundException(RestCode.WRONG_CREDENTIAL.getMessage());
		}
		else
		{
			if(Util.blank.isNotBlank(userByLoginname))
			{
				LOGGER.info("用户'" + userByLoginname.getUsername() + "'登陆成功");
				return userByLoginname;
			}
			else
			{
				LOGGER.info("用户'" + userByPhone.getUsername() + "'登陆成功");
				return userByPhone;
			}
		}
	}
}
