package com.gdctjt.report.core.config;

import com.raqsoft.report.view.ReportServlet;
import com.raqsoft.report.view.ServletMappings;

import lombok.AllArgsConstructor;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@AllArgsConstructor
@Configuration
public class WebConfig
{
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	@Bean
	public ServletRegistrationBean servletRegistrationBean()
	{
		ServletRegistrationBean registration = new ServletRegistrationBean(new ReportServlet());
		registration.setLoadOnStartup(1);
		registration.addInitParameter("configFile", "/WEB-INF/raqsoftConfig.xml");
		registration.addInitParameter("headless", "none");
		registration.setName("reportServlet");
		registration.addUrlMappings("/reportServlet");
		ServletMappings.mappings.put("com.raqsoft.report.view.ReportServlet", "/reportServlet");
		System.out.println("润乾servlet注册完成");
		return registration;
	}
	
}
