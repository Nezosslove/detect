package com.gdctjt.gateway.exception;

/**
 * 鉴权异常
 * @author chenguang
 * @date 2018-10-30 09:42:55
 */
public class AuthenticationException extends Exception {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public AuthenticationException(String message)
	{
		super(message);
	}
}
