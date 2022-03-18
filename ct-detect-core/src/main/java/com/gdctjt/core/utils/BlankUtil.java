package com.gdctjt.core.utils;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/**
 * 判断对象是否为空
 * 
 * @author 李主任 Mar 24, 2013 3:13:33 PM
 */
public class BlankUtil
{

	/**
	 * 判断字符串是否为�?
	 */
	public boolean isBlank(final String str)
	{
		return (str == null) || (str.trim().length() <= 0);
	}

	public boolean isNotBlank(final String str)
	{
		return !isBlank(str);
	}

	/**
	 * 判断字符是否为空
	 * 
	 * @param cha
	 * @return
	 */
	public boolean isBlank(final Character cha)
	{
		return (cha == null);
	}

	public boolean isNotBlank(final Character cha)
	{
		return !isBlank(cha);
	}

	/**
	 * 判断对象是否为空
	 */
	public boolean isBlank(final Object obj)
	{
		return (obj == null);
	}

	public boolean isNotBlank(final Object obj)
	{
		return !isBlank(obj);
	}

	/**
	 * 判断数组是否为空
	 * 
	 * @param objs
	 * @return
	 */
	public boolean isBlank(final Object[] objs)
	{
		return (objs == null) || (objs.length <= 0) || isBlank(objs[0].toString());
	}

	public boolean isNotBlank(final Object[] objs)
	{
		return !isBlank(objs);
	}

	/**
	 * 判断Collectionj是否为空
	 * 
	 * @param obj
	 * @return
	 */
	public boolean isBlank(final Collection<?> obj)
	{
		return (obj == null) || obj.isEmpty();
	}

	public boolean isNotBlank(final Collection<?> obj)
	{
		return !isBlank(obj);
	}

	/**
	 *
	 * @param obj
	 * @return
	 * @description�? 判断对象是否为空
	 * @return: boolean
	 * @method: isBlank
	 */
	public boolean isBlank(final Properties properties)
	{
		return (properties == null || (properties != null && properties.isEmpty()));
	}

	public boolean isNotBlank(final Properties properties)
	{
		return !isBlank(properties);
	}

	/**
	 * 判断Set是否为空
	 * 
	 * @param set
	 * @return
	 */
	public boolean isBlank(final Set<?> set)
	{
		return (set == null) || set.isEmpty();
	}

	public boolean isNotBlank(final Set<?> set)
	{
		return !isBlank(set);
	}

	/**
	 * 判断Serializable是否为空
	 * 
	 * @param obj
	 * @return
	 */
	public boolean isBlank(final Serializable obj)
	{
		return obj == null;
	}

	public boolean isNotBlank(final Serializable obj)
	{
		return !isBlank(obj);
	}

	/**
	 * 判断Map是否为空
	 * 
	 * @param map
	 * @return
	 */
	public boolean isBlank(final Map<?, ?> map)
	{
		return (map == null) || map.isEmpty();
	}

	public boolean isNotBlank(final Map<?, ?> map)
	{
		return !isBlank(map);
	}
}
