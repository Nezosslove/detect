package com.gdctjt.authority.security.provider;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.gdctjt.authority.security.authenticationtoken.UsernamePwdAuthenticationToken;
import com.gdctjt.authority.security.userdetail.UserDetail;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.utils.Util;

/**
 * 自定义用户名密码登录（提供者模式）
 * @author chenguang
 * @date 2019-07-09 09:00:20
 */
public class UsernameAuthenticationProvider extends AbstractCustomProvider {

	private PasswordEncoder passwordEncoder;

	private UserDetailsService userDetailsService;

	
	@Override
	protected void additionalAuthenticationChecks(UserDetails userDetail, Authentication authentication)
			throws AuthenticationException {
		   if(Util.blank.isBlank(userDetail))
		   { // 账号不存在
			   throw new UsernameNotFoundException(RestCode.WRONG_CREDENTIAL.getMessage());
		   }
		   checkAccountStatus((UserDetail) userDetail);
           String password = (String) authentication.getCredentials();
           if(!passwordEncoder.matches(password, userDetail.getPassword().substring(8)))
           {
        	   throw new BadCredentialsException(RestCode.WRONG_PASSWORD.getMessage());
           }
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return (UsernamePwdAuthenticationToken.class.isAssignableFrom(authentication));
	}

	@Override
	protected Authentication createSuccessAuthentication(Object principal, Authentication authentication,
			UserDetails user) {
		UsernamePasswordAuthenticationToken result = new UsernamePasswordAuthenticationToken(principal, authentication.getCredentials(), authentication.getAuthorities());
        result.setDetails(authentication.getDetails());
        return result;
	}

	@Override
	protected UserDetails retrieveUser(String userAccount, Authentication authentication) throws AuthenticationException {
		UserDetails loadedUser;
        try {
            loadedUser = this.getUserDetailsService().loadUserByUsername(userAccount);
        } catch (UsernameNotFoundException var6) {
            throw var6;
        } catch (Exception var7) {
            throw new InternalAuthenticationServiceException(var7.getMessage(), var7);
        }
            return loadedUser;
	}

	public PasswordEncoder getPasswordEncoder() {
		return passwordEncoder;
	}

	public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
	}

	public UserDetailsService getUserDetailsService() {
		return userDetailsService;
	}

	public void setUserDetailsService(UserDetailsService userDetailsService) {
		this.userDetailsService = userDetailsService;
	}

}
