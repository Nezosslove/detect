package com.gdctjt.task.core.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

/**
 * 定时任务
 * @author yekuncai
 * @date 2020-09-16 19:03:23
 */
@Configuration
@ConfigurationProperties(prefix = "task")
@Data
public class TaskConfig
{

	private String outerIp;
}
