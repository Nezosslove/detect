package com.gdctjt.backstage.core.hikvision.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.gdctjt.backstage.core.hikvision.configs.HikvisionISUPConfig;
import com.gdctjt.backstage.core.hikvision.isup.cmds.AlarmCmd;
import com.gdctjt.backstage.core.hikvision.isup.cmds.CmsCmd;

import lombok.extern.slf4j.Slf4j;

/**
 * ISUP.
 * @author liyuci
 * @date 2023-04-01 16:30:55
 */
@Component
@Slf4j
public class ISUPRunner
{
	@Autowired
	private HikvisionISUPConfig hikvisionISUPConfig;
	@Autowired
	private AlarmCmd alarmCmd;
	@Autowired
	private CmsCmd cmsCmd;
	
	public void run() throws Exception
	{
		if(hikvisionISUPConfig.isEnableStart())
		{
			//初始化报警服务
			log.info("初始化报警服务");
			alarmCmd.eAlarm_Init();
			alarmCmd.startAlarmListen(hikvisionISUPConfig);
	        
			//初始化注册服务
			log.info("初始化注册服务");
			cmsCmd.cMS_Init();
			cmsCmd.startCmsListen(hikvisionISUPConfig);
		}
	}

}
