package com.gdctjt.core.model;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * http访问日志信息.
 * @author liyuci
 * @date 2019-10-27 17:07:59
 */
@Data
@EqualsAndHashCode(callSuper = false)
@SuppressWarnings("serial")
public class AccessLog implements Serializable
{
	//系统id
	private String subSystemId;
	//请求属于哪个Controller
	private String className;
	//请求的Controller方法
	private String methodName;
	//请求的方法描述信息
	private String methodDesc;
	//请求参数信息
	private String params;
	//请求地址
	private String requestUrl;
	//请求的方式，如GET、POST、PUT、DELETE等
	private String requestMethod;
	//Ip地址
	private String ipAddress;
	//耗时多少毫秒
	private Long takeTime;
	//请求日期
	private String createDate;
	//请求的报错信息，报错时才会存在值
	private String exceptionName;
	//请求的报错信息，报错时才会存在值
	private String exceptionMsg;
	//用户登录账号
	private String userAccount;
	//用户登录账号
	private String result;
	
	public static void main(String[] args)
	{
		String requestUrl = "/sys/bs/bulletin/saveToMessage";
		if(requestUrl.startsWith("/"))
		{
			requestUrl = requestUrl.substring(1);
		}
		System.out.println(requestUrl.substring(0, requestUrl.indexOf("/")));
	}
}
