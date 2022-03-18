package com.gdctjt.redis.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.stereotype.Component;

import cn.hutool.core.util.ReflectUtil;

/**
 * redis数据字典存取工具类
 * @author chenguang</p>
 * @date 2020年9月23日上午10:59:43</p>
 */
@Component
public class RedisDictionaryUtil {

	public final static String REDIS_DICTIONARY_RESOURCES = "dictionary:";

	public final static String REDIS_DICTIONARY_INDEX = "dictionaryIndex:";

	@Autowired
	private RedisUtil redisUtil;

	/**
	 * 根据value获取redis的数据字典信息（在查询数据量大的时候，建议使用批量查询，效率较快）
	 * @author chenguang</p>
	 * @date 2020年9月23日上午11:22:14</p>
	 * @param valueList
	 * @return</p>
	 */
	public Map<String, List<Object>> getDictionaryMap(List<String> valueList) {
		List<String> searchValueList = new ArrayList<String>();
		List<String> indexList = new ArrayList<String>(); // 目录节点list
		for (String value : valueList)
		{ // 遍历查询是否为目录节点
			List<Object> list = redisUtil.lGet(REDIS_DICTIONARY_INDEX + value, 0, -1);
			if (list != null && !list.isEmpty())
			{ // 不为空
				for (Object obj : list)
				{
					searchValueList.add((String) obj);
				}
				indexList.add(value); // 存放至目录节点list
			}
		}
		if (searchValueList.isEmpty())
		{ // 传入的参数list里面全是value内容节点
			searchValueList = valueList;
		}
		else
		{ // 传入的参数list中有index目录节点
			for (String value : valueList)
			{
				if (!searchValueList.contains(value) && !indexList.contains(value))
				{ // 说明该节点是内容节点且不在要搜索的list中
					searchValueList.add(value);
				}
			}
		}
		Map<String, List<Object>> map = new HashMap<String, List<Object>>();
		map = getSearchDictionary(searchValueList);
		return map;
	}

	@SuppressWarnings("unchecked")
	private Map<String, List<Object>> getSearchDictionary(List<String> searchValueList) {
		Map<String, List<Object>> map = new HashMap<String, List<Object>>();
		List<Object> list = redisUtil.getRedisTemplate().executePipelined(new RedisCallback<Object>() {
			@Override
			public Object doInRedis(RedisConnection connection) throws DataAccessException {
				connection.openPipeline();
				for (String value : searchValueList)
				{
					String key = REDIS_DICTIONARY_RESOURCES + value;
					connection.hGetAll(key.getBytes());
				}
				return null;
			}
		}, redisUtil.getRedisTemplate().getValueSerializer());
		for (Object object : list)
		{
			LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
			linkedHashMap = (LinkedHashMap<String, Object>) object;
			if (linkedHashMap.isEmpty())
			{
				continue;
			}
			else
			{
				List<Object> dictionaryList = linkedHashMap.entrySet().stream().map(e -> { return e.getValue(); }).collect(Collectors.toList());
				dictionaryList.sort((a, b) -> Long.compare(Long.valueOf(String.valueOf(ReflectUtil.getFieldValue(a, "sortOrder"))), Long.valueOf(String.valueOf(ReflectUtil.getFieldValue(b, "sortOrder")))));
				String key = linkedHashMap.keySet().iterator().next();
				map.put(key.split("_")[1], dictionaryList);
			}

		}
		return map;
	}
}
