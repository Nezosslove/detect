package com.gdctjt.authority.security.accessdeniedhandler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;

import com.google.gson.Gson;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;


/**
 * 已授权用户请求权限之外的资源
 * @author chenguang
 * @date 2019-07-09 14:43:59
 */
public class AccessDeniedHandler extends AccessDeniedHandlerImpl  {

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException, ServletException {
		    	RestResult<String> restResult = RestResult.failure(RestCode.UNAUTHORIZED);
		    	restResult.setMsg(accessDeniedException.getMessage());
		    	String json = new Gson().toJson(restResult);
		    	response.setContentType("application/json");
				response.setCharacterEncoding("UTF-8");
				PrintWriter writer = response.getWriter();
				writer.write(json);
				writer.flush();
				writer.close();
	}

}
