package com.gdctjt.authority.security.exceptiontranslator;

import org.springframework.security.oauth2.common.exceptions.OAuth2Exception;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize(using = CustomOAuth2ExceptionSerializer.class)
public class CustomOAuth2Exception extends OAuth2Exception {

	/**
	 *
	 */
	private static final long serialVersionUID = -8661119871843068498L;

	public CustomOAuth2Exception(String msg) {
		super(msg);
	}

}
