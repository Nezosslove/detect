package com.gdctjt.authority.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.ObjectPostProcessor;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configurers.ResourceServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;

import com.gdctjt.authority.security.accessdecisionmanager.CustomAccessDecisionManager;
import com.gdctjt.authority.security.accessdeniedhandler.AccessDeniedHandler;
import com.gdctjt.authority.security.authenticationentrypoint.CustomAuthenticationEntryPoint;
import com.gdctjt.authority.security.authenticationmanager.AuthenticationManager;
import com.gdctjt.authority.security.datasource.CustomMetadataSource;
import com.gdctjt.authority.security.tokenextractor.SecurityTokenExtractor;
import com.gdctjt.redis.util.RedisUtil;

/**
 * 资源服务器配置
 * @author chenguang
 * @date 2018-06-27 10:01:32
 */
@Configuration
@EnableResourceServer
public class ResourceServerConfig extends ResourceServerConfigurerAdapter {

	@Autowired
	private TokenStore tokenStore;
	@Autowired
	private CustomMetadataSource customMetadataSource;
    @Autowired
	private RedisUtil redisUtil;

	@Override
	public void configure(ResourceServerSecurityConfigurer resources) throws Exception
	{
		resources.authenticationManager(new AuthenticationManager())
		         .tokenStore(tokenStore)//自定义令牌存储
		         .authenticationEntryPoint(new CustomAuthenticationEntryPoint("/sys")) // 注入至OAuth2AuthenticationProcessingFilter
		         .tokenExtractor(new SecurityTokenExtractor());  //自定义令牌提取方式(只从请求头中提取令牌)
	}

	@Override
	public void configure(HttpSecurity http) throws Exception {
		List<String> permitAll_URI = new ArrayList<String>();
		permitAll_URI.add("/user/user");
		permitAll_URI.add("/user/logout");
		http.authorizeRequests().anyRequest().authenticated().withObjectPostProcessor(new ObjectPostProcessor<FilterSecurityInterceptor>() {
			@Override
			public <O extends FilterSecurityInterceptor> O postProcess(O fsi) {
				customMetadataSource.setPermitAll_URI(permitAll_URI);
				fsi.setSecurityMetadataSource(customMetadataSource);
				return fsi;
			}
		});
		/*http.authorizeRequests().anyRequest().authenticated().withObjectPostProcessor(new ObjectPostProcessor<ExceptionTranslationFilter>() {
			@Override
			public <O extends ExceptionTranslationFilter> O postProcess(O fsi) {
				fsi.setAccessDeniedHandler(new AccessDeniedHandler());
				return fsi;
			}
		});*/
		http.authorizeRequests().accessDecisionManager(new CustomAccessDecisionManager(redisUtil));
		http.exceptionHandling().authenticationEntryPoint(new CustomAuthenticationEntryPoint("/sys"));
		http.exceptionHandling().accessDeniedHandler(new AccessDeniedHandler());
	}

}
