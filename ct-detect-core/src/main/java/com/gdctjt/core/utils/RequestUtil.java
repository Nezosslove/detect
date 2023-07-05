package com.gdctjt.core.utils;

import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * 获取request
 * @author chenguang
 * @date 2019-09-12 16:29:09
 */
public class RequestUtil {

	/**
	 * 获取Request.
	 * @author liyuci
	 * @date 2018-05-13 12:16:39
	 * @return
	 */
	public HttpServletRequest getRequest()
	{
		ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
		if(Util.blank.isBlank(servletRequestAttributes))
		{
			return null;
		}
		HttpServletRequest request = servletRequestAttributes.getRequest();
		return request;
	}
	
	/**
	 * 获取真实的ip地址信息.
	 * @author liyuci
	 * @date 2019-10-27 15:15:17
	 * @param request
	 * @return	请求的ip地址.
	 */
	public String getIpAddr(HttpServletRequest request)
	{
		String ipAddress = request.getHeader("x-forwarded-for");
		if(ipAddress == null || ipAddress.length() == 0 || "unknown".equalsIgnoreCase(ipAddress))
		{
			ipAddress = request.getHeader("Proxy-Client-IP");
		}
		if(ipAddress == null || ipAddress.length() == 0 || "unknown".equalsIgnoreCase(ipAddress))
		{
			ipAddress = request.getHeader("WL-Proxy-Client-IP");
		}
		if(ipAddress == null || ipAddress.length() == 0 || "unknown".equalsIgnoreCase(ipAddress))
		{
			ipAddress = request.getRemoteAddr();
			if(ipAddress.equals("127.0.0.1") || ipAddress.equals("0:0:0:0:0:0:0:1"))
			{
				// 根据网卡取本机配置的IP
				InetAddress inet = null;
				try
				{
					inet = InetAddress.getLocalHost();
				}
				catch(UnknownHostException e)
				{
					e.printStackTrace();
				}
				ipAddress = inet.getHostAddress();
			}
		}
		// 对于通过多个代理的情况，第一个IP为客户端真实IP,多个IP按照','分割
		if(ipAddress != null && ipAddress.length() > 15)
		{
			if(ipAddress.indexOf(",") > 0)
			{
				ipAddress = ipAddress.substring(0, ipAddress.indexOf(","));
			}
		}
		return ipAddress;
	}

	public Boolean streamCheck(String streamUrl)
	{
		HttpURLConnection connection = null;
		try
		{
			URL url = new URL(streamUrl);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setConnectTimeout(100);
			connection.setReadTimeout(100);
			int responseCode = connection.getResponseCode();
			if (responseCode == 200)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			return false;
		}
		finally
		{
			if (connection != null)
				connection.disconnect();
		}
	}
}
