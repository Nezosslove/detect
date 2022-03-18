package com.gdctjt.authority.security.authenticationtoken;

import org.springframework.security.authentication.AbstractAuthenticationToken;

/**
 * 手机验证码的自定义token
 * @author chenguang
 * @date 2021年7月19日上午9:05:16
 */
@SuppressWarnings("serial")
public class MobileAuthenticationToken extends AbstractAuthenticationToken {

	private final Object phone;
	private Object verifycode;

	public MobileAuthenticationToken(Object principal, Object credentials) {
		super(null);
		this.phone = principal;
		this.verifycode = credentials;
		setAuthenticated(false);
	}

	@Override
	public Object getCredentials() {
		return verifycode;
	}

	@Override
	public Object getPrincipal() {
		return phone;
	}

}
