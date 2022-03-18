package com.gdctjt.gateway.security;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Component;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.AuthenticationEntity;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.gateway.feign.authority.IUserFeign;
import com.gdctjt.gateway.util.BaseUtil;

/**
 * 自定义认证管理器
 * @author chenguang
 * @date 2018-06-27 09:08:14
 */
@Component
public class AuthenticationManager
{
	@SuppressWarnings("unchecked")
	public AuthenticationEntity authenticate(AuthenticationEntity authentication) throws Exception
	{
		if(authentication == null)
		{
			throw new Exception(RestCode.UNLOGIN.getMessage());
		}
		String token = (String)authentication.getPrincipal();
		// 问题1，用@Autowired注解获取会报错，使用spring上下文获取
		IUserFeign userFeign = BaseUtil.appContext.getBean(IUserFeign.class);
		// 问题2：线程堵塞，异步调用feign服务接口（使用CompletableFuture.supplyAsync异步调用解决）
		CompletableFuture<RestResult<?>> rest = CompletableFuture.supplyAsync(() ->
		{
			return userFeign.user(token);
		});
		RestResult<?> restResult = rest.get();
		if(restResult.getCode() == RestCode.INVALID_TOKEN.getCode())
		{
			throw new Exception(RestCode.INVALID_TOKEN.getMessage());
		}
		Object principal = ((Map<String, Object>)restResult.getData()).get(Constant.authority.PRINCIPAL);
		AuthenticationEntity auth = new AuthenticationEntity(principal, "");
		auth.setAuthenticated(true);
		return auth;

	}

}
