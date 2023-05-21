package com.gdctjt.backstage.core.util;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;

/**
 * Json工具类.
 * @author liyuci
 * @date 2023-04-02 09:35:22
 */
public class JsonUtil
{
	/**
	 * 是否为JSON类型字符串，首尾都为大括号或中括号判定为JSON字符串.
	 * @author liyuci
	 * @date 2023-04-02 09:37:19
	 * @param json
	 * @return
	 */
	public boolean isTypeJSON(String json)
	{
		return JSONUtil.isJson(json);
	}
	
	/**
	 * JSON字符串转JSONArray.
	 * @author liyuci
	 * @date 2023-04-02 09:38:29
	 * @param json
	 * @return
	 */
	public JSONArray parseArray(String json)
	{
		if(json.startsWith("{") && json.endsWith("}"))
		{
			json = "[" + json + "]";
		}
		return JSONUtil.parseArray(json);
	}
	
	/**
	 * 通过表达式获取JSON中嵌套的对象.
	 * @author liyuci
	 * @date 2023-04-02 09:40:22
	 * @param <T>
	 * @param json
	 * @param expression
	 * @param defaultValue
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public <T> T getByPath(JSON json, String expression, T defaultValue)
	{
		T value = JSONUtil.getByPath(json, expression, defaultValue);
		// 字符串需要去掉两边的中括号
		if(BaseUtils.blank.isNotBlank(value) && value instanceof String)
		{
			String result = value.toString();
			if(result.startsWith("[") && result.endsWith("]"))
			{
				result = result.substring(1, result.length() - 1);
			}
			value = (T)result;
		}
		return value;
	}
	
}
