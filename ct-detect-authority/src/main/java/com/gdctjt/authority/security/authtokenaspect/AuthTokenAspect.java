package com.gdctjt.authority.security.authtokenaspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.stereotype.Component;

import com.gdctjt.core.model.RestResult;

/**
 * 切面，用于重新封装token数据至前台
 * @author chenguang
 * @date 2021年6月29日下午3:11:07
 */
@Component
@Aspect
public class AuthTokenAspect {

	@SuppressWarnings("unchecked")
	@Around("execution(* org.springframework.security.oauth2.provider.endpoint.TokenEndpoint.postAccessToken(..))")
	public Object handle(ProceedingJoinPoint point) throws Throwable {
		Object proceed = point.proceed();
		if (proceed != null)
		{
			ResponseEntity<OAuth2AccessToken> responseEntity = (ResponseEntity<OAuth2AccessToken>) proceed;
			if (responseEntity.getStatusCode().is2xxSuccessful()) {
				return new ResponseEntity<>(RestResult.ok(responseEntity.getBody()), responseEntity.getHeaders(),
						responseEntity.getStatusCode());
			}
		}
		return null;
	}

}
