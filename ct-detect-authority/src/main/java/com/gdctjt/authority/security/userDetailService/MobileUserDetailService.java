package com.gdctjt.authority.security.userDetailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.gdctjt.authority.sys.bs.user.IUserService;
import com.gdctjt.authority.sys.bs.user.User;

/**
 * 电话验证码认证userDetailService
 * @author chenguang
 * @date 2021年7月19日上午9:35:56
 */
@Component
public class MobileUserDetailService extends BaseUserDetailService {

	@Autowired
	private IUserService userService;

	@Override
    protected User getUser(String phone) {
        User user = userService.findByPhone(phone);
        if(user == null) {
        	throw new UsernameNotFoundException("手机号码：'" + phone+"'不存在");
		}
		return user;
    }
}
