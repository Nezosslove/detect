package com.gdctjt.core.utils;

import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

/**
 * 反射工具类
 * @author chenguang
 * @date 2019-06-23 11:42:53
 */
public class ReflectUtil {
	@SuppressWarnings("rawtypes")
	private Object getValue(Object obj, String fieldName) throws Exception
	{
		Class clazz = obj.getClass();
		Object value = null;
		if(isExistField(clazz, fieldName))
		{
			PropertyDescriptor pd = new PropertyDescriptor(fieldName, clazz);
			Method getMethod = pd.getReadMethod();
			value = getMethod.invoke(obj);
		}
		return value;
	}

	/**
	 * 取得字段的字符串值.
	 * - 如果是日期，默认返回格式为：yyyy-MM-dd.
	 * @author liyuci
	 * @date 2018-04-17 08:39:04
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	
	public String getString(Object obj, String fieldName)
	{
		String result = "";
		Object value = null;
		try{
			value = getValue(obj, fieldName);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		if(Util.blank.isNotBlank(value))
		{
			if(value.getClass().getSimpleName().equals("Date"))
			{
				Date date = (Date)value;
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				result = sdf.format(date);
			}
			else
			{
				result = value.toString();
			}
		}
		return result;
	}

	/**
	 * 获取日期值.
	 * @author liyuci
	 * @date 2018-04-17 08:40:13
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	
	public Date getDate(Object obj, String fieldName) throws Exception
	{
		Date result = null;
		Object value = getValue(obj, fieldName);
		if(Util.blank.isNotBlank(value))
		{
			result = (Date)value;
		}
		return result;
	}

	/**
	 * 获取Double值.
	 * @author liyuci
	 * @date 2018-04-17 08:49:30
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	
	public Double getDouble(Object obj, String fieldName) throws Exception
	{
		Double result = 0d;
		Object value = getValue(obj, fieldName);
		if(Util.blank.isNotBlank(value))
		{
			result = (Double)value;
		}
		return result;
	}

	/**
	 * 获取Long值.
	 * @author liyuci
	 * @date 2018-04-17 08:49:47
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	
	public Long getLong(Object obj, String fieldName) throws Exception
	{
		Long result = 0l;
		Object value = getValue(obj, fieldName);
		if(Util.blank.isNotBlank(value))
		{
			result = (Long)value;
		}
		return result;
	}

	/**
	 * 获取int值.
	 * @author liyuci
	 * @date 2018-04-17 08:50:00
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	
	public Integer getInt(Object obj, String fieldName) throws Exception
	{
		Integer result = 0;
		Object value = getValue(obj, fieldName);
		if(Util.blank.isNotBlank(value))
		{
			result = (Integer)value;
		}
		return result;
	}

	/**
	 * 获取对象值.
	 * @author liyuci
	 * @date 2018-04-17 08:50:19
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	public Object getObject(Object obj, String fieldName) throws Exception
	{
		Object value = getValue(obj, fieldName);
		return value;
	}

	/**
	 * 类是否存在某字段.
	 * @author liyuci
	 * @date 2018-04-17 08:50:30
	 * @param clazz			类
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("rawtypes")
	public boolean isExistField(Class clazz, String fieldName)
	{
		boolean flag = false;
		Method[] methods = clazz.getMethods();
		for(Method method : methods)
		{
			if(method.getName().toLowerCase().equals("get" + fieldName.toLowerCase()))
			{
				flag = true;
				break;
			}
		}
		return flag;
	}

	/**
	 * 获取对象的字段类型.
	 * @author liyuci
	 * @date 2018-04-17 08:50:49
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @return
	 * @throws Exception
	 */
	public String getTypeOfField(Object obj, String fieldName) throws Exception
	{
		String type = "String";
		type = getTypeOfField(obj, fieldName, type);
		return type;
	}

	/**
	 * 获取类的字段类型.
	 * @author liyuci
	 * @date 2018-04-17 08:51:05
	 * @param classFullName		类的全路径字符串
	 * @param fieldName			属性名称
	 * @return
	 * @throws Exception
	 */
	public String getTypeOfField(String classFullName, String fieldName) throws Exception
	{
		String type = "String";
		Object obj = Class.forName(classFullName).newInstance();
		type = getTypeOfField(obj, fieldName, type);
		return type;
	}

	/**
	 * 获取类的属性类型.
	 * @author liyuci
	 * @date 2018-04-17 08:52:10
	 * @param obj			对象
	 * @param fieldName		属性名称
	 * @param type			默认返回类型
	 * @return
	 * @throws Exception
	 */
	private String getTypeOfField(Object obj, String fieldName, String type) throws Exception
	{
		if(fieldName.indexOf(".") < 0)
		{
			Method[] methods = obj.getClass().getMethods();
			for(Method method : methods)
			{
				if(method.getName().toLowerCase().equals("get" + fieldName.toLowerCase()))
				{
					type = method.getReturnType().getSimpleName();
				}
			}
			return type;
		}
		else
		{
			String filedClassName = fieldName.substring(0, fieldName.indexOf("."));
			fieldName = fieldName.substring(fieldName.indexOf(".") + 1);
			PropertyDescriptor pd = new PropertyDescriptor(filedClassName, obj.getClass());
			Method getMethod = pd.getReadMethod();
			String className = getMethod.getReturnType().getName();
			obj = Class.forName(className).newInstance();
			return getTypeOfField(obj, fieldName, type);
		}
	}

	/**
	 * 为实例对象的属性设置值
	 * @author chenguang </p>
	 * @date 2018-11-21 14:24:06 </p>
	 * @param obj 实例对象
	 * @param PropertyName 属性名
	 * @param value 设置值
	 */
	public void setProperty(Object obj, String fieldName, Object value)throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException
	{
		// 获取该类的成员变量
		Field f = getDeclaredField(obj,fieldName);
		// 取消语言访问检查
		f.setAccessible(true);
		// 给变量赋值
		f.set(obj, value);
	}
	
	
	/**
	 * 将对象转化为Map.
	 * @author liyuci
	 * @date 2019-08-03 16:10:50
	 * @param object
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> objectToMap(Object object)
	{
		Map<String, Object> nameAndValueMap = new HashMap<>();
		if(object != null)
		{
			Class<?> clz = object.getClass();
			Field[] fields = clz.getDeclaredFields();
			for(Field field : fields)
			{
				try
				{
					Method m = (Method)object.getClass().getMethod("get" + getMethodName(field.getName()));
					Object val = m.invoke(object);
					nameAndValueMap.put(field.getName(), val);
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			}

		}
		return nameAndValueMap;
	}
	
	/**
	 * 把一个字符串的第一个字母大写
	 * @author liyuci
	 * @date 2019-08-03 16:06:05
	 * @param fildeName
	 * @return
	 * @throws Exception
	 */
	private static String getMethodName(String fildeName)
	{
		byte[] items = fildeName.getBytes();
		items[0] = (byte)((char)items[0] - 'a' + 'A');
		return new String(items);
	}

	public Field getDeclaredField(Object object, String fieldName)
	{
		Field field = null ;
        Class<?> clazz = object.getClass() ;
        for(; clazz != Object.class ; clazz = clazz.getSuperclass()) {
            try {
                field = clazz.getDeclaredField(fieldName) ;
                return field ;
            } catch (Exception e) {

            }
        }
        return null;
	}
	/**
	 * 获取需要忽略的属性（不忽略数值型字段信息）.
	 * @author liyuci
	 * @date 2022-03-20 14:45:57
	 * @param source
	 * @return
	 */
	public String[] getNullPropertyNamesWithoutNumeric(Object source)
	{
		final BeanWrapper src = new BeanWrapperImpl(source);
		PropertyDescriptor[] pds = src.getPropertyDescriptors();
		Set<String> emptyNames = new HashSet<>();
		for(PropertyDescriptor pd : pds)
		{
			Object srcValue = src.getPropertyValue(pd.getName());
			// 不能被忽略的字段
			if(pd.getPropertyType().getName().equals(BigDecimal.class.getName())
					|| pd.getPropertyType().getName().equals(Double.class.getName())
					|| pd.getPropertyType().getName().equals(Long.class.getName())
					|| pd.getPropertyType().getName().equals(Integer.class.getName()))
			{
				continue;
			}
			// 此处判断可根据需求修改
			if (srcValue == null && pd.getName() != null)
			{
				emptyNames.add(pd.getName());
			}
		}
		String[] result = new String[emptyNames.size()];
		String[] re = emptyNames.toArray(result);
		return re;
	}

	/**
	 * 获取日期值.
	 * @author liyuci
	 * @date 2022-03-20 09:45:16
	 * @param obj
	 * @param fieldName
	 * @return
	 */
	public LocalDateTime getLocalDateTime(Object obj, String fieldName)
	{
		LocalDateTime result = null;
		Object value;
		try
		{
			value = getValue(obj, fieldName);
			if(Util.blank.isNotBlank(value) && value instanceof LocalDateTime)
			{
				result = (LocalDateTime)value;
			}
			else if(Util.blank.isNotBlank(value) && value instanceof LocalDate)
			{
				LocalDate localDate = (LocalDate)value;
				result = localDate.atStartOfDay();
			}
			else if(Util.blank.isNotBlank(value) && value instanceof Date)
			{
				Date date = (Date)value;
				result = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return result;
	}
}
