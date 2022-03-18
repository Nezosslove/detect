package com.gdctjt.authority.security;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.core.userdetails.UserDetailsByNameServiceWrapper;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.OAuth2RequestFactory;
import org.springframework.security.oauth2.provider.TokenGranter;
import org.springframework.security.oauth2.provider.client.BaseClientDetails;
import org.springframework.security.oauth2.provider.client.InMemoryClientDetailsService;
import org.springframework.security.oauth2.provider.refresh.RefreshTokenGranter;
import org.springframework.security.oauth2.provider.request.DefaultOAuth2RequestFactory;
import org.springframework.security.oauth2.provider.token.AuthorizationServerTokenServices;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationProvider;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;

import com.gdctjt.authority.security.exceptiontranslator.CustomExceptionTranslator;
import com.gdctjt.authority.security.granter.IntegratetionTokenGranter;
import com.gdctjt.authority.security.granter.MobileTokenGranter;
import com.gdctjt.authority.security.granter.PasswordTokenGranter;
import com.gdctjt.authority.security.tokenenhancer.CustomTokenEnhancer;
import com.gdctjt.authority.security.tokenservice.CustomTokenServices;
import com.gdctjt.authority.security.tokenstore.CustomTokenStore;
import com.gdctjt.authority.security.userDetailService.UsernameUserDetailService;

/**
 * 认证服务器配置
 * @author chenguang
 * @date 2018-06-27 10:12:40
 */
@Configuration
@EnableAuthorizationServer
public class AuthorizationServerConfig extends AuthorizationServerConfigurerAdapter
{

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private UsernameUserDetailService usernameUserDetailService;

	@Autowired
    private RedisConnectionFactory connectionFactory;

	@Autowired
	private CustomExceptionTranslator customExceptionTranslator;

	@Bean
    public TokenStore tokenStore() {
		CustomTokenStore tokenStore = new CustomTokenStore(connectionFactory);
        return tokenStore;
    }

	@Bean
	public TokenGranter tokenGranter() {
		OAuth2RequestFactory requestFactory = new DefaultOAuth2RequestFactory(clientDetailsService());
		PasswordTokenGranter passwordTokenGranter = new PasswordTokenGranter(authenticationManager, tokenService(), clientDetailsService(), requestFactory);
		MobileTokenGranter mobileTokenGranter = new MobileTokenGranter(authenticationManager, tokenService(), clientDetailsService(), requestFactory);
		RefreshTokenGranter refreshTokenGranter = new RefreshTokenGranter(tokenService(), clientDetailsService(), requestFactory);
		IntegratetionTokenGranter integratetionTokenGranter = new IntegratetionTokenGranter(Arrays.asList(passwordTokenGranter,mobileTokenGranter,refreshTokenGranter));
	    return integratetionTokenGranter;
	}

	@Bean
	public AuthorizationServerTokenServices tokenService() {
		CustomTokenServices tokenServices = new CustomTokenServices();
		tokenServices.setTokenStore(tokenStore());
		tokenServices.setClientDetailsService(clientDetailsService());
		tokenServices.setReuseRefreshToken(false);
		tokenServices.setSupportRefreshToken(true);
		tokenServices.setTokenEnhancer(new CustomTokenEnhancer());
		PreAuthenticatedAuthenticationProvider provider = new PreAuthenticatedAuthenticationProvider();
		provider.setPreAuthenticatedUserDetailsService(new UserDetailsByNameServiceWrapper<PreAuthenticatedAuthenticationToken>(
				usernameUserDetailService));
		tokenServices
				.setAuthenticationManager(new ProviderManager(Arrays.<AuthenticationProvider> asList(provider)));
		return tokenServices;
	}

	/**
	 * 配置用户端以及用户端的属性
	 * @author chenguang </p>
	 * @date 2019-03-18 13:56:46 </p>
	 * @return </p>
	 */
	@Bean
	public ClientDetailsService clientDetailsService() {
		InMemoryClientDetailsService clientDetailsService = new InMemoryClientDetailsService();
		Map<String , ClientDetails> map = new HashMap<String, ClientDetails>();

		BaseClientDetails browser = new BaseClientDetails();
		browser.setClientId("browser");//浏览器端
		browser.setAuthorizedGrantTypes(Arrays.asList("password","refresh_token","mobile"));//支持认证方式1、密码;2、刷新令牌;3、手机验证码
		browser.setAccessTokenValiditySeconds(1800); // 30分钟 1800
		browser.setRefreshTokenValiditySeconds(7200); // 二小时
		browser.setClientSecret(PasswordEncoderFactories.createDelegatingPasswordEncoder().encode("browser"));
		browser.setScope(Arrays.asList("browser"));
		BaseClientDetails pcDestop = new BaseClientDetails();
		pcDestop.setClientId("pc");//桌面端
		pcDestop.setAuthorizedGrantTypes(Arrays.asList("password","refresh_token","mobile"));//支持认证方式1、密码;2、刷新令牌;3、手机验证码
		pcDestop.setAccessTokenValiditySeconds(43200); // 12小时
		pcDestop.setRefreshTokenValiditySeconds(86400); // 一天
		pcDestop.setClientSecret(PasswordEncoderFactories.createDelegatingPasswordEncoder().encode("pc"));
		pcDestop.setScope(Arrays.asList("pc"));
		BaseClientDetails tokenBrowser = new BaseClientDetails();
		tokenBrowser.setClientId("tb");//桌面端
		tokenBrowser.setAuthorizedGrantTypes(Arrays.asList("token","refresh_token"));//支持认证方式1、验证码;2、刷新令牌
		tokenBrowser.setAccessTokenValiditySeconds(43200); // 12小时
		tokenBrowser.setRefreshTokenValiditySeconds(604800); // 7天
		tokenBrowser.setClientSecret(PasswordEncoderFactories.createDelegatingPasswordEncoder().encode("tb"));
		tokenBrowser.setScope(Arrays.asList("tokenBrowser"));
		map.put("browser", browser);
		map.put("pc", pcDestop);
		map.put("tokenBrowser", pcDestop);
		clientDetailsService.setClientDetailsStore(map);
		return clientDetailsService;
	}

	@Override
	public void configure(ClientDetailsServiceConfigurer clients) throws Exception {
		super.configure(clients);
	}

	public void configure(AuthorizationServerSecurityConfigurer security) throws Exception
	{
		security
		     .allowFormAuthenticationForClients().passwordEncoder(PasswordEncoderFactories.createDelegatingPasswordEncoder())
		     .tokenKeyAccess("permitAll()")
		     .checkTokenAccess("isAuthenticated()");
	}


	@Override
	public void configure(AuthorizationServerEndpointsConfigurer endpoints) throws Exception
	{
		endpoints
		         .authenticationManager(authenticationManager)
		         .userDetailsService(usernameUserDetailService)
		         .tokenStore(tokenStore())
		         .tokenGranter(tokenGranter())
		         .tokenServices(tokenService())
		         .setClientDetailsService(clientDetailsService());
		endpoints.exceptionTranslator(customExceptionTranslator);

	}

}
