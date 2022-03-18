package com.gdctjt.core.model;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

@Data
public class AuthenticationEntity implements Serializable {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 用户凭证
	 */
	private final Object principal;
	/**
	 * 密码
	 */
	private final Object credentials;
	private boolean authenticated = false;
	private List<String> authorities;
	public AuthenticationEntity(Object principal, Object credentials)
	{
		super();
		this.principal = principal;
		this.credentials = credentials;
	}
}
