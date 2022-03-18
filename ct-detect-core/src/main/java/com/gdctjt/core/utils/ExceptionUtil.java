package com.gdctjt.core.utils;

/**
 * 异常输出
 * 
 * @author durenniu
 * @date 2020年7月19日
 */
public class ExceptionUtil
{

	public String stackTraceToString(Exception e)
	{
		StringBuffer strbuff = new StringBuffer();
		for (StackTraceElement stet : e.getStackTrace())
		{
			strbuff.append(stet + "\n");
		}
		String message = e.getClass().getName() + ":" + e.getMessage() + "\n\t" + strbuff.toString();
		return message;
	}
}
