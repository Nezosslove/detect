package com.gdctjt.gateway;

import javax.servlet.MultipartConfigElement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.metrics.MeterRegistryCustomizer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.util.unit.DataSize;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import org.springframework.web.util.pattern.PathPatternParser;

import io.micrometer.core.instrument.MeterRegistry;

@EnableAsync
@EnableFeignClients(basePackages = {"com.gdctjt.gateway.feign.authority"})
@SpringBootApplication(scanBasePackages = {"com.gdctjt.gateway", "com.gdctjt.redis", "com.gdctjt.gateway.feign.config"},exclude={DataSourceAutoConfiguration.class})
public class GatewayApplication
{

	public static void main(String[] args)
	{
		SpringApplication.run(GatewayApplication.class, args);
	}

	/**
	 * 文件上传配置
	 * @return
	 */
	@Bean
	public MultipartConfigElement multipartConfigElement()
	{
		MultipartConfigFactory factory = new MultipartConfigFactory();
		// 单个文件最大
		factory.setMaxFileSize(DataSize.ofMegabytes(1024)); // KB,MB
		/// 设置总上传数据总大小
		factory.setMaxFileSize(DataSize.ofMegabytes(1024));
		return factory.createMultipartConfig();
	}
	@Bean
	public CorsWebFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
		config.setAllowCredentials(true); // 允许cookies跨域
//		config.addAllowedOrigin("*");      // #允许向该服务器提交请求的URI，*表示全部允许，在SpringMVC中，如果设成*，会自动转成当前请求头中的Origin
		config.addAllowedOriginPattern("*");
		config.addAllowedHeader("*");      // #允许访问的头信息,*表示全部
		config.setMaxAge(18000L);          // 预检请求的缓存时间（秒），即在这个时间段里，对于相同的跨域请求不会再预检了
		config.addAllowedMethod("*");
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource(new PathPatternParser());
        source.registerCorsConfiguration("/**", config);

        return new CorsWebFilter(source);
    }

	@Bean
	MeterRegistryCustomizer<MeterRegistry> metricesCommonTags()
	{
		return registry -> registry.config().commonTags("application", "ct-detect-gateway");
	}

}
