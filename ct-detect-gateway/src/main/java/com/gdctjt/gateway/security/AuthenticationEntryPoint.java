package com.gdctjt.gateway.security;

import java.io.IOException;
import java.nio.charset.Charset;

import org.springframework.stereotype.Component;

import com.google.gson.Gson;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;

/**
 * 未认证用户请求资源会进入到这个端点
 * @author chenguang
 * @date 2018-10-30 09:36:29
 */
@Component
public class AuthenticationEntryPoint{

	public byte[] commence(Exception authException) throws IOException {
		RestResult<String> restResult = null;
		if(authException.getMessage().equals(RestCode.UNLOGIN.getMessage()))
		{//未登陆
			restResult = RestResult.failure(RestCode.UNLOGIN);
		}else if (authException.getMessage().equals(RestCode.INVALID_TOKEN.getMessage()))
		{//无效令牌
			restResult = RestResult.failure(RestCode.INVALID_TOKEN);
		}
		Gson gson = new Gson();
		String rs = gson.toJson(restResult);
		byte[] bytes = rs.getBytes(Charset.forName("UTF-8"));
		return bytes;

	}
}
