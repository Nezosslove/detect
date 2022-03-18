package com.gdctjt.authority.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.gdctjt.authority.security.datasource.CustomMetadataSource;
import com.gdctjt.authority.security.provider.MobileAuthenticationProvider;
import com.gdctjt.authority.security.provider.UsernameAuthenticationProvider;
import com.gdctjt.authority.security.userDetailService.MobileUserDetailService;
import com.gdctjt.authority.security.userDetailService.UsernameUserDetailService;

/**
 * security权限模块适配器
 * @author chenguang
 * @date 2019-07-08 09:44:33
 */
@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {


	@SuppressWarnings("unused")
	@Autowired
	private CustomMetadataSource customMetadataSource;

	@Autowired
	private UsernameUserDetailService usernameUserDetailService;

	@Autowired
	private MobileUserDetailService mobileUserDetailService;

	/**
	 * 密码解码器
	 * @author chenguang </p>
	 * @date 2019-07-09 09:18:46 </p>
	 * @return </p>
	 */
	@Bean
	public PasswordEncoder passwordEncoder(){
		return new BCryptPasswordEncoder();
	}

//	@Bean
//	public CorsConfigurationSource corsConfigurationSource()
//	{
//		final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//		final CorsConfiguration config = new CorsConfiguration();
//		config.setAllowCredentials(true); // 允许cookies跨域
//		config.addAllowedOrigin("*");// #允许向该服务器提交请求的URI，*表示全部允许，在SpringMVC中，如果设成*，会自动转成当前请求头中的Origin
//		config.addAllowedHeader("*");// #允许访问的头信息,*表示全部
//		config.setMaxAge(18000L);// 预检请求的缓存时间（秒），即在这个时间段里，对于相同的跨域请求不会再预检了
//		config.addAllowedMethod("*");// 允许提交请求的方法，*表示全部允许
//		source.registerCorsConfiguration("/**", config);
//		return source;
//	}

	/**
	 * 用户名密码登录provider
	 * @author chenguang </p>
	 * @date 2019-07-09 09:18:59 </p>
	 * @return </p>
	 */
	@Bean
    public UsernameAuthenticationProvider usernameAuthenticationProvider(){
		UsernameAuthenticationProvider provider = new UsernameAuthenticationProvider();
        provider.setUserDetailsService(usernameUserDetailService);
        provider.setHideUserNotFoundExceptions(false);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
	/**
	 * 手机短信验证码登录provider
	 * @author chenguang </p>
	 * @date 2019-07-09 09:19:58 </p>
	 * @return </p>
	 */
	@Bean
    public MobileAuthenticationProvider mobileAuthenticationProvider(){
		MobileAuthenticationProvider provider = new MobileAuthenticationProvider();
        provider.setUserDetailsService(mobileUserDetailService);
        provider.setHideUserNotFoundExceptions(false);
        return provider;
    }

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception
	{
       auth.userDetailsService(usernameUserDetailService).passwordEncoder(PasswordEncoderFactories.createDelegatingPasswordEncoder());
       auth.authenticationProvider(usernameAuthenticationProvider());
       auth.authenticationProvider(mobileAuthenticationProvider());
	}

	@Override
    @Bean
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

//	protected void configure(HttpSecurity http) throws Exception {
//		http.csrf().disable();//关闭csrf
//		http.authorizeRequests().anyRequest().authenticated().withObjectPostProcessor(new ObjectPostProcessor<FilterSecurityInterceptor>() {
//			@Override
//			public <O extends FilterSecurityInterceptor> O postProcess(O fsi) {
//				fsi.setSecurityMetadataSource(customMetadataSource);
//				return fsi;
//			}
//		});
//		http.cors().configurationSource(corsConfigurationSource());
//		http.exceptionHandling().accessDeniedHandler(new AccessDeniedHandler());//配置已认证用户请求无权限资源的操作
//		http.exceptionHandling().authenticationEntryPoint(new CustomAuthenticationEntryPoint("/system"));//配置未认证用户请求资源的操作
//	}

	@Override
	public void init(WebSecurity web) throws Exception {
		web.debug(false);
		super.init(web);
	}


}

