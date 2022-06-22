package com.gdctjt.gateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.AuthenticationEntity;
import com.gdctjt.core.utils.Util;
import com.gdctjt.gateway.filter.global.CustomGlobalFilter;
import com.gdctjt.gateway.security.AuthenticationEntryPoint;
import com.gdctjt.gateway.security.AuthenticationManager;
import com.gdctjt.gateway.security.TokenExtractor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 认证过滤器
 * @author chenguang
 * @date 2018-10-30 09:05:30
 */
@Component
@Slf4j
public class AuthenticationFilter implements CustomGlobalFilter {
    @Autowired
	private TokenExtractor tokenExtractor;
    @Autowired
    private AuthenticationEntryPoint authenticationEntryPoint;
    @Autowired
	private AuthenticationManager authenticationManager;
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		if (shouldFilter(exchange))
		{
			ServerHttpRequest request = exchange.getRequest();
		    AuthenticationEntity authResult = null;
			try {
					//1.获取请求头部的令牌
					AuthenticationEntity authentication = tokenExtractor.extract(request);
					//2.认证用户是否登录
					authResult = authenticationManager.authenticate(authentication);
					exchange.getAttributes().put(Constant.gateway.TOKEN, authentication.getPrincipal());
				}
			catch (Exception authException)
			{ 
				log.error(Util.exceptionUtil.stackTraceToString(authException));
				//认证失败,用户未登录
				DataBuffer buffer = null;
				byte[] bytes = null;
				try
				{
					bytes = authenticationEntryPoint.commence(authException);
					exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
					buffer = exchange.getResponse().bufferFactory().wrap(bytes);
                    exchange.getResponse().getHeaders().add("Content-Type", "application/json;charset=UTF-8");
					return exchange.getResponse().writeWith(Flux.just(buffer));
				}
				catch(Exception e)
				{
					log.error(Util.exceptionUtil.stackTraceToString(e));
				}
				finally
				{
					if(bytes != null)
					{
						bytes = null;
					}
				}
			}
			exchange.getAttributes().put(Constant.gateway.AUTHENTICATED_FLAG, "true");
			exchange.getAttributes().put(Constant.gateway.AUTH_RESULT, authResult);
		}
		return chain.filter(exchange);

	}

	@Override
	public int getOrder() {
		return -499;
	}

	@Override
	public boolean shouldFilter(ServerWebExchange exchange)
	{
		//如果是允许请求，则不需要鉴权
		boolean isAllowRequest = exchange.getAttributes().get(Constant.gateway.ALLOW_REQUEST).equals("true");
		if(isAllowRequest)
		{
			return false;
		}
		return true;
	}


}
