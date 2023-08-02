package com.gdctjt.task;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.metrics.MeterRegistryCustomizer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.gdctjt.core.aspect.SystemResourceAccessLogConfig;

import io.micrometer.core.instrument.MeterRegistry;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * 定时任务系统启动类.
 * @author yekuncai
 * @date 2019-08-28 09:58:53
 */
@EnableSwagger2
@EnableDiscoveryClient
@EnableScheduling
@EnableFeignClients(basePackages = {"com.gdctjt.feign.backstage"})
@SpringBootApplication(scanBasePackages = {"com.gdctjt.task", "com.gdctjt.feign.config", "com.gdctjt.core", "com.gdctjt.redis", "com.gdctjt.feign.backstage"})
@ServletComponentScan(basePackages = {"com.gdctjt.core.filter"})
@Import({SystemResourceAccessLogConfig.class}) // 开启日志记录功能
@Configuration
public class TaskApplication
{
	public static void main(String[] args)
	{
		SpringApplication.run(TaskApplication.class, args);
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
		return registry -> registry.config().commonTags("application", "ct-detect-task");
	}
}
