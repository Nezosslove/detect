package com.gdctjt.backstage.core.util;

import com.gdctjt.backstage.reviseconfig.fieldmetadata.FieldMetadata;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.FieldMetadataCache;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.FieldMetadataService;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.IFieldMetadataService;
import com.gdctjt.backstage.reviseconfig.tablemetadata.ITableMetadataService;
import com.gdctjt.backstage.reviseconfig.tablemetadata.TableMetadataService;
import com.gdctjt.core.constants.Constant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.scheduling.annotation.Async;

/**
 * 痕迹数据缓存工具类.
 * @author liyuci
 * @date 2022-03-24 11:16:34
 */
public class ReviseCacheUtil
{

	private static String REVISE_METADATA_PREFIX = "ReviseMetadata";
	private static String REVISE_OBJ_PREFIX = "ReviseObj";
	private static String REVISE_FIELD_PREFIX = "ReviseField";
	
	/**
	 * 将所有的元数据信息重新刷入缓存.
	 * 1、保存类字段的元数据信息;
	 * 2、保存类字段存在默认值的字段信息.
	 * 异步：用户后台管理模块操作.
	 * @author liyuci
	 * @date 2022-03-24 11:18:07
	 */
	@Async
	public void handleAllMetadatasToCache(String appName)
	{
		if(BaseUtils.blank.isNotBlank(BaseUtils.redis))
		{
			ITableMetadataService tableMetadataService = BaseUtils.appContext.getBean(TableMetadataService.class);
			IFieldMetadataService fieldMetadataService = BaseUtils.appContext.getBean(FieldMetadataService.class);
			if(BaseUtils.blank.isNotBlank(tableMetadataService) && BaseUtils.blank.isNotBlank(fieldMetadataService))
			{
				// 1、获取所有业务类型元数据信息
				List<String> listType = tableMetadataService.listType(appName);
				
				// 2、清除子系统中的相关缓存信息
				cleanMetadatasCache(appName, listType);
				
				// 3、根据所有业务类型获取相关的字段元数据信息
				List<FieldMetadata> listFieldMetadata = fieldMetadataService.listByTypes(listType);
				
				// 4、将相关数据重新刷入缓存
				allMetadatasToCache(appName, listFieldMetadata, listType);
			}
		}
	}
	
	/**
	 * 将单个元数据信息重新刷入缓存.
	 * @author liyuci
	 * @date 2022-03-24 11:19:13
	 * @param type		业务类型/类名.
	 * 异步：用户后台管理模块操作.
	 */
	@Async
	public void handleMetadataToCache(String appName, String type)
	{
		if(BaseUtils.blank.isNotBlank(BaseUtils.redis))
		{
			IFieldMetadataService fieldMetadataService = BaseUtils.appContext.getBean(FieldMetadataService.class);
			if(BaseUtils.blank.isNotBlank(fieldMetadataService) && BaseUtils.blank.isNotBlank(type))
			{
				List<String> listType = new ArrayList<>();
				listType.add(type);
				
				// 1、清除子系统中的相关缓存信息
				cleanMetadatasCache(appName, listType);
				
				// 2、根据所有业务类型获取相关的字段元数据信息
				List<FieldMetadata> listFieldMetadata = fieldMetadataService.listByTypes(listType);
				
				// 3、将相关数据重新刷入缓存
				allMetadatasToCache(appName, listFieldMetadata, listType);
			}
		}
	}
	
	/**
	 * 将多个元数据信息重新刷入缓存.
	 * @author liyuci
	 * @date 2022-03-24 14:09:07
	 * @param listType		业务类型/类名.
	 * 异步：用户后台管理模块操作.
	 */
	@Async
	public void handleMetadatasToCache(String appName, List<String> listType)
	{
		if(BaseUtils.blank.isNotBlank(BaseUtils.redis))
		{
			IFieldMetadataService fieldMetadataService = BaseUtils.appContext.getBean(FieldMetadataService.class);
			if(BaseUtils.blank.isNotBlank(fieldMetadataService) && BaseUtils.blank.isNotBlank(listType))
			{
				// 1、清除子系统中的相关缓存信息
				cleanMetadatasCache(appName, listType);
				
				// 2、根据所有业务类型获取相关的字段元数据信息
				List<FieldMetadata> listFieldMetadata = fieldMetadataService.listByTypes(listType);
				
				// 3、将相关数据重新刷入缓存
				allMetadatasToCache(appName, listFieldMetadata, listType);
			}
		}
	}
	
	/**
	 * 获取元数据字段及其默认值信息.
	 * @author liyuci
	 * @date 2022-03-25 08:41:35
	 * @param appName
	 * @param type
	 * @return
	 */
	public Map<String, String> getFieldNameAndDefaultValueMap(String appName, String type)
	{
		Map<String, String> fieldNameAndDefaultValueMap = new HashMap<>();
		String key = getDefaultsKey(appName, type);
		if(BaseUtils.redis.hasKey(key))
		{
			Map<Object, Object> keyValueMap = BaseUtils.redis.hmget(key);
			if(BaseUtils.blank.isNotBlank(keyValueMap))
			{
				for(Map.Entry<Object, Object> map : keyValueMap.entrySet()) 
				{
					if(BaseUtils.blank.isNotBlank(map.getKey()) && BaseUtils.blank.isNotBlank(map.getValue()))
					{
						fieldNameAndDefaultValueMap.put(map.getKey().toString(), map.getValue().toString());
					}
				}
			}
		}
		return fieldNameAndDefaultValueMap;
	}
	
	/**
	 * 更新保存最新痕迹对象信息.
	 * @author liyuci
	 * @date 2022-03-25 09:54:43
	 * @param appName
	 * @param obj
	 * @param seconds
	 */
	public void saveOrUpdateLastesReviseObj(String appName, Object obj, long seconds)
	{
		if(BaseUtils.blank.isNotBlank(obj))
		{
			if(BaseUtils.reflect.isExistField(obj.getClass(), Constant.field.FIELD_ID))
			{
				String id = BaseUtils.reflect.getString(obj, Constant.field.FIELD_ID);
				if(BaseUtils.blank.isNotBlank(id))
				{
					String key = getLastesReviseObjKey(appName, obj.getClass().getSimpleName(), id);
					BaseUtils.redis.set(key, obj, seconds);
				}
			}
		}
	}
	
	/**
	 * 获取最新的痕迹对象信息.
	 * @author liyuci
	 * @date 2022-03-25 09:52:09
	 * @param appName
	 * @param type
	 * @param id
	 * @return
	 */
	public Object getLastesReviseObj(String appName, String type, String id)
	{
		Object obj = null;
		String key = getLastesReviseObjKey(appName, type, id);
		if(BaseUtils.redis.hasKey(key))
		{
			obj = BaseUtils.redis.get(key);
		}
		return obj;
	}
	
	/**
	 * 获取字段的元数据信息.
	 * @author liyuci
	 * @date 2022-03-25 10:05:36
	 * @param appName
	 * @param type
	 * @param fieldName
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<FieldMetadata> getListFieldMetadata(String appName, String type, String fieldName)
	{
		List<FieldMetadata> listFieldMetadata = new ArrayList<>();
		String key = getMetadatasKey(appName, type, fieldName);
		if(BaseUtils.redis.hasKey(key))
		{
			List<Object> listObject = BaseUtils.redis.lGet(key, 0, -1);
			if(BaseUtils.blank.isNotBlank(listObject))
			{
				FieldMetadata fieldMetadata = null;
				for(Object obj : listObject)
				{
					if(obj instanceof List)
					{
						List<Object> objs = (List<Object>)obj;
						for(Object o : objs)
						{
							if(o instanceof FieldMetadataCache)
							{
								if(BaseUtils.blank.isNotBlank(o))
								{
									fieldMetadata = new FieldMetadata();
									FieldMetadataCache fieldMetadataCache = (FieldMetadataCache)o;
									fieldMetadata.setFieldName(fieldName);
									fieldMetadata.setFieldKey(fieldMetadataCache.getFieldKey());
									fieldMetadata.setFieldValue(fieldMetadataCache.getFieldValue());
									listFieldMetadata.add(fieldMetadata);
								}
							}
						}
					}
				}
			}
		}
		return listFieldMetadata;
	}
	
	/**
	 * 保存已填写过的字段信息.
	 * @author liyuci
	 * @date 2022-03-25 10:22:25
	 * @param appName
	 * @param type
	 * @param fieldNameSet
	 */
	public void saveOrUpdateReviseField(String appName, String type, String id, Set<String> fieldNameSet)
	{
		if(BaseUtils.blank.isNotBlank(fieldNameSet))
		{
			String key = getReviseFieldKey(appName, type, id);
			if(BaseUtils.redis.hasKey(key))
			{
				BaseUtils.redis.del(key);
			}
			// 使用该方式时不会覆盖以前存在的值，这里需要先删除再进行保存.
			BaseUtils.redis.sSet(key, fieldNameSet);
		}
	}
	
	/**
	 * 获取已填写过的字段信息.
	 * @author liyuci
	 * @date 2022-03-25 10:29:29
	 * @param appName
	 * @param type
	 * @param id
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Set<String> getReviseFieldSet(String appName, String type, String id)
	{
		Set<String> reviseFieldSet = new HashSet<>();
		String key = getReviseFieldKey(appName, type, id);
		if(BaseUtils.redis.hasKey(key))
		{
			Set<Object> valueSet = BaseUtils.redis.sGet(key);
			if(BaseUtils.blank.isNotBlank(valueSet))
			{
				for(Object obj : valueSet)
				{
					if(BaseUtils.blank.isNotBlank(obj) && obj instanceof HashMap)
					{
						Map<String, Object> fieldNameAndValueMap = (Map<String, Object>)obj;
						for(Map.Entry<String, Object> map : fieldNameAndValueMap.entrySet()) 
						{
							if(BaseUtils.blank.isNotBlank(map.getKey()))
							{
								reviseFieldSet.add(map.getKey());
							}
						}
					}
				}
			}
		}
		return reviseFieldSet;
	}
	
	/**
	 * 获取元数据字段名称信息.
	 * @author liyuci
	 * @date 2022-03-25 10:39:03
	 * @param appName
	 * @param type
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public Set<String> getMetadataFieldNameSet(String appName, String type)
	{
		Set<String> metadataFieldNameSet = new HashSet<>();
		String key = getFieldsKey(appName, type);
		if(BaseUtils.redis.hasKey(key))
		{
			Set<Object> valueSet = BaseUtils.redis.sGet(key);
			if(BaseUtils.blank.isNotBlank(valueSet))
			{
				for(Object obj : valueSet)
				{
					if(BaseUtils.blank.isNotBlank(obj) && obj instanceof HashMap)
					{
						Map<String, Object> fieldNameAndValueMap = (Map<String, Object>)obj;
						for(Map.Entry<String, Object> map : fieldNameAndValueMap.entrySet()) 
						{
							if(BaseUtils.blank.isNotBlank(map.getKey()))
							{
								metadataFieldNameSet.add(map.getKey());
							}
						}
					}
				}
			}
		}
		return metadataFieldNameSet;
	}
	
	/**
	 * 清除子系统中的相关缓存信息.
	 * @author liyuci
	 * @date 2022-03-24 15:48:12
	 * @param appName
	 * @param listType
	 */
	private void cleanMetadatasCache(String appName, List<String> listType)
	{
		if(BaseUtils.blank.isNotBlank(listType))
		{
			Set<String> removeKeySet = new HashSet<>();
			for(String type : listType)
			{
				String pattern = getReviseMetadataPrefix(appName) + ":" + type + ":";
				Set<String> keySet = BaseUtils.redis.keys(pattern);
				if(BaseUtils.blank.isNotBlank(keySet))
				{
					removeKeySet.addAll(keySet);
				}
			}
			if(BaseUtils.blank.isNotBlank(removeKeySet))
			{
				BaseUtils.redis.getRedisTemplate().delete(removeKeySet);
			}
		}
	}
	
	/**
	 * 将元数据信息刷入缓存.
	 * @author liyuci
	 * @date 2022-03-24 17:30:46
	 * @param listFieldMetadata
	 * @param listType
	 */
	private void allMetadatasToCache(String appName, List<FieldMetadata> listFieldMetadata, List<String> listType)
	{
		// 业务类型对应的留痕字段信息(fields)
		Map<String, Set<String>> typeAndFieldSetMap = getTypeAndFieldSetMap(listFieldMetadata, listType);
		// 业务类型与字段名称对应的默认值信息(defaults)
		Map<String, Map<String, Object>> typeAndFieldDefaultValueMap = getTypeAndFieldDefaultValueMap(listFieldMetadata, listType);
		// 业务类型与字段名称对应的元数据集合信息(metadatas)
		Map<String, Map<String, List<FieldMetadataCache>>> typeAndFieldListMetadataCacheMap = getTypeAndFieldListMetadataCacheMap(listFieldMetadata, listType);
		
		// 
		fieldsToCache(appName, typeAndFieldSetMap);
		defaultsToCache(appName, typeAndFieldDefaultValueMap);
		metadatasToCache(appName, typeAndFieldListMetadataCacheMap);
	}
	
	/**
	 * 获取业务类型的字段信息(fields).
	 * @author liyuci
	 * @date 2022-03-24 16:49:34
	 * @param listFieldMetadata
	 * @param type
	 * @return
	 */
	private Set<String> getFieldSet(List<FieldMetadata> listFieldMetadata, String type)
	{
		Set<String> fieldSet = new HashSet<>();
		if(BaseUtils.blank.isNotBlank(listFieldMetadata) && BaseUtils.blank.isNotBlank(type))
		{
			for(FieldMetadata fieldMetadata : listFieldMetadata)
			{
				if(type.equals(fieldMetadata.getType()))
				{
					fieldSet.add(fieldMetadata.getFieldName());
				}
			}
		}
		return fieldSet;
	}
	
	/**
	 * 获取业务类型对应的留痕字段信息(fields).
	 * @author liyuci
	 * @date 2022-03-24 17:10:51
	 * @param listFieldMetadata
	 * @param listType
	 * @return
	 */
	private Map<String, Set<String>> getTypeAndFieldSetMap(List<FieldMetadata> listFieldMetadata, List<String> listType)
	{
		Map<String, Set<String>> typeAndFieldSetMap = new HashMap<>();
		for(String type : listType)
		{
			Set<String> fieldSet = getFieldSet(listFieldMetadata, type);
			if(BaseUtils.blank.isNotBlank(fieldSet))
			{
				typeAndFieldSetMap.put(type, fieldSet);
			}
		}
		return typeAndFieldSetMap;
	}
	
	/**
	 * 获取字段名称对应的默认值信息(defaults).
	 * @author liyuci
	 * @date 2022-03-24 16:52:23
	 * @param listFieldMetadata
	 * @param type
	 * @return
	 */
	private Map<String, Object> getFieldAndDefaultValueMap(List<FieldMetadata> listFieldMetadata, String type)
	{
		Map<String, Object> fieldAndDefaultValueMap = new HashMap<>();
		if(BaseUtils.blank.isNotBlank(listFieldMetadata) && BaseUtils.blank.isNotBlank(type))
		{
			for(FieldMetadata fieldMetadata : listFieldMetadata)
			{
				if(type.equals(fieldMetadata.getType())
						&& BaseUtils.blank.isNotBlank(fieldMetadata.getDefaultValue()))
				{
					fieldAndDefaultValueMap.put(fieldMetadata.getFieldName(), fieldMetadata.getDefaultValue());
				}
			}
		}
		return fieldAndDefaultValueMap;
	}
	
	/**
	 * 获取业务类型与字段名称对应的默认值信息(defaults).
	 * @author liyuci
	 * @date 2022-03-24 17:13:20
	 * @param listFieldMetadata
	 * @param listType
	 * @return
	 */
	private Map<String, Map<String, Object>> getTypeAndFieldDefaultValueMap(List<FieldMetadata> listFieldMetadata, List<String> listType)
	{
		Map<String, Map<String, Object>> typeAndFieldDefaultValueMap = new HashMap<>();
		for(String type : listType)
		{
			Map<String, Object> fieldAndDefaultValueMap = getFieldAndDefaultValueMap(listFieldMetadata, type);
			if(BaseUtils.blank.isNotBlank(fieldAndDefaultValueMap))
			{
				typeAndFieldDefaultValueMap.put(type, fieldAndDefaultValueMap);
			}
		}
		return typeAndFieldDefaultValueMap;
	}
	
	/**
	 * 获取字段名称对应的元数据集合信息(metadatas).
	 * @author liyuci
	 * @date 2022-03-24 16:54:48
	 * @param listFieldMetadata
	 * @param type
	 * @return
	 */
	private Map<String, List<FieldMetadataCache>> getFieldAndListFieldMetadataCacheMap(List<FieldMetadata> listFieldMetadata, String type)
	{
		Map<String, List<FieldMetadataCache>> fieldAndListFieldMetadataCacheMap = new HashMap<>();
		if(BaseUtils.blank.isNotBlank(listFieldMetadata) && BaseUtils.blank.isNotBlank(type))
		{
			List<FieldMetadataCache> listFieldMetadataCache = null;
			FieldMetadataCache fieldMetadataCache = null;
			for(FieldMetadata fieldMetadata : listFieldMetadata)
			{
				if(type.equals(fieldMetadata.getType()))
				{
					if(fieldAndListFieldMetadataCacheMap.containsKey(fieldMetadata.getFieldName()))
					{
						listFieldMetadataCache = fieldAndListFieldMetadataCacheMap.get(fieldMetadata.getFieldName());
					}
					else
					{
						listFieldMetadataCache = new ArrayList<>(); 
					}
					fieldMetadataCache = new FieldMetadataCache();
					fieldMetadataCache.setFieldKey(fieldMetadata.getFieldKey());
					fieldMetadataCache.setFieldValue(fieldMetadata.getFieldValue());
					listFieldMetadataCache.add(fieldMetadataCache);
					fieldAndListFieldMetadataCacheMap.put(fieldMetadata.getFieldName(), listFieldMetadataCache);
				}
			}
		}
		return fieldAndListFieldMetadataCacheMap;
	}
	
	/**
	 * 获取业务类型与字段名称对应的元数据集合信息(metadatas).
	 * @author liyuci
	 * @date 2022-03-24 17:15:08
	 * @return
	 */
	private Map<String, Map<String, List<FieldMetadataCache>>> getTypeAndFieldListMetadataCacheMap(List<FieldMetadata> listFieldMetadata, List<String> listType)
	{
		Map<String, Map<String, List<FieldMetadataCache>>> typeAndFieldListMetadataCacheMap = new HashMap<>();
		for(String type : listType)
		{
			Map<String, List<FieldMetadataCache>> fieldAndListFieldMetadataCacheMap = getFieldAndListFieldMetadataCacheMap(listFieldMetadata, type);
			if(BaseUtils.blank.isNotBlank(fieldAndListFieldMetadataCacheMap))
			{
				typeAndFieldListMetadataCacheMap.put(type, fieldAndListFieldMetadataCacheMap);
			}
		}
		return typeAndFieldListMetadataCacheMap;
	}
	
	/**
	 * 业务类型对应的留痕字段信息(fields)刷入缓存.
	 * @author liyuci
	 * @date 2022-03-24 15:54:42
	 * @param typeAndFieldSetMap
	 */
	private void fieldsToCache(String appName, Map<String, Set<String>> typeAndFieldSetMap)
	{
		if(BaseUtils.blank.isNotBlank(typeAndFieldSetMap))
		{
			for(Map.Entry<String, Set<String>> map : typeAndFieldSetMap.entrySet()) 
			{
				if(BaseUtils.blank.isNotBlank(map.getKey()) && BaseUtils.blank.isNotBlank(map.getValue()))
				{
					String key = getFieldsKey(appName, map.getKey());
					BaseUtils.redis.sSet(key, map.getValue());
				}
			}
		}
	}
	
	/**
	 * 业务类型与字段名称对应的默认值信息(defaults)刷入缓存.
	 * @author liyuci
	 * @date 2022-03-24 15:55:26
	 * @param typeAndFieldDefaultValueMap
	 */
	private void defaultsToCache(String appName, Map<String, Map<String, Object>> typeAndFieldDefaultValueMap)
	{
		if(BaseUtils.blank.isNotBlank(typeAndFieldDefaultValueMap))
		{
			for(Map.Entry<String, Map<String, Object>> map : typeAndFieldDefaultValueMap.entrySet()) 
			{
				if(BaseUtils.blank.isNotBlank(map.getKey()) && BaseUtils.blank.isNotBlank(map.getValue()))
				{
					String key = getDefaultsKey(appName, map.getKey());
					BaseUtils.redis.hmset(key, map.getValue());
				}
			}
		}
	}
	
	/**
	 * 业务类型与字段名称对应的元数据集合信息(metadatas)刷入缓存.
	 * @author liyuci
	 * @date 2022-03-24 15:55:36
	 * @param typeAndFieldListMetadataCacheMap
	 */
	private void metadatasToCache(String appName, Map<String, Map<String, List<FieldMetadataCache>>> typeAndFieldListMetadataCacheMap)
	{
		if(BaseUtils.blank.isNotBlank(typeAndFieldListMetadataCacheMap))
		{
			for(Map.Entry<String, Map<String, List<FieldMetadataCache>>> map : typeAndFieldListMetadataCacheMap.entrySet()) 
			{
				if(BaseUtils.blank.isNotBlank(map.getKey()) && BaseUtils.blank.isNotBlank(map.getValue()))
				{
					for(Map.Entry<String, List<FieldMetadataCache>> fieldMap : map.getValue().entrySet())
					{
						if(BaseUtils.blank.isNotBlank(fieldMap.getKey()) && BaseUtils.blank.isNotBlank(fieldMap.getValue()))
						{
							String key = getMetadatasKey(appName, map.getKey(), fieldMap.getKey());
							BaseUtils.redis.lSet(key, fieldMap.getValue());
						}
					}
				}
			}
		}
	}
	
	/**
	 * 获取元数据的前缀信息Key.
	 * @author liyuci
	 * @date 2022-03-24 12:10:36
	 * @return
	 */
	private String getReviseMetadataPrefix(String appName)
	{
		return REVISE_METADATA_PREFIX + ":" + appName;
	}
	
	/**
	 * 获取修订对象的前缀信息Key.
	 * @author liyuci
	 * @date 2022-03-25 09:16:51
	 * @param appName
	 * @return
	 */
	private String getReviseObjPrefix(String appName)
	{
		return REVISE_OBJ_PREFIX + ":" + appName;
	}
	
	/**
	 * 获取修订对象字段的前缀信息Key.
	 * @author liyuci
	 * @date 2022-03-25 09:17:33
	 * @param appName
	 * @return
	 */
	private String getReviseFieldPrefix(String appName)
	{
		return REVISE_FIELD_PREFIX + ":" + appName;
	}
	
	/**
	 * 业务类型中需要保留痕迹信息的字段集合的Key.
	 * Key对应的Value为Set<String>类型的集合.
	 * @author liyuci
	 * @date 2022-03-24 12:02:45
	 * @param type		业务类型/类名.
	 * @return
	 */
	private String getFieldsKey(String appName, String type)
	{
		return getReviseMetadataPrefix(appName) + ":" + type + ":fields";
	}
	
	/**
	 * 业务类型中有默认值的字段默认值集合的Key.
	 * Key对应的Value为Map<String, String>类型的集合.
	 * @author liyuci
	 * @date 2022-03-24 13:49:51
	 * @param type		业务类型/类名.
	 * @return
	 */
	private String getDefaultsKey(String appName, String type)
	{
		return getReviseMetadataPrefix(appName) + ":" + type + ":defaults";
	}
	
	/**
	 * 业务类型中字段的元数据信息集合的key.
	 * Key对应的Value为List<Map<String, String>>类型的集合.
	 * @author liyuci
	 * @date 2022-03-24 13:55:42
	 * @param type		业务类型/类名.
	 * @param fieldName		字段名称.
	 * @return
	 */
	private String getMetadatasKey(String appName, String type, String fieldName)
	{
		return getReviseMetadataPrefix(appName) + ":" + type + ":metadatas:" + fieldName;
	}
	
	/**
	 * 获取最新的痕迹数据信息Key.
	 * @author liyuci
	 * @date 2022-03-25 09:34:07
	 * @param appName
	 * @param type
	 * @param id
	 * @return
	 */
	private String getLastesReviseObjKey(String appName, String type, String id)
	{
		return getReviseObjPrefix(appName) + ":" + type + ":" + id;
	}
	
	/**
	 * 获取最新的痕迹字段信息Key.
	 * @author liyuci
	 * @date 2022-03-25 10:24:23
	 * @param appName
	 * @param type
	 * @param id
	 * @return
	 */
	private String getReviseFieldKey(String appName, String type, String id)
	{
		return getReviseFieldPrefix(appName) + ":" + type + ":" + id;
	}
	
}
