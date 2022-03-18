package com.gdctjt.authority.security.userDetailService;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.gdctjt.authority.security.userdetail.UserDetail;
import com.gdctjt.authority.sys.bs.user.User;
import com.gdctjt.core.utils.Util;

/**
 * 基础userDetailservice类
 * @author chenguang
 * @date 2019-03-16 10:05:47
 */
public abstract class BaseUserDetailService implements UserDetailsService {

    
	@Override
    public UserDetails loadUserByUsername(String var1) throws UsernameNotFoundException {
        User user = getUser(var1);
        if(Util.blank.isNotBlank(user))
        {
        	UserDetail userDetail = new UserDetail();
            userDetail.setPassword(user.getPassword());
    		userDetail.setUsername(user.getLoginname());
    		userDetail.setUserId(user.getId());
    		userDetail.setOriginalName(user.getUsername());
    		userDetail.setStatus(user.getStatus());
            return userDetail;
        }
        return null;
    }

    protected abstract User getUser(String var1) ;
}
