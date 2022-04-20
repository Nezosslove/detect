package com.gdctjt.backstage.core.commandLinerunner.init;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.gdctjt.core.utils.Util;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.gdctjt.backstage.sys.bs.dictionary.Dictionary;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
import com.gdctjt.backstage.sys.bs.menu.IMenuService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
import com.gdctjt.redis.util.RedisUtil;

/**
 * 数据字典初始化
 * 
 * @author chenguang
 *         </p>
 * @date 2021年2月6日上午11:04:58
 *       </p>
 */
@Component
public class DictionaryResourceInit
{
	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	@Lazy
	private IDictionaryService dictionaryService;
	@Autowired
	@Lazy
	private IMenuService menuService;

	/**
	 * 存储数据字典数据
	 * 
	 * @author chenguang
	 * @date 2020年9月22日下午8:54:49
	 * @return
	 */
	public boolean storeDictionary()
	{
		try
		{
			List<String> dictionaryValueList = dictionaryService.findAllDistinctValue(); // 数据节点的value
			List<Dictionary> dictionaryIndexList = dictionaryService.findAllIndex(); // 目录节点的id
			for (String value : dictionaryValueList)
			{
				List<Dictionary> dictionaryList = dictionaryService.listByValue(value);
				Map<String, Object> objectMap = new HashMap<String, Object>();
				for (Dictionary dictionary : dictionaryList)
				{
					DictionaryData dictionaryData = new DictionaryData();
					BeanUtils.copyProperties(dictionary, dictionaryData);
					objectMap.put(dictionary.getId() + "_" + value, dictionaryData);
				}
				if (!objectMap.isEmpty())
				{// 存储数据节点内容至redis
					redisUtil.hmset(Constant.dictionary.REDIS_DICTIONARY_RESOURCES + value, objectMap);
				}
			}
			for (Dictionary dictionary : dictionaryIndexList)
			{
				List<String> dictionaryList = dictionaryService
						.findAllDistinctValueByParentIdsContaining(dictionary.getId());
				List<Object> list = new ArrayList<Object>();
				for (String value : dictionaryList)
				{// 存储目录节点数据至redis
					list.add(value);
				}
				redisUtil.del(Constant.dictionary.REDIS_DICTIONARY_INDEX + dictionary.getValue());
				redisUtil.lSet(Constant.dictionary.REDIS_DICTIONARY_INDEX + dictionary.getValue(), list);
			}
			return true;
		}
		catch (Exception e)
		{
			return false;
		}
	}

	/**
	 * 刷新数据字典信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年9月23日上午8:52:52
	 *       </p>
	 * @param dictionary
	 * </p>
	 */
	public void updateDictionary(Dictionary dictionary)
	{
		if (dictionary.getEffectiveFlag().equals(Constant.operate.YES))
		{// 数据有效则添加
			DictionaryData dictionaryData = new DictionaryData();
			BeanUtils.copyProperties(dictionary, dictionaryData);
			redisUtil.hset(Constant.dictionary.REDIS_DICTIONARY_RESOURCES + dictionary.getValue(),
					dictionary.getId() + "_" + dictionary.getValue(), dictionaryData);
		}
		else
		{// 数据无效则删除
			redisUtil.hdel(Constant.dictionary.REDIS_DICTIONARY_RESOURCES + dictionary.getValue(),
					dictionary.getId() + "_" + dictionary.getValue());
		}
	}

	/**
	 * 存储公共模块url数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月2日下午4:24:31
	 *       </p>
	 */
	public void storePublicResources()
	{
		List<Dictionary> listDictionary = dictionaryService.listByValue(Constant.authority.PUBLIC_RESOURCES);
		List<Object> publicPrefixUri = new ArrayList<Object>();
		for (Dictionary dictionary : listDictionary)
		{
			publicPrefixUri.add(dictionary.getDisplayValue());
		}
		redisUtil.del(Constant.authority.PUBLIC_RESOURCES);
		redisUtil.lSet(Constant.authority.PUBLIC_RESOURCES, publicPrefixUri);
	}

	/**
	 * 存储刷新无需登入访问url数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月2日下午4:24:31
	 *       </p>
	 */
	public void storePermitAllResources()
	{
		List<Dictionary> listDictionary = dictionaryService.listByValue(Constant.authority.PERMIT_ALL_URL);
		List<Object> permitAllUri = new ArrayList<Object>();
		for (Dictionary dictionary : listDictionary)
		{
			permitAllUri.add(dictionary.getDisplayValue());
		}
		redisUtil.del(Constant.authority.PERMIT_ALL_URL);
		redisUtil.lSet(Constant.authority.PERMIT_ALL_URL, permitAllUri);
	}

	/**
	 * 刷新公共模块url数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月2日下午3:25:37
	 *       </p>
	 * </p>
	 */
	public void refreshPublicPrefixUri()
	{
		List<Object> publicPrefixUri = new ArrayList<Object>();
		List<Dictionary> listDictionary = dictionaryService.listByValue(Constant.authority.PUBLIC_RESOURCES);
		for (Dictionary dictionary : listDictionary)
		{
			publicPrefixUri.add(dictionary.getDisplayValue());
		}
		redisUtil.del(Constant.authority.PUBLIC_RESOURCES);
		redisUtil.lSet(Constant.authority.PUBLIC_RESOURCES, publicPrefixUri);
	}

	/**
	 * 刷新无需登入访问url数据
	 * 
	 * @author durenniu
	 * @date 2021-11-25 16:12:49
	 */
	public void refreshPermitAllResources()
	{
		List<Object> permitAllUri = new ArrayList<Object>();
		List<Dictionary> listDictionary = dictionaryService.listByValue(Constant.authority.PERMIT_ALL_URL);
		for (Dictionary dictionary : listDictionary)
		{
			permitAllUri.add(dictionary.getDisplayValue());
		}
		redisUtil.del(Constant.authority.PERMIT_ALL_URL);
		redisUtil.lSet(Constant.authority.PERMIT_ALL_URL, permitAllUri);
	}

	/**
	 * 存储操作按钮
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月30日下午2:00:37
	 *       </p>
	 * @throws Exception
	 * </p>
	 */
	public void storePermitBtn() throws Exception
	{
		List<Dictionary> listOperateBtns = dictionaryService.listByValue(Constant.authority.TYPE_OPERATEBTN);
		List<String> dictionaryList = dictionaryService
				.findAllDistinctValueByParentIdsContaining(listOperateBtns.get(0).getId());
		List<Object> listObjectOperateBtns = new ArrayList<Object>();
		for (String value : dictionaryList)
		{
			List<Dictionary> list = dictionaryService.listByValue(value);
			listObjectOperateBtns.addAll(list.stream().map(dictionary ->
			{
				DictionaryData dictionaryData = new DictionaryData();
				BeanUtils.copyProperties(dictionary, dictionaryData);
				return dictionaryData;
			}).collect(Collectors.toList()));
		}
		redisUtil.del(Constant.authority.TYPE_OPERATEBTN);
		redisUtil.lSet(Constant.authority.TYPE_OPERATEBTN, listObjectOperateBtns);
	}

	/**
	 * 刷新操作按钮
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月2日下午3:20:53
	 *       </p>
	 * @throws Exception
	 * </p>
	 */
	public void refreshPermitBtn() throws Exception
	{
		List<Dictionary> listOperateBtns = dictionaryService.listByValue(Constant.authority.TYPE_OPERATEBTN);
		List<String> dictionaryList = dictionaryService
				.findAllDistinctValueByParentIdsContaining(listOperateBtns.get(0).getId());
		List<Object> listObjectOperateBtns = new ArrayList<Object>();
		for (String value : dictionaryList)
		{
			List<Dictionary> list = dictionaryService.listByValue(value);
			listObjectOperateBtns.addAll(list.stream().map(dictionary ->
			{
				DictionaryData dictionaryData = new DictionaryData();
				BeanUtils.copyProperties(dictionary, dictionaryData);
				return dictionaryData;
			}).collect(Collectors.toList()));
		}
		redisUtil.del(Constant.authority.TYPE_OPERATEBTN);
		redisUtil.lSet(Constant.authority.TYPE_OPERATEBTN, listObjectOperateBtns);
	}

	/**
	 * 刷新数据字典目录节点信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月2日下午3:42:58
	 *       </p>
	 * @param dictionary
	 * </p>
	 */
	public void refreshDictionaryIndex(Dictionary dictionary)
	{
		List<Dictionary> dictionaryIndexList = dictionaryService.findAllIndex(); // 目录节点的id
		for (Dictionary dictionaryIndex : dictionaryIndexList)
		{
			if (dictionary.getParentIds().indexOf(dictionaryIndex.getId()) != -1)
			{
				List<String> dictionaryList = dictionaryService
						.findAllDistinctValueByParentIdsContaining(dictionaryIndex.getId());
				List<Object> list = new ArrayList<Object>();
				for (String value : dictionaryList)
				{
					list.add(value);
				}
				redisUtil.del(Constant.dictionary.REDIS_DICTIONARY_INDEX + dictionaryIndex.getValue());
				redisUtil.lSet(Constant.dictionary.REDIS_DICTIONARY_INDEX + dictionaryIndex.getValue(), list);
			}
		}
	}

	/**
	 * 删除redis的数据字典
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年9月23日上午9:28:05
	 *       </p>
	 * @param idList
	 * </p>
	 */
	public void deleteDictionary(List<String> idList)
	{
		Map<String, List<Dictionary>> map = dictionaryService.findByIdsIncludingDel(idList); // 数据内容节点的map
		map.forEach((k, v) ->
		{
			if (k.equals("0"))
			{ // 数据内容节点
				Map<String, List<Dictionary>> contentMap = v.stream()
						.collect(Collectors.groupingBy(Dictionary::getValue, Collectors.toList()));
				contentMap.entrySet().stream().forEach(e ->
				{
					String value = e.getKey();
					List<String> ids = e.getValue().stream()
							.collect(Collectors.mapping(Dictionary::getId, Collectors.toList()));
					ids = ids.stream().map(id ->
					{
						return id + "_" + value;
					}).collect(Collectors.toList());
					redisUtil.hdel(Constant.dictionary.REDIS_DICTIONARY_RESOURCES + value, ids.toArray());
					if (e.getValue().get(0).getParentIds()
							.indexOf(Constant.dictionary.DATABASE_DICTIONARY_OPERATEBTN_ID) != -1)
					{ // 删除的是按钮 需要处理menu表 还需要处理permission表(涉及权限，异步处理)
						try
						{
							//增加过滤，若为空将匹配所以数据导致误删
							menuService.clearBtn(e.getValue().stream().filter(d -> Util.blank.isNotBlank(d.getDisplayValue())).map(Dictionary::getDisplayValue)
									.collect(Collectors.toList()));
							this.refreshPermitBtn();
						}
						catch (Exception e1)
						{
							e1.printStackTrace();
						}
					}
					else if (e.getValue().get(0).getValue().equals(Constant.authority.PUBLIC_RESOURCES))
					{ // 删除的是公共模块数据
						try
						{
							this.refreshPublicPrefixUri();
						}
						catch (Exception e1)
						{
							e1.printStackTrace();
						}
					}
				});
			}
			else if (k.equals("1"))
			{ // 数据目录节点
				v.forEach(d ->
				{
					redisUtil.del(Constant.dictionary.REDIS_DICTIONARY_INDEX + d.getValue());
				});
			}
		});

	}

	/**
	 * 刷新数据字典数据(通常在拖拽排序后对整个编码值对应的字典数据进行刷新)
	 * 
	 * @author chenguang
	 * @date 2021年8月3日下午1:49:15
	 * @param value
	 */
	@Async
	public void refreshDictionaryByValue(String value)
	{
		List<Dictionary> list = dictionaryService.findAllByValue(value);
		for (Dictionary dictionary : list)
		{
			DictionaryData dictionaryData = new DictionaryData();
			BeanUtils.copyProperties(dictionary, dictionaryData);
			redisUtil.hset(Constant.dictionary.REDIS_DICTIONARY_RESOURCES + dictionaryData.getValue(),
					dictionaryData.getId() + "_" + dictionaryData.getValue(), dictionaryData);
		}
	}

}
