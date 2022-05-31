package com.gdctjt.gateway.security;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.google.gson.Gson;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.AuthenticationEntity;
import com.gdctjt.core.utils.Util;
import com.gdctjt.gateway.exception.AccessDeniedException;
import com.gdctjt.redis.util.RedisUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 自定义鉴权管理器
 * @author chenguang
 * @date 2018-06-27 09:25:49
 */
@Component
@Slf4j
public class AccessDecisionManager{
	@Autowired
	private RedisUtil redisUtil;

	@SuppressWarnings("unchecked")
	public void decide(HttpHeaders headers, AuthenticationEntity authentication, ServerHttpRequest  request, List<String> configAttributes, ServerWebExchange  exchange)
			throws AccessDeniedException{
		boolean isDecide = false; //鉴权标记

        List<String> hasRoles = new ArrayList<String>();
        String userId = null;
        String userName = null;
        String originalName = null;
        try
		{
			//资源服务器中取得的用户凭证是以map形式存储的
        	Map<String, String> map = (Map<String, String>)authentication.getPrincipal();
			userId = map.get(Constant.authority.USERID);
			userName = map.get(Constant.authority.USERNAME);
			originalName = map.get(Constant.authority.ORIGINAL_NAME);
			hasRoles = getHasRoles(userId);
		}
		catch(Exception e)
		{
			log.error(e.getLocalizedMessage());
		}

        for (String configAttribute : configAttributes)
		{
        	if(configAttribute.equals("public") || configAttribute.equals("personal"))
        	{//公共模块请求,无需鉴权 || 个人权限拥有
        		storeUserData(headers, exchange,userId,hasRoles,userName,originalName);
            	return;
            }
        }

        for (String configAttribute : configAttributes)
        {
        	if(configAttribute.equals("none"))
        	{
            	throw new AccessDeniedException(RestCode.FORBIDDEN.getMessage());
            }
        }

        //鉴权,只要所需角色列表中的任意一个存在于用户当前拥有的角色列表中即通过
        for (String configAttribute : configAttributes) 	{
			  if(hasRoles.contains( configAttribute))
			  {
				  isDecide = true;
				  break;
			  }
		}


        if(isDecide){
        	storeUserData(headers, exchange,userId,hasRoles,userName,originalName);
        	return;
        }else {
           throw new AccessDeniedException(RestCode.UNAUTHORIZED.getMessage());
		}
	}

	/**
	 * 保存用户基本权限信息至request
	 * @author chenguang
	 * @date 2021年7月16日上午9:49:43
	 */
	private void storeUserData(HttpHeaders headers, ServerWebExchange  exchange, String userId, List<String> userRoles , String userName,String originalName)
	{
		exchange.getAttributes().put("userRoles", userRoles);
		exchange.getAttributes().put("userRole", userRoles);
		exchange.getAttributes().put("userId", userId);
		String token = ((String) exchange.getAttributes().get(Constant.gateway.TOKEN)).split(" ")[1];
		try {
			headers.set("token", token);
			headers.set("userId", userId);
			headers.set("userRoles", new Gson().toJson(userRoles));
			headers.set("userRole", new Gson().toJson(userRoles));
			headers.set("originalName",URLEncoder.encode(originalName,"UTF-8"));
			headers.set("userName", URLEncoder.encode(userName,"UTF-8"));
		} catch (Exception  e) {
			log.error("保存用户基本权限信息至request::" + Util.exceptionUtil.stackTraceToString(e));
		}
	}


	/**
	 * 获取当前认证用户拥有的权限
	 * @author chenguang
	 * @date 2018-07-05 09:18:35
	 * @param key
	 * @return
	 */
	public List<String> getHasRoles(String userId){
		List<Object> list = redisUtil.lGet(Constant.authority.REDIS_USER_ROLE+userId,0,-1);
		return list.stream().map(obj -> {return String.valueOf(obj);}).collect(Collectors.toList());
	}

}
