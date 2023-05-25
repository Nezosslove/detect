package com.gdctjt.backstage.core.util;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;

/**
 * 工具类集合.
 * @author liyuci
 * @date 2021-01-16 14:33:24
 */
@Component
public class BaseUtils extends Util implements ApplicationContextAware
{
	private static ApplicationContext applicationContext = null;
	
	@Value("${spring.application.name}")
	private String appName;
	
	@Override
	public void setApplicationContext(ApplicationContext applicationContextArg) throws BeansException
	{
		if(BaseUtils.applicationContext == null){
			BaseUtils.applicationContext  = applicationContextArg;
        }
		appContext = new AppContextUtil(BaseUtils.applicationContext, appName);
		redis = appContext.getBean(RedisUtil.class);
	}
	
	/**
	 * applicationContext工具类.
	 */
	public static AppContextUtil appContext = null;
	
	/**
	 * 缓存工具类.
	 */
	public static RedisUtil redis = null;
	
	/**
	 * 痕迹数据缓存工具类.
	 */
	public static ReviseCacheUtil reviseCache = new ReviseCacheUtil();
	
	/**
	 * 操作系统工具类.
	 */
	public static SystemUtil system = new SystemUtil();
	
	/**
	 * Json工具类.
	 */
	public static JsonUtil json = new JsonUtil();
	
	/**
	 * GPS工具类.
	 */
	public static GpsUtil gps = new GpsUtil();
	/**
	 * 字符串工具类.
	 */
	public static StringUtil string = new StringUtil();
	
}
