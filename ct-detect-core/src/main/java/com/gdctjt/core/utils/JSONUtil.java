package com.gdctjt.core.utils;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gdctjt.core.constants.Constant;

/**
 * json工具类
 * 
 * @author chenguang
 * @date 2018-12-03 13:49:06
 */
public class JSONUtil
{

	/**
	 * 将jsonArray转化成实体类列表
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2018-12-03 17:23:33
	 *       </p>
	 * @param bridgeTech
	 * @param clazz
	 * @return
	 *         </p>
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<Object> transformToEntityList(String jsonData, Class clazz)
	{
		List<Object> listObject = new ArrayList<Object>();
		JSONArray array = JSONArray.parseArray(jsonData);
		for (Object object : array)
		{
			JSONObject jsonObject = (JSONObject) object;
			Object entity = JSONObject.toJavaObject(jsonObject, clazz);
			try
			{
				if (!checkObjAllFieldsIsNull(entity))
				{
					if (Util.reflect.isExistField(clazz, Constant.field.FIELD_DELFLAG))
					{// 存在delFlag字段
						Util.reflect.setProperty(entity, Constant.field.FIELD_DELFLAG, Constant.operate.YES);
					}
				}
			} 
			catch (Exception e)
			{
				e.printStackTrace();
			}
			listObject.add(entity);
		}
		return listObject;
	}

	/**
	 * 用于过滤不需要的字段,保留指定字段
	 * 
	 * @author zhoujun
	 * @date 2019-07-12 15:53
	 * @param dataSource 数据源
	 * @param clazz
	 * @param args       保留字段
	 * @return String
	 */
	public static String filterFieldsJson(Object dataSource, Class<?> clazz, String... args)
	{
		SimplePropertyPreFilter filter = new SimplePropertyPreFilter(clazz, args);
		return JSON.toJSONString(dataSource, filter);
	}

	/**
	 * 判断对象属性是否为空
	 * 
	 * @author zhoujun
	 * @date 2019-07-17 22:42
	 * @param object
	 * @return
	 * @throws Exception boolean
	 */
	public boolean checkObjAllFieldsIsNull(Object object) throws Exception
	{
		if (null == object)
		{
			return true;
		}
		for (Field f : object.getClass().getDeclaredFields())
		{
			f.setAccessible(true);
			if (f.get(object) != null && StringUtils.isNotBlank(f.get(object).toString()))
			{
				return false;
			}
		}
		return true;
	}

	/**
	 * //对象转字符串
	 * 
	 * @author durenniu
	 * @date 2020-07-19 21:17:50
	 * @param obj
	 * @return
	 */
	public <T> String obj2String(T obj)
	{
		ObjectMapper objectMapper = new ObjectMapper();
		if (obj == null)
		{
			return null;
		}
		try
		{
			return obj instanceof String ? (String) obj : objectMapper.writeValueAsString(obj);
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * //字符串转对象
	 * 
	 * @author durenniu
	 * @date 2020-07-19 21:18:02
	 * @param str
	 * @param clazz
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> T string2Obj(String str, Class<T> clazz)
	{
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		if (StringUtils.isEmpty(str) || clazz == null)
		{
			return null;
		}
		try
		{
			return clazz.equals(String.class) ? (T) str : objectMapper.readValue(str, clazz);
		}
		catch (IOException e)
		{
			e.printStackTrace();
			return null;
		}
	}

	public <T> List<T> string2ListObj(String str, Class<T> clazz) throws IOException
	{
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		List<T> beanList = objectMapper.readValue(str, new TypeReference<List<T>>()
		{
		});
		return beanList;
	}

	public <T> HashMap<String, T> string2HashMapObj(String str, Class<T> clazz) throws IOException
	{
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		JavaType javaType = objectMapper.getTypeFactory().constructMapType(HashMap.class, String.class, clazz);
		HashMap<String, T> map = objectMapper.readValue(str, javaType);
		return map;
	}

}
