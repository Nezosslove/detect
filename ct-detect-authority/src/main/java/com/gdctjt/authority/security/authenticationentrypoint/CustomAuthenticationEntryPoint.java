package com.gdctjt.authority.security.authenticationentrypoint;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;

import com.google.gson.Gson;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;

/**
 * 未登录用户请求资源进入
 * @author chenguang
 * @date 2019-07-08 14:40:03
 */
public class CustomAuthenticationEntryPoint extends LoginUrlAuthenticationEntryPoint {

	/**
	 * @param loginFormUrl
	 */
	public CustomAuthenticationEntryPoint(String loginFormUrl) {
		super(loginFormUrl);
	}

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		System.err.println(authException.getClass());
		System.err.println(authException.getLocalizedMessage());
		RestResult<String> restResult = null;
		if(authException.getLocalizedMessage().equals(RestCode.INVALID_TOKEN.getMessage()))
		{
			restResult = RestResult.failure(RestCode.INVALID_TOKEN);
		}
		else
		{
			restResult = RestResult.failure(RestCode.LOGIN_FAILURE);
		}
    	String json = new Gson().toJson(restResult);
    	response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		PrintWriter writer = response.getWriter();
		writer.write(json);
		writer.flush();
		writer.close();
	}

}
