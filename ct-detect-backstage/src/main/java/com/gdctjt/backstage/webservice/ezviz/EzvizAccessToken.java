package com.gdctjt.backstage.webservice.ezviz;

import lombok.Data;

import java.io.Serializable;

/**
 * .
 * @author liyuci
 * @date 2022-04-27 11:45:50
 */
@Data
@SuppressWarnings("serial")
public class EzvizAccessToken implements Serializable
{
	// 获取的accessToken
	private String accessToken;
	// 具体过期时间，精确到毫秒
	private Long expireTime;
}
