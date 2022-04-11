package com.gdctjt.authority.sys.bs.user;

import com.gdctjt.core.constants.Constant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gdctjt.core.service.BaseService;


/**
 * 用户service
 * @author chenguang
 * @date 2019-06-25 14:37:58
 */
@Service
public class UserService extends BaseService<User> implements IUserService {
	@Autowired
    private UserRepository userRepository;

	@Override
	public User findByLoginname(String userAccount) {
		return userRepository.findByLoginnameAndDelFlag(userAccount, Constant.operate.YES);
	}

	@Override
	public User findByPhone(String phone) {
		return userRepository.findByPhoneAndDelFlag(phone, Constant.operate.YES);
	}

}
