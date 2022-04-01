package com.gdctjt.backstage.core.util;

import org.springframework.context.ApplicationContext;

/**
 * applicationContext工具类.
 * @author liyuci
 * @date 2018-04-18 09:32:39
 */
public class AppContextUtil
{
	private static ApplicationContext applicationContext = null;
	// 系统标识
	private String appName;

	public AppContextUtil(ApplicationContext applicationContext, String appName)
	{
		if(AppContextUtil.applicationContext == null)
		{
			AppContextUtil.applicationContext = applicationContext;
		}
		this.appName = appName;
	}

	/**
	 * 获取系统标识.
	 * @author liyuci
	 * @date 2022-03-24 11:52:22
	 * @return
	 */
	public String getAppName()
	{
		return appName;
	}

	/**
	 * 获取applicationContext.
	 * @author liyuci
	 * @date 2018-04-18 08:57:55
	 * @return
	 */
	public ApplicationContext getApplicationContext()
	{
		return applicationContext;
	}

	/**
	 * 通过name获取 Bean.
	 * @author liyuci
	 * @date 2018-04-18 08:58:00
	 * @param name
	 * @return
	 */
	public Object getBean(String name)
	{
		return getApplicationContext().getBean(name);
	}

	/**
	 * 通过class获取Bean.
	 * @author liyuci
	 * @date 2018-04-18 08:58:15
	 * @param clazz
	 * @return
	 */
	public <T> T getBean(Class<T> clazz)
	{
		return getApplicationContext().getBean(clazz);
	}

	/**
	 * 通过name,以及Clazz返回指定的Bean.
	 * @author liyuci
	 * @date 2018-04-18 08:58:20
	 * @param name
	 * @param clazz
	 * @return
	 */
	public <T> T getBean(String name, Class<T> clazz)
	{
		return getApplicationContext().getBean(name, clazz);
	}
}
