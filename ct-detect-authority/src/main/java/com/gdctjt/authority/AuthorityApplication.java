package com.gdctjt.authority;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import org.apache.catalina.Context;
import org.apache.tomcat.util.scan.StandardJarScanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.metrics.MeterRegistryCustomizer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import io.micrometer.core.instrument.MeterRegistry;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * 认证微服务(用于前台请求认证)
 * 
 * @author chenguang
 * @date 2018-07-09 08:52:22
 */
@EnableSwagger2
@EnableDiscoveryClient
@EnableScheduling
@EnableFeignClients(basePackages = { "com.gdctjt.feign.backstage" })
@SpringBootApplication(scanBasePackages = { "com.gdctjt.authority", "com.gdctjt.core", "com.gdctjt.redis",
		"com.gdctjt.feign.backstage" })
public class AuthorityApplication
{
	public static void main(String[] args)
	{
		SpringApplication.run(AuthorityApplication.class, args);
	}

	@Bean("taskExecutor")
	public Executor taskExecutor()
	{
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		executor.setCorePoolSize(20); // 线程池创建时候初始化的线程数
		executor.setMaxPoolSize(30); // 线程池最大的线程数，只有在缓冲队列满了之后才会申请超过核心线程数的线程
		executor.setQueueCapacity(200); // 用来缓冲执行任务的队列
		executor.setKeepAliveSeconds(60); // 当超过了核心线程出之外的线程在空闲时间到达之后会被销毁
		executor.setThreadNamePrefix("taskExecutor-"); // 线程池前缀名
		executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy()); // 采用CallerRunsPolicy策略,当线程池没有处理能力的时候,该策略会直接在execute方法的调用线程中运行被拒绝的任务;如果执行程序已关闭,则会丢弃该任务
		executor.initialize();
		return executor;
	}

	@Bean
	MeterRegistryCustomizer<MeterRegistry> metricesCommonTags()
	{
		return registry -> registry.config().commonTags("application", "supervision-authority");
	}

	/**
	 * https://blog.csdn.net/Jungle_Rao/article/details/100154198 解决启动服务时报缺少Jar包问题
	 * 
	 * @return
	 */
	@Bean
	public TomcatServletWebServerFactory tomcatFactory()
	{
		return new TomcatServletWebServerFactory()
		{

			@Override
			protected void postProcessContext(Context context)
			{
				((StandardJarScanner) context.getJarScanner()).setScanManifest(false);
			}
		};
	}
}
