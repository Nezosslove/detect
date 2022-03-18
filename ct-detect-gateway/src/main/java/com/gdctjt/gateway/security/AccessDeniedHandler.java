package com.gdctjt.gateway.security;

import java.nio.charset.Charset;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;


/**
 * 自定义鉴权失败处理器
 * @author chenguang
 * @date 2018-10-30 11:07:08
 */
@Component
public class AccessDeniedHandler{


	public byte[] handle(ServerHttpRequest request, Exception accessDeniedException) throws Exception
	{
		RestResult<String> restResult = null;
		if(accessDeniedException.getMessage().equals(RestCode.UNAUTHORIZED.getMessage()))
		{
			restResult = RestResult.failure(RestCode.UNAUTHORIZED);
			restResult.setData(request.getURI().getPath());
		}
		else if(accessDeniedException.getMessage().equals(RestCode.FORBIDDEN.getMessage()))
		{
			restResult = RestResult.failure(RestCode.FORBIDDEN);
		}
		Gson gson = new Gson();
		String rs = gson.toJson(restResult);
		byte[] bytes = rs.getBytes(Charset.forName("UTF-8"));
		return bytes;
	}


}
