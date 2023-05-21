package com.gdctjt.backstage.core.hikvision.configs;

import lombok.Data;

/**
 * ISUP协议配置.
 * @author liyuci
 * @date 2023-04-01 15:59:41
 */
@Data
public class HikvisionISUPConfig
{
	/**
	 * 是否启动.
	 */
	private boolean enableStart;
	/**
	 * 秘钥.
	 */
	private String secretKey;
	
	/**
	 * 注册服务内网ip.
	 */
	private String cmsInnerIp;
	/**
	 * 注册服务内网端口.
	 */
	private Integer cmsInnerPort;
	/**
	 * 注册服务外网IP.
	 */
	private String cmsOuterIp;
	/**
	 * 注册服务外网端口.
	 */
	private Integer cmsOuterPort;
    
	/**
	 * 报警服务类型：0- 只支持UDP协议上报，1- 支持UDP、TCP两种协议上报（ISUP4.0） 2-MQTT(ISUP5.0).
	 */
    private Integer alarmType;
    /**
	 * 报警服务内网ip.
	 */
    private String alarmInnerIp;
    /**
	 * 报警服务内部TCP端口.
	 */
    private Integer alarmInnerTcpPort;
    /**
	 * 报警服务内部UDP端口.
	 */
    private Integer alarmInnerUdpPort;
    /**
	 * 报警服务外部ip.
	 */
    private String alarmOuterIp;
    /**
	 * 报警服务外部TCP端口.
	 */
    private Integer alarmOuterTcpPort;
    /**
	 * 报警服务外部UDP端口.
	 */
    private Integer alarmOuterUdpPort;
}
