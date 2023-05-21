package com.gdctjt.backstage.core.hikvision.configs;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * .
 * @author liyuci
 * @date 2022-11-10 10:25:53
 */
@Configuration
public class BaseConfig
{
	/**
	 * ISUP协议配置.
	 * @author liyuci
	 * @date 2023-04-01 16:00:29
	 * @return
	 */
	@ConfigurationProperties(prefix = "hikvision.isup")
    @Bean(name = "hikvisionISUPConfig")
	public HikvisionISUPConfig hikvisionISUPConfig()
	{
		return new HikvisionISUPConfig();
	}
	
}
