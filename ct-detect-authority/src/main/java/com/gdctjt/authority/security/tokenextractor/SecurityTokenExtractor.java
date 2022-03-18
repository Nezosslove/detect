package com.gdctjt.authority.security.tokenextractor;

import java.util.Enumeration;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.provider.authentication.TokenExtractor;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;

import com.gdctjt.core.constants.Constant;

/**
 * 自定义令牌提取器
 * @author chenguang
 * @date 2018-06-30 21:24:00
 */
public class SecurityTokenExtractor implements TokenExtractor {

	@SuppressWarnings("static-access")
	private final static String TOKEN_PREFIX = Constant.authority.TOKEN_PREFIX;

	private final static String oauthHeadPrameter = TOKEN_PREFIX;

	@Override
	public Authentication extract(HttpServletRequest request) {
		String tokenValue = extractToken(request);
		if (tokenValue != null)
		{
			request.setAttribute(oauthHeadPrameter, tokenValue);
			PreAuthenticatedAuthenticationToken authentication = new PreAuthenticatedAuthenticationToken(tokenValue, "");
			return authentication;
		}
		return null;
	}

	/**
	 * 从请求头中获取token令牌
	 * @author chenguang
	 * @date 2018-07-05 08:30:12
	 * @param request
	 * @return
	 */
	protected String extractToken(HttpServletRequest request) {
		//这里只检查请求头,不检查请求中携带的参数
		String token = extractHeaderToken(request);
		return token;
	}

	/**
	 * 提取头部的令牌
	 * @author chenguang
	 * @date 2018-06-30 21:29:45
	 * @param request
	 * @return
	 */
	protected String extractHeaderToken(HttpServletRequest request) {
		Enumeration<String> headers = request.getHeaders(oauthHeadPrameter);
		while (headers.hasMoreElements()) {
			String value = headers.nextElement();
			if ((value.toLowerCase().startsWith(oauthHeadPrameter.toLowerCase()))) {
				//删去token前缀,截取token
				String authHeaderValue = value.substring(oauthHeadPrameter.length()).trim();
				//放入request的attribute中
				request.setAttribute(oauthHeadPrameter,
						value.substring(0, oauthHeadPrameter.length()).trim());
				int commaIndex = authHeaderValue.indexOf(',');
				if (commaIndex > 0) {
					authHeaderValue = authHeaderValue.substring(0, commaIndex);
				}
				return authHeaderValue;
			}
		}
		return null;
	}

}
