package com.gdctjt.backstage.core.util;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import cn.hutool.core.util.StrUtil;

/**
 * Socket工具类.
 * @author liyuci
 * @date 2023-04-07 18:12:55
 */
public class SocketUtil
{
	/**
	 * 是否在线.
	 * @author liyuci
	 * @date 2023-04-07 18:13:36
	 * @param ip
	 * @param port
	 * @return
	 */
	public static boolean online(String ip, String port)
	{
		boolean connectFlag = false;
		if(BaseUtils.blank.isNotBlank(ip) && BaseUtils.blank.isNotBlank(port)
				&& StrUtil.isNumeric(port))
		{
			Socket socket = null;
			try
			{
				socket = new Socket();
				socket.connect(new InetSocketAddress(ip, new Integer(port)), 1000);
				connectFlag = true;
			}
			catch(Exception e)
			{
				connectFlag = false;
			}
			
			if(socket != null)
			{
				try
				{
					socket.close();
				}
				catch(IOException e)
				{
					e.printStackTrace();
				}
			}
		}
		return connectFlag;
	}
	
	/**
	 * 是否离线.
	 * @author liyuci
	 * @date 2023-04-07 18:14:06
	 * @param ip
	 * @param port
	 * @return
	 */
	public static boolean offline(String ip, String port)
	{
		return !online(ip, port);
	}
	
	public static void main(String[] args)
	{
//		System.err.println(online("192.1.40.221", "8000"));
		System.err.println(online("36.141.34.198", "28011"));
	}
}
