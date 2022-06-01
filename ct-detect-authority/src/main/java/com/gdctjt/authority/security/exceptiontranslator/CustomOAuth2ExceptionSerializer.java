package com.gdctjt.authority.security.exceptiontranslator;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;


public class CustomOAuth2ExceptionSerializer extends StdSerializer<CustomOAuth2Exception> {

	/**
	 *
	 */
	private static final long serialVersionUID = -3389523164577315827L;

	protected CustomOAuth2ExceptionSerializer() {
		super(CustomOAuth2Exception.class);
	}

	@Override
	public void serialize(CustomOAuth2Exception exception, JsonGenerator gen, SerializerProvider provider) throws IOException {
		exception.printStackTrace();
		System.err.println(exception.getMessage());
		if(exception.getMessage().equals(RestCode.WRONG_PASSWORD.getMessage()) || exception.getMessage().equals(RestCode.WRONG_CREDENTIAL.getMessage()))
		{
			gen.writeObject(RestResult.failure(RestCode.WRONG_PASSWORD));
		}
		else if(exception.getMessage().equals(RestCode.USER_DEACTIVATE.getMessage()))
		{
			gen.writeObject(RestResult.failure(RestCode.USER_DEACTIVATE));
		}
		else
		{
			RestResult<String> restResult = RestResult.failure(RestCode.LOGIN_FAILURE);
			restResult.setMsg("登录失败，请联系管理员");
			gen.writeObject(restResult);
		}
	}

}
