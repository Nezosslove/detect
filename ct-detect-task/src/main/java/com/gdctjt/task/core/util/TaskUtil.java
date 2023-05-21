package com.gdctjt.task.core.util;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import com.gdctjt.core.utils.Util;

/**
 * 定时系统Util.
 * @author yekuncai
 * @date 2019-08-28 14:31:51
 */
@Component
public class TaskUtil extends Util implements ApplicationContextAware
{

	private static ApplicationContext applicationContext = null;

	/**
	 * applicationContext工具类.
	 */
	public static AppContextUtil appContext = null;

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException
	{
		if(TaskUtil.applicationContext == null)
		{
			TaskUtil.applicationContext = applicationContext;
		}
		appContext = new AppContextUtil(TaskUtil.applicationContext);
	}

}
