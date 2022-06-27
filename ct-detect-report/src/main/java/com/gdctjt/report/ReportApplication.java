package com.gdctjt.report;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.metrics.MeterRegistryCustomizer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import com.raqsoft.input.view.InputServlet;

import io.micrometer.core.instrument.MeterRegistry;


@EnableFeignClients(basePackages = {"com.gdctjt.feign.backstage","com.gdctjt.feign.upload"})
@SpringBootApplication(scanBasePackages = {"com.gdctjt.report", "com.gdctjt.report.properties","com.gdctjt.feign.config", 
		"com.gdctjt.redis", "com.gdctjt.core","com.gdctjt.feign.backstage","com.gdctjt.feign.upload"})
public class ReportApplication
{

	public static void main(String[] args)
	{
		SpringApplication.run(ReportApplication.class, args);
	}
	
	@Bean
	MeterRegistryCustomizer<MeterRegistry> metricesCommonTags()
	{
		return registry -> registry.config().commonTags("application", "ct-measure-report");
	}
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	@Bean
	public ServletRegistrationBean getServletRegistrationBean()
	{  
		// 放入InputServlet对象实例
		ServletRegistrationBean bean = new ServletRegistrationBean(new InputServlet()); 
		// 访问路径值
		bean.addUrlMappings("/InputServlet"); 
		return bean;
	}

}
