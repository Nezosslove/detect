package com.gdctjt.authority.security.provider;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.gdctjt.authority.security.authenticationtoken.MobileAuthenticationToken;
import com.gdctjt.core.utils.Util;

/**
 * 手机验证码登录
 * @author chenguang
 * @date 2019-03-13 20:15:11
 */
public class MobileAuthenticationProvider extends AbstractCustomProvider {

	 private UserDetailsService userDetailsService;

	    
		@Override
	    protected void additionalAuthenticationChecks(UserDetails details, Authentication authentication) throws AuthenticationException {

	        if( Util.blank.isBlank(details))
	        {
	            throw new BadCredentialsException(this.messages.getMessage("MobileAuthenticationProvider", "Not Found Binding User"));
	        }
	        else
	        {
	            String presentedPassword = authentication.getCredentials().toString();
	            // 验证码验证，调用公共服务查询 key 为authentication.getPrincipal()的value， 并判断其与验证码是否匹配
	            if(!"1000".equals(presentedPassword)){
	                throw new BadCredentialsException(this.messages.getMessage("MobileAuthenticationProvider", "Bad verifyCode"));
	            }
	        }
	    }

	    @Override
	    protected Authentication createSuccessAuthentication(Object principal, Authentication authentication, UserDetails user) {
	    	UsernamePasswordAuthenticationToken result = new UsernamePasswordAuthenticationToken(principal, authentication.getCredentials(), user.getAuthorities());
	        result.setDetails(authentication.getDetails());
	        return result;
	    }

	    @Override
	    protected UserDetails retrieveUser(String phone, Authentication authentication) throws AuthenticationException {
	        UserDetails loadedUser;
	        try {
	            loadedUser = this.getUserDetailsService().loadUserByUsername(phone);
	        } catch (UsernameNotFoundException var6) {
	            throw var6;
	        } catch (Exception var7) {
	            throw new InternalAuthenticationServiceException(var7.getMessage(), var7);
	        }
	            return loadedUser;
	    }

	    @Override
	    public boolean supports(Class<?> authentication) {
	        return (MobileAuthenticationToken.class.isAssignableFrom(authentication));
	    }

	    public UserDetailsService getUserDetailsService() {
	        return userDetailsService;
	    }

	    public void setUserDetailsService(UserDetailsService userDetailsService) {
	        this.userDetailsService = userDetailsService;
	    }

}
