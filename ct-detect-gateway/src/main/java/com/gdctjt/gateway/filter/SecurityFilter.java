package com.gdctjt.gateway.filter;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.AuthenticationEntity;
import com.gdctjt.core.utils.Util;
import com.gdctjt.gateway.exception.AccessDeniedException;
import com.gdctjt.gateway.filter.global.CustomGlobalFilter;
import com.gdctjt.gateway.security.AccessDecisionManager;
import com.gdctjt.gateway.security.AccessDeniedHandler;
import com.gdctjt.gateway.security.MetaDataSource;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 鉴权过滤器
 * @author chenguang
 * @date 2018-10-30 11:09:21
 */
@Component
@Slf4j
public class SecurityFilter implements CustomGlobalFilter{

    @Autowired
    private MetaDataSource metaDataSource;
    @Autowired
	private AccessDecisionManager accessDecisionManager;
    @Autowired
    private AccessDeniedHandler accessDeniedHandler;

	@SuppressWarnings("unchecked")
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		if (shouldFilter(exchange))
		{
		 	ServerHttpRequest request = exchange.getRequest();
		 	ServerHttpRequest build = request.mutate().build();
		 	HttpHeaders headers = new HttpHeaders();
		 	headers.putAll(exchange.getRequest().getHeaders());
		    AuthenticationEntity authResult = (AuthenticationEntity)exchange.getAttributes().get(Constant.gateway.AUTH_RESULT);
		    Map<String, String> map = (Map<String, String>)authResult.getPrincipal();
			String userId = map.get(Constant.authority.USERID);
			 //1.获取链接需要的权限
		    List<String> attributes =  metaDataSource.getAttributes(request,userId);
		    try
			{
		    	//权限鉴定
		    	accessDecisionManager.decide(headers, authResult, request, attributes, exchange);
			}
			catch(AccessDeniedException accessDeniedException)
			{
				DataBuffer buffer = null;
				try
				{
					//鉴权失败
					exchange.getAttributes().put(Constant.gateway.ACCESS_PERMITED, "false");
					// 构造请求头
					headers.set(Constant.gateway.ACCESS_PERMITED, "false");
					build = new ServerHttpRequestDecorator(build) {
						@Override
						public HttpHeaders getHeaders() {
							return headers;
						}
					};
					exchange = exchange.mutate().request(build).build();
					request = exchange.getRequest();
					exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
					byte[] bytes = accessDeniedHandler.handle(request, accessDeniedException);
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
					if(buffer != null)
					{
						DataBufferUtils.release(buffer);
					}
				}
			}
		    exchange.getAttributes().put(Constant.gateway.ACCESS_PERMITED, "true");
		    headers.set(Constant.gateway.GATEWAY_FLAG, "true");
		    headers.set(Constant.gateway.ACCESS_PERMITED, "true");
		    build = new ServerHttpRequestDecorator(build) {
				@Override
				public HttpHeaders getHeaders() {
					return headers;
				}
			};
		    return chain.filter(exchange.mutate().request(build).build());
		}
		return chain.filter(exchange);
	}

	@Override
	public int getOrder() {
		return -498;
	}

	@Override
	public boolean shouldFilter(ServerWebExchange exchange) {
		boolean isAllowRequest = exchange.getAttributes().get(Constant.gateway.ALLOW_REQUEST).equals("true");
		if(isAllowRequest)
		{
			return false;
		}
		boolean isAuthenticated = exchange.getAttributes().get(Constant.gateway.AUTHENTICATED_FLAG).equals("true");;
		if(isAuthenticated)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

}
