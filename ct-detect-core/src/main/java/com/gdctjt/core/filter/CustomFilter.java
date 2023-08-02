package com.gdctjt.core.filter;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.gdctjt.core.constants.Constant;
import org.springframework.core.annotation.Order;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.google.gson.Gson;

/**
 * 过滤器
 * @author chenguang
 * @date 2018-10-31 11:23:42
 */
@Order(1)
@WebFilter(filterName="customFilter", urlPatterns="/*", asyncSupported = true)
public class CustomFilter implements Filter {

	@Override
	public void destroy()
	{
		
	}

	
	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException
	{
		HttpServletRequest request = (HttpServletRequest)servletRequest;
		HttpServletResponse response = (HttpServletResponse)servletResponse;
		String securityHeader = request.getHeader("gateway");
		String feignHeader = request.getHeader(Constant.authority.FEIGN_FLAG);
		RestResult<String> result = null;
		String uri = request.getRequestURI();
		boolean flag = false;
		if(uri.contains("swagger") || uri.contains("api-docs") || uri.contains("actuator")
				|| uri.contains("reportJsp") || uri.contains("favicon.ico") || uri.contains("raqsoft")
				 || uri.contains("reportServlet") || uri.contains("myWebSocket"))
		{
			flag = true;
		}
		if(Util.blank.isBlank(securityHeader) && Util.blank.isBlank(feignHeader) && !flag)
		{//如果请求不是来源于网关、服务内部、swagger，则全部禁止访问
			result = new RestResult<String>(RestCode.UNAUTHORIZED.getCode(), RestCode.UNAUTHORIZED.getMessage());
			response.setContentType("application/json");
			response.setCharacterEncoding("UTF-8");
		    String json = new Gson().toJson(result);
			PrintWriter writer = response.getWriter();
			writer.write(json);
			writer.flush();
			writer.close();
		}else {
			chain.doFilter(servletRequest,servletResponse);
		}
	}

	@Override
	public void init(FilterConfig arg0) throws ServletException
	{
		
	}

}
