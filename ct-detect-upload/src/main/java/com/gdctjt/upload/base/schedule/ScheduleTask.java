package com.gdctjt.upload.base.schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import com.gdctjt.upload.base.util.TokenUtil;

/**
 * 定时任务
 * 
 * @author chenguang
 * @date 2021年8月27日下午2:12:23
 */
@Configuration
@EnableScheduling
public class ScheduleTask
{

	@Autowired
	private TokenUtil tokenUtil;

	/**
	 * 定时更新令牌 (每天的1点和13点更新一次)
	 * 
	 * @author chenguang
	 * @date 2021年8月27日下午2:13:35
	 */
	@Scheduled(cron = "0 0 1/12 * * ?")
	private void updateToken()
	{
		tokenUtil.updateTokenPool();
	}
}
