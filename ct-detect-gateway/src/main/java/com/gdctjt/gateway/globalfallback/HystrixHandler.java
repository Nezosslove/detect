package com.gdctjt.gateway.globalfallback;

import java.util.Map;
import java.util.Optional;

import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.HandlerFunction;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@AllArgsConstructor
public class HystrixHandler implements HandlerFunction<ServerResponse>
{

	private final ObjectMapper objectMapper;

	@SuppressWarnings("deprecation")
	@Override
	public Mono<ServerResponse> handle(ServerRequest serverRequest)
	{
		try
		{
			Optional<Object> originalUrls = serverRequest
					.attribute(ServerWebExchangeUtils.GATEWAY_ORIGINAL_REQUEST_URL_ATTR);
			Optional<Object> HYSTRIXAttribute = serverRequest
					.attribute(ServerWebExchangeUtils.CIRCUITBREAKER_EXECUTION_EXCEPTION_ATTR);
			Optional<Object> GATEWAY_ROUTE_ATTR = serverRequest.attribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
			Map<String, Object> attributes = serverRequest.attributes();
			log.error("***************************开始*************************");
			Route route = (Route) GATEWAY_ROUTE_ATTR.get();
			log.error("网关请求失败，服务降级处理GATEWAY_ROUTE_ATTR:{}", route.getId());
			log.error("网关请求失败，服务降级处理URL:{}", originalUrls);
			log.error("网关请求失败，服务降级处理HystrixHandlerException：{}", HYSTRIXAttribute);
			attributes.forEach((key, value) ->
			{
				log.error("网关请求失败，状态码：{}，原因：{}", key, value);
			});
			log.error("****************************结束************************");
			return ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE).contentType(MediaType.APPLICATION_JSON_UTF8)
					.body(BodyInserters
							.fromObject(objectMapper.writeValueAsString(new RestResult<String>(500, route.getId() + "服务异常"))));
		}
		catch (JsonProcessingException e)
		{
			log.error(Util.exceptionUtil.stackTraceToString(e));
		}
		return null;
	}

	@Data
	@JsonInclude(value = JsonInclude.Include.NON_NULL)
	@AllArgsConstructor
	static class Result
	{
		private int code;
		private String msg;
	}
}
