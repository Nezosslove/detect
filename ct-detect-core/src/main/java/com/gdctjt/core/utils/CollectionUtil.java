package com.gdctjt.core.utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * 集合工具类.
 * @author liyuci
 * Nov 13, 2013 8:47:04 PM
 */
public class CollectionUtil {

	/**
	 * 对比两个Set中是否有交集.
	 * @author liyuci
	 * Nov 13, 2013 8:50:15 PM
	 * @param moreSet
	 * @param lessSet
	 */
	
	public boolean hasIntersection(Set<String> moreSet, Set<String> lessSet)
	{
		boolean flag = false;
		if(Util.blank.isNotBlank(moreSet) && Util.blank.isNotBlank(lessSet))
		{
			Iterator<String> iterator = lessSet.iterator();
			while(iterator.hasNext())
			{
				String value = iterator.next();
				if(moreSet.contains(value))
				{
					flag = true;
					break;
				}
			}
		}
		return flag;
	}

	/**
	 * 取得交集数据.
	 * @author liyuci
	 * Nov 13, 2013 9:02:37 PM
	 * @param moreSet
	 * @param lessSet
	 */
	
	public Set<String> getIntersection(Set<String> moreSet, Set<String> lessSet)
	{
		Set<String> result = new HashSet<String>();
		if(Util.blank.isNotBlank(moreSet) && Util.blank.isNotBlank(lessSet))
		{
			Iterator<String> iterator = lessSet.iterator();
			while(iterator.hasNext())
			{
				String value = iterator.next();
				if(moreSet.contains(value))
				{
					result.add(value);
				}
			}
		}
		return result;
	}

	/**
	 * 对信息列表进行排序.
	 * @author wangniliu
	 * Dec 19, 2013 9:00:15 PM
	 * @param list			信息列表
	 * @param filedName		排序字段名称
	 * @param bool			是否升序，true：升序，false：降序
	 */
	@SuppressWarnings({"rawtypes", "unchecked" })
	public List sortByFiledName(List list, String filedName, boolean bool) throws Exception
	{
		if(Util.blank.isBlank(list) || Util.blank.isBlank(filedName)
				|| Util.blank.isBlank(filedName.trim()))
		{
			return list;
		}
		filedName = filedName.trim();
		Object obj = list.get(0);
		if(!Util.reflect.isExistField(obj.getClass(), filedName))
		{
			return list;
		}
		Object[] arrObj = new Object[list.size()];
		for(int i = 0; i < arrObj.length; i++)
		{
			arrObj[i] = list.get(i);
		}
		for (int i = 0; i < arrObj.length; i++)
		{
			for (int j = 0; j < arrObj.length; j++)
			{
				Object temp;
				if(compare(arrObj[i], arrObj[j], filedName) < 0)
				{
					temp = arrObj[j];
					arrObj[j] = arrObj[i];
					arrObj[i] = temp;
				}
			}
		}
		List resultList = new ArrayList();
		for(int m = 0; m < arrObj.length; m++)
		{
			if(bool)
			{
				resultList.add(arrObj[m]);
			}
			else
			{
				resultList.add(arrObj[arrObj.length - m - 1]);
			}
		}
		return resultList;
	}

	/**
	 * 对比两个对象的属性的大小，返回值，1：大于，0：等于，-1：小于.
	 * @author wangniliu
	 * Dec 19, 2013 9:09:15 PM
	 * @param obj
	 * @param objCompare
	 * @param filedName		属性名称
	 */
	private int compare(Object obj, Object objCompare, String filedName) throws Exception
	{
		int result = 1;
		String type = Util.reflect.getTypeOfField(obj, filedName);
		//字符串
		if(type.equals(String.class.getSimpleName()) || type.equals(Date.class.getSimpleName()))
		{
			String value = Util.reflect.getString(obj, filedName);
			String valueCompare =  Util.reflect.getString(objCompare, filedName);
			result = value.compareTo(valueCompare);
		}
		//Long
		else if(type.equals(Long.class.getSimpleName()))
		{
			long value = Util.reflect.getLong(obj, filedName);
			long valueCompare = Util.reflect.getLong(objCompare, filedName);
			if(value == valueCompare)
			{
				result = 0;
			}
			else if(value < valueCompare)
			{
				result = -1;
			}
		}
		//Integer
		else if(type.equals(Integer.class.getSimpleName()) || type.equals(int.class.getSimpleName()))
		{
			int value = Util.reflect.getInt(obj, filedName);
			int valueCompare = Util.reflect.getInt(objCompare, filedName);
			if(value == valueCompare)
			{
				result = 0;
			}
			else if(value < valueCompare)
			{
				result = -1;
			}
		}
		//Double
		else if(type.equals(Double.class.getSimpleName()))
		{
			double value = Util.reflect.getDouble(obj, filedName);
			double valueCompare = Util.reflect.getDouble(objCompare, filedName);
			if(value == valueCompare)
			{
				result = 0;
			}
			else if(value < valueCompare)
			{
				result = -1;
			}
		}
		return result;
	}

	/**
	 * 删除list中的元素.
	 * @author liyuci
	 * @date 2018-05-10 13:55:18
	 * @param list
	 * @param element
	 * @return
	 */
	
	public List<String> removeElement(List<String> list, String element)
	{
		List<String> listResult = new ArrayList<>();
		if(Util.blank.isNotBlank(element))
		{
			for(String data : list)
			{
				if(!element.equals(data))
				{
					listResult.add(data);
				}
			}
		}
		return listResult;
	}

}
