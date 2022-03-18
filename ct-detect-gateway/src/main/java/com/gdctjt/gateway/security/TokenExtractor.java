package com.gdctjt.gateway.security;

import java.util.Base64;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.AuthenticationEntity;
import com.gdctjt.core.utils.Util;

/**
 * token令牌提取器
 * @author chenguang
 * @date 2018-10-30 09:16:14
 */
@Component
public class TokenExtractor{

	
	@SuppressWarnings("static-access")
	private final static String oauthHeadPrameter = Constant.authority.TOKEN_PREFIX;

	public AuthenticationEntity extract(ServerHttpRequest request) {
		//查看请求头中有没有携带token
		String tokenValue = extractToken(request);
		if (tokenValue != null) {
			AuthenticationEntity authentication = new AuthenticationEntity(tokenValue, "");
			return authentication;
		}
		return null;
	}

	/**
	 * 查询请求头中是否携带token
	 * @author chenguang
	 * @date 2018-07-17 09:55:27
	 * @param request
	 * @return
	 */
	protected String extractToken(ServerHttpRequest request) {
		//这里只检查请求头,不检查请求中携带的参数
		String token = extractHeaderToken(request);
		return token;
	}

	/**
	 * 提取头部的令牌
	 * @author chenguang </p>
	 * @date 2018-10-30 09:29:13 </p>
	 * @param request
	 * @return </p>
	 */
	
	protected String extractHeaderToken(ServerHttpRequest request) {
		HttpHeaders headers = request.getHeaders();
		List<String> list = headers.get(oauthHeadPrameter);
		if(Util.blank.isNotBlank(list))
		{
			return list.get(0);
		}
		else
		{
			String token = request.getQueryParams().getFirst(oauthHeadPrameter);
			if(token != null)
			{
				return new String(Base64.getDecoder().decode(token));
			}
			return null;
		}
	}

}
