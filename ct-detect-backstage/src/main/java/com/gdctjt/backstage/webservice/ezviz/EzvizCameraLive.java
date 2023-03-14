package com.gdctjt.backstage.webservice.ezviz;

import lombok.Data;

import java.io.Serializable;

/**
 * 摄像头直播信息.
 * @author liyuci
 * @date 2022-04-27 15:41:05
 */
@Data
@SuppressWarnings("serial")
public class EzvizCameraLive implements Serializable
{
	// 状态描述
	private String id;
	// 直播地址
	private String url;
	// 直播地址有效期（截止时间），单位：毫秒
	private Long expireTime;
}
