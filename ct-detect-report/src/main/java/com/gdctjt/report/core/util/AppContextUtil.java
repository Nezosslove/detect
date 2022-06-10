package com.gdctjt.report.core.util;

import org.springframework.context.ApplicationContext;

/**
 * applicationContext工具类.
 * @author liyuci
 * @date 2018-04-18 09:32:39
 */
public class AppContextUtil
{
	private static ApplicationContext applicationContext = null;

	public AppContextUtil(ApplicationContext applicationContext)
	{
		if(AppContextUtil.applicationContext == null)
		{
			AppContextUtil.applicationContext = applicationContext;
		}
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
	 * 是否存在该Bean.
	 * @author liyuci
	 * @date 2019-08-28 15:54:15
	 * @param name
	 * @return
	 */
	public boolean isContainsBean(String name)
	{
		return getApplicationContext().containsBean(name);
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
