package com.gdctjt.gateway.filter;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.reactivestreams.Publisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
import com.gdctjt.core.model.MenuData;
import com.gdctjt.core.utils.Util;
import com.gdctjt.gateway.filter.global.CustomGlobalFilter;
import com.gdctjt.redis.util.RedisUtil;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;

import cn.hutool.core.util.ObjectUtil;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 权限数据封装过滤器(用来查询权限数据并对返回给前端的数据进行二次封装)
 * 
 * @author chenguang
 * @date 2020-06-14 13:27:10
 */
@Component
@Slf4j
public class PermissionFilter implements CustomGlobalFilter
{

	@Autowired
	private RedisUtil redisUtil;

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain)
	{
		if (shouldFilter(exchange))
		{
			ServerHttpResponse originalResponse = exchange.getResponse();
			DataBufferFactory bufferFactory = originalResponse.bufferFactory();
			ServerHttpResponseDecorator decoratedResponse = new ServerHttpResponseDecorator(originalResponse)
			{
				@SuppressWarnings({ "unchecked" })
				@Override
				public Mono<Void> writeWith(Publisher<? extends DataBuffer> body)
				{
					if (body instanceof Flux)
					{
						Flux<? extends DataBuffer> fluxBody = (Flux<? extends DataBuffer>) body;
						return super.writeWith(fluxBody.buffer().map(dataBuffers ->
						{
							Gson gson = new Gson();
							Map<String, Object> finalResult = new HashMap<String, Object>();
							StringBuffer stringBuffer = new StringBuffer();
							// 解决Flux数据分段问题
							dataBuffers.forEach(dataBuffer ->
							{
								byte[] content = new byte[dataBuffer.readableByteCount()];
								dataBuffer.read(content);
								DataBufferUtils.release(dataBuffer);
								String tempStr = new String(content, Charset.forName("ISO_8859_1"));
								stringBuffer.append(tempStr);
							});

							String str = new String(stringBuffer);
							byte[] content = str.getBytes(Charset.forName("ISO_8859_1"));
							String rs = "";
							try
							{
								rs = new String(content, "UTF-8");
							}
							catch (UnsupportedEncodingException e)
							{
								log.error(e.getLocalizedMessage());
							}
							Map<String, Object> result = gson.fromJson(rs, Map.class);
							if (ObjectUtil.isNotEmpty(result.get("data")))
							{
								Object data = result.get("data");
								if(data instanceof Map) 
								{
									LinkedTreeMap<String, Object> linkedTreeMap = (LinkedTreeMap<String, Object>) result.get("data"); // data数据
									if (linkedTreeMap != null)
									{
										linkedTreeMap.forEach((k, v) ->
										{
											finalResult.put(k, v);
										});
									}
								}
								else 
								{
									rs = JSON.toJSONString(result, SerializerFeature.WriteMapNullValue);
									byte[] newRs = rs.getBytes(Charset.forName("UTF-8"));
									originalResponse.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
									return bufferFactory.wrap(newRs);
								}
							}
							String originUrl = exchange.getRequest().getURI().getPath();
							String url = originUrl.substring(1);
							url = url.substring(url.indexOf("/")); // 获取原始url
							List<String> roleIds = (List<String>) exchange.getAttributes().get("userRole"); // 获取当前请求的用户拥有的角色
							if (Util.blank.isNotBlank(roleIds))
							{
								try
								{
									Object object = redisUtil.get(Constant.authority.REDIS_MENU + url);
									if (Util.blank.isNotBlank(object))
									{
										MenuData menuData = (MenuData) object;
										Set<String> listPermissionMenuId = new HashSet<String>();
										for (String roleId : roleIds)
										{
											listPermissionMenuId.addAll(
													redisUtil.lGet(Constant.authority.REDIS_ROLE_PERMIT + roleId, 0, -1)
															.stream().map(obj ->
															{
																return (String) obj;
															}).collect(Collectors.toList()));
										}
										List<Object> operateBtns = new ArrayList<Object>();
										String[] arrResources = menuData.getOperateBtns().split(",");
										List<Object> listOperateBtns = redisUtil
												.lGet(Constant.authority.TYPE_OPERATEBTN, 0, -1);
										for (String operateBtn : arrResources) // 功能按钮
										{
											for (Object object1 : listOperateBtns)
											{
												DictionaryData dictionary = (DictionaryData) object1;
												boolean flag = false;
												if (dictionary.getDisplayValue().equals(operateBtn)) // 权限资源中的功能按钮可能在数据字典中已经删除
												{ // 判断是否有该功能按钮的权限 O(∩_∩)O
													flag = listPermissionMenuId.contains(menuData.getId() + operateBtn);
													if (flag)
													{
														operateBtns.add(dictionary.getDisplayValue());
														break;
													}
												}
											}
										}
										finalResult.put(Constant.authority.TYPE_OPERATEBTN, operateBtns);
									}
								}
								catch (Exception e)
								{
									log.error(e.getLocalizedMessage());
								}
							}
							result.put("data", finalResult);
							rs = JSON.toJSONString(result, SerializerFeature.WriteMapNullValue);
							byte[] newRs = rs.getBytes(Charset.forName("UTF-8"));
							originalResponse.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
							return bufferFactory.wrap(newRs);
						}));
					}
					return super.writeWith(body);
				}
			};
			return chain.filter(exchange.mutate().response(decoratedResponse).build());
		}
		else
		{
			return chain.filter(exchange);
		}
	}

	@Override
	public int getOrder()
	{
		return -3;
	}

	@Override
	public boolean shouldFilter(ServerWebExchange exchange)
	{
		HttpHeaders headers = exchange.getRequest().getHeaders();
		List<String> list = headers.get("peda"); // 前台header有这个标记，说明需要查询权限按钮
		if (Util.blank.isNotBlank(list))
		{
			return true;
		}
		else
		{
			return false;
		}
	}

}
