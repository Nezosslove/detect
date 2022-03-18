package com.gdctjt.authority.security.accessdecisionmanager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.access.AccessDecisionManager;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.FilterInvocation;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;

/**
 * 自定义鉴权管理器
 * @author chenguang
 * @date 2019-07-10 17:25:30
 */
public class CustomAccessDecisionManager implements AccessDecisionManager {

	private RedisUtil redisUtil;

	public CustomAccessDecisionManager(RedisUtil redisUtil){
		this.redisUtil = redisUtil;
	}

	@Override
	public void decide(Authentication authentication, Object object, Collection<ConfigAttribute> configAttributes)
			throws AccessDeniedException, InsufficientAuthenticationException {
		FilterInvocation fi = (FilterInvocation)object;
		HttpServletRequest request = fi.getHttpRequest();
		String url = request.getRequestURI();
		if(isSwagger(url))
		{
			return;
		}
		Object userDetail = authentication.getPrincipal();
		String username = "";
		String userId = "";
		String originalName = "";
		List<String> roleIds = new ArrayList<String>();
		boolean voteResult = false;
		for (ConfigAttribute attribute : configAttributes)
		{
			if(attribute.getAttribute().equals(Constant.authority.PERMIT_ALL_RESOURCES))
			{
				return;
			}
		}
		for (ConfigAttribute attribute : configAttributes)
		{
			if(attribute.getAttribute().equals(Constant.authority.INVALID_URL))
			{
				throw new AccessDeniedException("当前链接已失效,无法访问");
			}
			if(attribute.getAttribute().equals(Constant.authority.PUBLIC_RESOURCES))
			{
				voteResult = true;
				break;
			}
		}
		try {
			username = Util.reflect.getString(userDetail, "username");
			userId = Util.reflect.getString(userDetail, "userId");
			originalName = Util.reflect.getString(userDetail, "originalName");
		} catch (Exception e) {
			e.printStackTrace();
		}
		List<Object> listRoleIds = redisUtil.lGet(Constant.authority.REDIS_USER_ROLE+userId, 0, -1);
		for (Object roleId : listRoleIds)
		{
			roleIds.add((String) roleId);
		}
		for (ConfigAttribute attribute : configAttributes)
		{
			if(roleIds.contains(attribute.getAttribute()))
			{
				voteResult = true;
				break;
			}
		}
		if(voteResult)
		{
			request.setAttribute("username", username);
			request.setAttribute("userId", userId);
			request.setAttribute("originalName", originalName);
			request.setAttribute("role", roleIds);
			return ;
		}
		else
		{
			throw new AccessDeniedException("没有权限，禁止访问");
		}

	}
	/**
	 * 是否为swagger接口访问请求
	 * @author chenguang </p>
	 * @date 2020-06-11 09:11:05 </p>
	 * @param url
	 * @return </p>
	 */
    private boolean isSwagger(String url) {
    	if(url.indexOf("doc.html") != -1 || url.indexOf("favicon.ico") != -1 || url.indexOf("webjars/bycdao-ui") != -1 || url.indexOf("swagger-resources") != -1 || url.indexOf("v2/api-docs") != -1)
    	{
    		return true;
    	}
		return false;
	 }

	@Override
	public boolean supports(ConfigAttribute attribute) {
		return true;
	}

	@Override
	public boolean supports(Class<?> clazz) {
		return FilterInvocation.class.equals(clazz);
	}



}
