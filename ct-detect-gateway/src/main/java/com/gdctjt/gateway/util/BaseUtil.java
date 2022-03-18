package com.gdctjt.gateway.util;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;
/**
 * .
 * @author liyuci
 * @date 2018-04-18 08:54:34
 */
@Component
public class BaseUtil implements ApplicationContextAware
{

	private static ApplicationContext applicationContext = null;

	/**
	 * applicationContext工具类.
	 */
	public static AppContextUtil appContext = null;

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException
	{
		if(BaseUtil.applicationContext == null)
		{
			BaseUtil.applicationContext = applicationContext;
		}
		appContext = new AppContextUtil(BaseUtil.applicationContext);
	}
}
