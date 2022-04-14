package com.gdctjt.core.resttemplate;

import cn.com.chengtech.core.constant.Constant;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;

/**
 * 自定义请求头
 * @author leiyunhong
 * @date 2021-09-03 08:40:57
 */
public class UserAgentInterceptor implements ClientHttpRequestInterceptor
{
    /**
     * 添加gateway请求头
     * @author leiyunhong
     * @date 2021-09-03 08:47:15
     * @param httpRequest
     * @param bytes
     * @param clientHttpRequestExecution
     */
    @Override
    public ClientHttpResponse intercept(HttpRequest httpRequest, byte[] bytes, ClientHttpRequestExecution clientHttpRequestExecution) throws IOException
    {
        HttpHeaders headers = httpRequest.getHeaders();
        headers.add(Constant.gateway.GATEWAY_FLAG, Constant.entity.YES);
        return clientHttpRequestExecution.execute(httpRequest, bytes);
    }
}
