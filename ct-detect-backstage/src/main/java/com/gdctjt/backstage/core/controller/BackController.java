package com.gdctjt.backstage.core.controller;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.proxy.HibernateProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import com.gdctjt.backstage.sys.bs.dictionary.Dictionary;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisDictionaryUtil;
import com.gdctjt.redis.util.RedisUtil;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;

/**
 * ct-base模块的基础控制器.
 * 
 * @author chenguang
 * @date 2018-10-16 13:59:38
 */
public abstract class BackController<T> extends BaseController<T>
{
	@PersistenceContext
	private EntityManager entityManager;
	@Autowired
	public RedisDictionaryUtil redisDictionaryUtil;
	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	private IDictionaryService dictionaryService;
	
	/**
	 *
	 * @author yekuncai
	 * @date 2019-04-28 08:46:05
	 * @param listZtreeEntity
	 * @param checkIds
	 */
	public void setZtreeCheck(List<ZtreeEntity> listZtreeEntity, String checkIds)
	{
		if (Util.blank.isBlank(checkIds))
		{
			return;
		}
		for (ZtreeEntity ztreeEntity : listZtreeEntity)
		{
			if (checkIds.contains(ztreeEntity.getId()))
			{
				ztreeEntity.setChecked(true);
				return;
			}
		}
	}
	
	/**
	 * 返回新增编辑数据.
	 * @author liyuci
	 * @date 2022-03-03 16:10:08
	 * @param entity	（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @return
	 */
	public RestResult<Map<String, Object>> toAddEdit(Object entity)
	{
		Map<String, Object> map = getAddEditShowMap(entity, false, null, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回新增编辑数据.
	 * @author liyuci
	 * @date 2022-03-03 16:10:43
	 * @param entity						（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toAddEdit(Object entity, Map<String, String> fieldNameAndDictValueMap)
	{
		Map<String, Object> map = getAddEditShowMap(entity, false, fieldNameAndDictValueMap, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回新增编辑数据.
	 * @author liyuci
	 * @date 2022-03-03 16:10:48
	 * @param entity		（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param extMap		（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toAddEditExt(Object entity, Map<String, Object> extMap)
	{
		Map<String, Object> map = getAddEditShowMap(entity, false, null, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回新增编辑数据.
	 * @author liyuci
	 * @date 2022-03-03 16:10:52
	 * @param entity						（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @param extMap						（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toAddEditExt(Object entity, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = getAddEditShowMap(entity, false, fieldNameAndDictValueMap, extMap);
		return RestResult.ok(map);
	}

	/**
	 * 返回列表数据.
	 * @author liyuci
	 * @date 2022-03-10 11:53:13
	 * @param list		（可选）List实体列表，默认为Controller的泛型类.
	 * @return
	 */
	public RestResult<Map<String, Object>> toList(List<?> list)
	{
		Map<String, Object> map = getListMap(list, null, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回列表数据.
	 * @author liyuci
	 * @date 2022-03-10 12:40:04
	 * @param list							（可选）List实体列表，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toList(List<?> list, Map<String, String> fieldNameAndDictValueMap)
	{
		Map<String, Object> map = getAddEditShowMap(list, false, fieldNameAndDictValueMap, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回列表数据.
	 * @author liyuci
	 * @date 2022-03-10 12:48:32
	 * @param list			（可选）List实体列表，默认为Controller的泛型类.
	 * @param extMap			
	 * @return
	 */
	public RestResult<Map<String, Object>> toListExt(List<?> list, Map<String, Object> extMap)
	{
		Map<String, Object> map = getListMap(list, null, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回列表数据.
	 * @author liyuci
	 * @date 2022-03-10 12:48:57
	 * @param list							（可选）List实体列表，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @param extMap						（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toListExt(List<?> list, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = getListMap(list, fieldNameAndDictValueMap, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:31:46
	 * @param page		（必填）分页数据信息.
	 * @return
	 */
	public RestPageResult toList(Page<?> page)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, null, false, null, null);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:26:21
	 * @param page
	 * @param entityClass	（可选）返回的实体类信息列表与当前Controller的泛型无关的类.
	 * @return
	 */
	public RestPageResult toList(Page<?> page, Class<?> entityClass)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, entityClass, true, null, null);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:27:32
	 * @param page
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @return
	 */
	public RestPageResult toList(Page<?> page, Map<String, String> fieldNameAndDictValueMap)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, null, false, fieldNameAndDictValueMap, null);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:28:35
	 * @param page
	 * @param entityClass					（可选）返回的实体类信息列表与当前Controller的泛型无关的类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @return
	 */
	public RestPageResult toList(Page<?> page, Class<?> entityClass, Map<String, String> fieldNameAndDictValueMap)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, entityClass, true, fieldNameAndDictValueMap, null);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:28:56
	 * @param page
	 * @param extMap	（可选）额外的返回信息Map.
	 * @return
	 */
	public RestPageResult toListExt(Page<?> page, Map<String, Object> extMap)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, null, false, null, extMap);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:29:34
	 * @param page
	 * @param entityClass		（可选）返回的实体类信息列表与当前Controller的泛型无关的类.
	 * @param extMap			（可选）额外的返回信息Map.
	 * @return
	 */
	public RestPageResult toListExt(Page<?> page, Class<?> entityClass, Map<String, Object> extMap)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, entityClass, true, null, extMap);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回分页数据.
	 * @author liyuci
	 * @date 2022-03-03 15:30:45
	 * @param page
	 * @param entityClass				（可选）返回的实体类信息列表与当前Controller的泛型无关的类.
	 * @param fieldNameAndDictValueMap	（可选）字段名称与数据字典编码Map.
	 * @param extMap					（可选）额外的返回信息Map.
	 * @return
	 */
	public RestPageResult toListExt(Page<?> page, Class<?> entityClass, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, entityClass, true, fieldNameAndDictValueMap, extMap);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			return RestPageResult.ok(page, fieldNameAndListDictVoMap);
		}
		return RestPageResult.ok(page);
	}
	
	/**
	 * 返回查看数据.
	 * @author liyuci
	 * @date 2022-03-03 16:31:41
	 * @param entity		（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @return
	 */
	public RestResult<Map<String, Object>> toShow(Object entity)
	{
		Map<String, Object> map = getAddEditShowMap(entity, true, null, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回查看数据.
	 * @author liyuci
	 * @date 2022-03-03 16:32:38
	 * @param entity						（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toShow(Object entity, Map<String, String> fieldNameAndDictValueMap)
	{
		Map<String, Object> map = getAddEditShowMap(entity, true, fieldNameAndDictValueMap, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回查看数据.
	 * @author liyuci
	 * @date 2022-03-03 16:32:44
	 * @param entity
	 * @param extMap		（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toShowExt(Object entity, Map<String, Object> extMap)
	{
		Map<String, Object> map = getAddEditShowMap(entity, true, null, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 返回查看数据.
	 * @author liyuci
	 * @date 2022-03-03 16:32:48
	 * @param entity						（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @param extMap						（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toShowExt(Object entity, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = getAddEditShowMap(entity, true, fieldNameAndDictValueMap, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作成功.
	 * @author liyuci
	 * @date 2022-03-04 09:00:10
	 * @return
	 */
	public RestResult<String> toOpSuccess()
	{
		return RestResult.ok();
	}
	
	/**
	 * 操作成功.
	 * @author liyuci
	 * @date 2022-03-04 09:00:24
	 * @param msg		提示信息，允许为空，默认为：操作成功
	 * @return
	 */
	public RestResult<String> toOpSuccess(String msg)
	{
		if(Util.blank.isBlank(msg))
		{
			return RestResult.ok();
		}
		return RestResult.ok(msg);
	}
	
	/**
	 * 操作失败.
	 * @author liyuci
	 * @date 2022-03-04 09:00:28
	 * @return
	 */
	public RestResult<String> toOpFailure()
	{
		return RestResult.failure();
	}
	
	/**
	 * 操作失败.
	 * @author liyuci
	 * @date 2022-03-04 09:00:39
	 * @param msg		提示信息，允许为空，默认为：服务器错误，请联系管理员
	 * @return
	 */
	public RestResult<String> toOpFailure(String msg)
	{
		if(Util.blank.isBlank(msg))
		{
			return RestResult.failure();
		}
		return RestResult.failure(msg);
	}
	
	/**
	 * 操作成功/失败.
	 * @author liyuci
	 * @date 2022-03-04 10:53:13
	 * @param successOrFailure		是否成功，true：成功；false：失败
	 * @return
	 */
	public RestResult<String> toOp(boolean successOrFailure)
	{
		if(successOrFailure)
		{
			return toOpSuccess();
		}
		return toOpFailure();
	}
	
	/**
	 * 操作成功/失败.
	 * @author liyuci
	 * @date 2022-03-04 10:53:33
	 * @param successOrFailure		是否成功，true：成功；false：失败
	 * @param msg					提示信息，true：允许为空，默认为：操作成功；false：允许为空，默认为：服务器错误，请联系管理员
	 * @return
	 */
	public RestResult<String> toOp(boolean successOrFailure, String msg)
	{
		if(successOrFailure)
		{
			return toOpSuccess(msg);
		}
		return toOpFailure(msg);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-04 09:00:53
	 * @param entity		（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @return
	 */
	public RestResult<Map<String, Object>> toOp(Object entity)
	{
		Map<String, Object> map = getOpMap(entity, false, null, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-04 09:04:36
	 * @param entity						（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toOp(Object entity, Map<String, String> fieldNameAndDictValueMap)
	{
		Map<String, Object> map = getOpMap(entity, false, fieldNameAndDictValueMap, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-04 09:05:32
	 * @param entity		（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @return
	 */
	public RestResult<Map<String, Object>> toOpWithoutDict(Object entity)
	{
		Map<String, Object> map = getOpMap(entity, true, null, null);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-04 09:08:43
	 * @param entity		（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param extMap		（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toOpExt(Object entity, Map<String, Object> extMap)
	{
		Map<String, Object> map = getOpMap(entity, false, null, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-04 09:09:19
	 * @param entity						（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
	 * @param extMap						（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toOpExt(Object entity, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = getOpMap(entity, false, fieldNameAndDictValueMap, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-04 09:09:36
	 * @param entity		（可选）实体信息，兼容List和实体，默认为Controller的泛型类.
	 * @param extMap		（可选）额外的返回信息Map.
	 * @return
	 */
	public RestResult<Map<String, Object>> toOpExtWithoutDict(Object entity, Map<String, Object> extMap)
	{
		Map<String, Object> map = getOpMap(entity, true, null, extMap);
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-15 15:45:06
	 * @param extMap
	 * @return
	 */
	public RestResult<Map<String, Object>> toOpExt(Map<String, Object> extMap)
	{
		Map<String, Object> map = new HashMap<>();
		if(Util.blank.isNotBlank(extMap))
		{
			map.putAll(extMap);
		}
		return RestResult.ok(map);
	}
	
	/**
	 * 操作返回数据.
	 * @author liyuci
	 * @date 2022-03-15 15:45:12
	 * @param fieldNameAndDictValueMap
	 * @param extMap
	 * @return
	 */
	public RestResult<Map<String, Object>> toOpExt(Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		// 获取相关的数据字典信息
		Map<String, Object> map = new HashMap<>();
		if(Util.blank.isNotBlank(fieldNameAndDictValueMap))
		{
			map = getFieldNameListAndListDictVoMap(fieldNameAndDictValueMap);
		}
		if(Util.blank.isNotBlank(extMap))
		{
			map.putAll(extMap);
		}
		return RestResult.ok(map);
	}
	
	/**
	 * 返回树形信息.
	 * @author liyuci
	 * @date 2022-03-04 09:09:47
	 * @param treeList
	 * @return
	 */
	@SuppressWarnings({"rawtypes", "unchecked"})
	public RestResult<Map<String, Object>> toTree(List treeList)
	{
		Map<String, Object> map = new HashMap<>();
		// 如果为空就给出默认的跟节点信息
		if(treeList == null)
		{
			treeList = new ArrayList<>();
		}
		if(Util.blank.isBlank(treeList))
		{
			treeList.add(ZtreeEntity.getRoot("数据不存在，请创建新数据."));
		}
		map.put("ztreeList", treeList);
		return RestResult.ok(map);
	}

	/**
	 * 获取列表对应的数据字典和扩展信息封装成Map.
	 * @author liyuci
	 * @date 2022-03-10 12:44:07
	 * @param list
	 * @param fieldNameAndDictValueMap
	 * @param extMap
	 * @return
	 */
	public Map<String, Object> getListMap(List<?> list, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = new HashMap<>();
		map.put("tableList", list);
		Class<?> clazz = null;
		if(Util.blank.isNotBlank(list))
		{
			clazz = list.get(0).getClass();
		}
		else
		{
			// 通过反射实例化默认对象
			clazz = getEntityClass(null, null, false);
		}
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(null, clazz, true, fieldNameAndDictValueMap, extMap);
		if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			map.putAll(fieldNameAndListDictVoMap);
		}
		return map;
	}



	/**
	 * 增改查操作对应的数据字典和扩展信息封装成Map.
	 * 
	 * @author liyuci
	 * @date 2022-03-03 13:43:12
	 * @param entity
	 * @param readOnly
	 * @param fieldNameAndDictValueMap
	 * @param extMap
	 * @return
	 */
	private Map<String, Object> getAddEditShowMap(Object entity, boolean readOnly,
			Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = new HashMap<>();
		map.put("readOnly", readOnly);
		Class<?> clazz = getTargetClass(entity);
		if (Util.blank.isNotBlank(entity))
		{
			clazz = entity.getClass();
			if (entity instanceof Collection && Util.blank.isNotBlank(entity)
					&& Util.blank.isNotBlank((Collection<?>) entity) && ((Collection<?>) entity).size() > 0)
			{
				List<?> list = new ArrayList<>((Collection<?>) entity);
				clazz = getTargetClass(list.get(0));
				map.put("tableList", list);
			}
			else
			{
				map.put("entity", entity);
			}
		}
		else
		{
			try
			{
				Object obj = clazz.newInstance();
				map.put("entity", obj);
			}
			catch (InstantiationException | IllegalAccessException e)
			{
				e.printStackTrace();
			}
		}
		// 获取相关的数据字典和扩展数据信息
		Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(null, clazz, true,
				fieldNameAndDictValueMap, extMap);
		if (Util.blank.isNotBlank(fieldNameAndListDictVoMap))
		{
			map.putAll(fieldNameAndListDictVoMap);
		}
		return map;
	}
	
	/**
	 * 获取类或者代理类的Class
	 * @author leiyunhong
	 * @date 2022-03-17 18:05:14
	 * @param entity
	 */
	public Class<?> getTargetClass(Object entity)
	{
		Class<?> clazz = null;
		if (Util.blank.isBlank(entity))
		{
			// 通过反射实例化默认对象
			clazz = getEntityClass(null, null, false);
		}
        else
        {
            if (entity instanceof HibernateProxy)
            {
                clazz = ((HibernateProxy) entity).getHibernateLazyInitializer().getImplementation().getClass();
            }
            else
            {
                clazz = entity.getClass();
            }
        }
		return clazz;
	}

	/**
	 * 其它操作对应的数据字典和扩展信息封装成Map.
	 * 
	 * @author liyuci
	 * @date 2022-03-04 08:48:32
	 * @param entity
	 * @param withoutDict
	 * @param fieldNameAndDictValueMap
	 * @param extMap
	 * @return
	 */
	private Map<String, Object> getOpMap(Object entity, boolean withoutDict,
			Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = new HashMap<>();
		Class<?> clazz = null;
		if (Util.blank.isNotBlank(entity))
		{
			clazz = entity.getClass();
			if (entity instanceof Collection && Util.blank.isNotBlank(entity)
					&& Util.blank.isNotBlank((Collection<?>) entity) && ((Collection<?>) entity).size() > 0)
			{
				List<?> list = new ArrayList<>((Collection<?>) entity);
				clazz = list.get(0).getClass();
				map.put("tableList", list);
			}
			else
			{
				map.put("entity", entity);
			}
		}
		else
		{
			// 通过反射实例化默认对象
			clazz = getEntityClass(null, null, false);
			try
			{
				Object obj = clazz.newInstance();
				map.put("entity", obj);
			}
			catch (InstantiationException | IllegalAccessException e)
			{
				e.printStackTrace();
			}
		}
		// 需要设置数据字典
		if (!withoutDict)
		{
			// 获取相关的数据字典和扩展数据信息
			Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(null, clazz, true,
					fieldNameAndDictValueMap, extMap);
			if (Util.blank.isNotBlank(fieldNameAndListDictVoMap))
			{
				map.putAll(fieldNameAndListDictVoMap);
			}
		}
		// 不需要数据字典
		else
		{
			if (Util.blank.isNotBlank(extMap))
			{
				map.putAll(extMap);
			}
		}
		return map;
	}

	/**
	 * 获取相关的扩展数据信息.
	 * 
	 * @author liyuci
	 * @date 2022-03-02 16:33:29
	 * @param page
	 * @param entityClass
	 * @param isTargetClass
	 * @param fieldNameAndDictValueMap
	 * @return key：字段名称+List，value：数据字典列表，需要转换成Object（还包括了相关的扩展信息）
	 */
	private Map<String, Object> getFieldNameListAndListDictVoMap(Page<?> page, Class<?> entityClass,
			boolean isTargetClass, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
	{
		Map<String, Object> map = new HashMap<>();
		// 1、获取对象类型信息
		Class<?> entityClazz = getEntityClass(page, entityClass, isTargetClass);
		// 2、获取对象类型中的数据字典注解信息
		Map<String, String> fieldNameAndDictValueMapForClazz = getFieldNameAndDictValueMap(entityClazz);
		if (Util.blank.isNotBlank(fieldNameAndDictValueMap))
		{
			fieldNameAndDictValueMapForClazz.putAll(fieldNameAndDictValueMap);
		}
		// 3、获取相关的数据字典信息
		map = getFieldNameListAndListDictVoMap(fieldNameAndDictValueMapForClazz);
		if (Util.blank.isNotBlank(extMap))
		{
			map.putAll(extMap);
		}
		return map;
	}

	/**
	 * 获取数据对应的泛型信息.
	 * 
	 * @author liyuci
	 * @date 2022-03-02 14:26:29
	 * @param page
	 * @param entityClass
	 * @param isTargetClass
	 * @return
	 */
	private Class<?> getEntityClass(Page<?> page, Class<?> entityClass, boolean isTargetClass)
	{
		Class<?> result = null;
		// 1、当前是否有传入类型信息（展示的对象不一定是当前Controll的泛型类型信息，有可能是VO或者其它不存在数据库的实体对象）
		if (Util.blank.isNotBlank(entityClass) && isTargetClass)
		{
			result = entityClass;
		}
		// 2、不存在时，获取page对象中的包含的列表泛型信息是否存在
		else if (Util.blank.isNotBlank(page) && Util.blank.isNotBlank(page.getContent()))
		{
			Object obj = page.getContent().get(0);
			result = obj.getClass();
		}
		// 3、不存在时，获取当前的Controll泛型类型
		else
		{
			ParameterizedType parametclass = (ParameterizedType) this.getClass().getGenericSuperclass();
			Type[] actualTypeArguments = parametclass.getActualTypeArguments();
			result = (Class<?>) actualTypeArguments[0];
		}
		return result;
	}

	/**
	 * 获取相关的数据字典信息.
	 * 
	 * @author liyuci
	 * @date 2022-03-02 14:40:58
	 * @param entityClass
	 * @return key：字段名称，value：数据字典的value值
	 */
	private Map<String, String> getFieldNameAndDictValueMap(Class<?> entityClass)
	{
		Map<String, String> map = new HashMap<>();
		if (Util.blank.isNotBlank(entityClass))
		{
			// 获取所有字段信息
			Field[] arrField = entityClass.getDeclaredFields();
			for (Field field : arrField)
			{
				// 判断是否包含有数据字典注解
				if (field.getAnnotation(Dict.class) != null)
				{
					map.put(field.getName(), field.getAnnotation(Dict.class).value());
				}
			}
		}
		return map;
	}

	/**
	 * 获取字段名称与数据字典列表的对应信息.
	 * 
	 * @author liyuci
	 * @date 2022-03-02 15:01:50
	 * @param fieldNameAndDictValueMap
	 * @return key：字段名称+List，value：数据字典列表，需要转换成Object
	 */
	private Map<String, Object> getFieldNameListAndListDictVoMap(Map<String, String> fieldNameAndDictValueMap)
	{
		Map<String, Object> map = new HashMap<>();
		if (Util.blank.isNotBlank(fieldNameAndDictValueMap))
		{
			// 1、获取所有的数据字典编码信息
			Collection<String> values = fieldNameAndDictValueMap.values();
			if (Util.blank.isNotBlank(values))
			{
				// 2、将Collection转换为Set去除重复的数据信息
				HashSet<String> valueSet = new HashSet<>(values);
				// 3、获取所有的相关的数据字典信息
				Map<String, List<Dictionary>> valueAndListDictVoMap = getValueAndListDictVoMap(valueSet);
				// 4、将数据转换为以“字段名称”作为key的Map信息
				List<Dictionary> listDictVo = null;
				for (Map.Entry<String, String> fieldNameAndDictValue : fieldNameAndDictValueMap.entrySet())
				{
					if (valueAndListDictVoMap.containsKey(fieldNameAndDictValue.getValue()))
					{
						listDictVo = valueAndListDictVoMap.get(fieldNameAndDictValue.getValue());
					}
					else
					{
						listDictVo = new ArrayList<>();
					}
					map.put(fieldNameAndDictValue.getKey() + "List", listDictVo);
				}
			}
		}
		return map;
	}

	/**
	 * 获取所有的相关的数据字典信息.
	 * 
	 * @author liyuci
	 * @date 2022-03-03 08:17:13
	 * @param valueSet
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private Map<String, List<Dictionary>> getValueAndListDictVoMap(Set<String> valueSet)
	{
		List<String> values = new ArrayList<>();
		Map<String, List<Dictionary>> map = new HashMap<>();
		// 1、先从Redis中进行查找，并整理出不存在的数据字典value
		for (String value : valueSet)
		{
			List<Object> objs = redisUtil.lGet(Constant.dictionary.REDIS_DICTIONARY_INDEX + value, 0, -1);//
			if (CollectionUtil.isNotEmpty(objs))
			{
				map.put(value, (List<Dictionary>) objs.get(0));
			}
			else
			{
				values.add(value);
			}

		}
		// 2、批量获取不存在的数据字典信息
		if (ObjectUtil.isNotEmpty(values))
		{
			List<Dictionary> dictionarieList = this.dictionaryService.getMapByValues(values);
			Map<String, List<Dictionary>> dicMap = dictionarieList.stream()
					.collect(Collectors.groupingBy(Dictionary::getValue));
			for (Map.Entry<String, List<Dictionary>> entry : dicMap.entrySet())
			{
				List<Dictionary> list = new ArrayList<>(entry.getValue());
				map.put(entry.getKey(), list);
			}
		}
		return map;
	}

}
