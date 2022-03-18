package com.gdctjt.gateway.filter;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.gateway.filter.global.CustomGlobalFilter;
import com.gdctjt.redis.util.RedisUtil;

import reactor.core.publisher.Mono;

/**
 * 前置过滤器(判断是否为无需认证的请求,对请求进行一些预处理)
 * @author chenguang
 * @date 2018-10-30 08:48:03
 */
@Component
public class AllowFilter implements CustomGlobalFilter
{
	@Autowired
	private RedisUtil redisUtil;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		if (shouldFilter(exchange))
		{
			ServerHttpRequest oldRequest =  exchange.getRequest();
			String uri = oldRequest.getURI().getPath();
			ServerHttpRequest build = oldRequest.mutate().build();
			// 构造请求头
			HttpHeaders headers = new HttpHeaders();
			headers.putAll(exchange.getRequest().getHeaders());
			//使用ant进行路径匹配
			AntPathMatcher matcher = new AntPathMatcher();
	        exchange.getAttributes().put(Constant.gateway.ALLOW_REQUEST, "false");
	        exchange.getAttributes().put(Constant.gateway.ALLOW_URI, "false");
	        List<Object> allowUrl = redisUtil.lGet(Constant.authority.PERMIT_ALL_URL,0,-1);
			for(Object objStr : allowUrl)
			{
				String allowUri = (String) objStr;
				if(matcher.match(allowUri, uri))
				{
					exchange.getAttributes().put(Constant.gateway.ALLOW_REQUEST, "true");
					exchange.getAttributes().put(Constant.gateway.ALLOW_URI, "true");
					headers.set(Constant.gateway.GATEWAY_FLAG, "true");
					headers.set(Constant.gateway.ALLOW_URI, "true");
				}
			}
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
		return -500;
	}

	@Override
	public boolean shouldFilter(ServerWebExchange exchange) {
		return true;
	}

}

