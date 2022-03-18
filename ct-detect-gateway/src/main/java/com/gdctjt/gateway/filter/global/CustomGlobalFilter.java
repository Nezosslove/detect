package com.gdctjt.gateway.filter.global;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.web.server.ServerWebExchange;

/**
 * 自定义过滤器接口
 * @author durenniu
 * @date 2020年8月11日
 */
public interface CustomGlobalFilter extends GlobalFilter, Ordered
{
	/**
	 * 是否执行当前过滤器
	 * @author chenguang </p>
	 * @date 2019-09-05 10:26:56 </p>
	 * @param exchange
	 * @return </p>
	 */
	public boolean shouldFilter(ServerWebExchange exchange);

}
