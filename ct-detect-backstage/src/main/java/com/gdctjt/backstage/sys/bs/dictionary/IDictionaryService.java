package com.gdctjt.backstage.sys.bs.dictionary;

import java.util.List;
import java.util.Map;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * 数据字典Service接口.
 * @author liyuci
 * @date 2018-04-17 16:21:52
 */
public interface IDictionaryService extends IBackService<Dictionary>
{
	/**
	 * 根据编码值查询出所有的数据字典信息.
	 * @author liyuci
	 * @date 2018-04-17 16:41:54
	 * @param value
	 * @return
	 */
	List<Dictionary> listByValue(String value);

	/**
	 * 获取数据字典信息
	 * @author chenguang
	 * @date 2020年9月12日下午8:05:21
	 * @return
	 */
	Map<String, Object> getTree();

	/**
	 * 根据编码值获取数据字典信息
	 * @param code
	 * @return
	 */
	List<Dictionary> findAllByValue(String code);

	/**
	 * 根据编码值获取数据字典信息
	 * @param code
	 * @return
	 */
	List<Dictionary> findAllByValueOrderByDisplayNameAsc(String value);

	/**
	 * 根据父id进行查询所有子节点的数量.
	 * @author liyuci
	 * @date 2018-04-28 10:55:56
	 * @param parentId
	 * @return
	 */
	int getCountByParentId(String parentId);


	/**
	 * 根据编码值获取数据字典树
	 * @return
	 * @author chenxiang
	 * @date 2018年12月26日 下午2:22:59
	 */
	List<ZtreeEntity> getTreeByValue(String value);

	/**
	 * 根据显示名称获取对于的字典信息.
	 * @author yekuncai
	 * @date 2019-02-01 09:49:38
	 * @param displayName
	 * @return
	 */
	List<Dictionary> getByDisplayName(String displayName);

	/**
	 * 根据编码值及是否包含本身获取数据字典的一部分树结构.
	 * @author yekuncai
	 * @date 2019-04-11 16:53:31
	 * @param value
	 * @param isContainItself
	 * @return
	 */
	List<ZtreeEntity> getPartTree(String value, boolean isContainItself);

	/**
	 * 查询所有的数据字典的内容节点的value值
	 * @author chenguang
	 * @date 2020年9月22日下午9:01:08
	 * @return
	 */
	List<String> findAllDistinctValue();

	/**
	 * 根据id列表查询所有的数据字典(不排除delFlag为0的)
	 * @author chenguang </p>
	 * @date 2020年9月23日上午9:35:51</p>
	 * @param idList
	 * @return</p>
	 */
	Map<String, List<Dictionary>> findByIdsIncludingDel(List<String> idList);

	/**
	 * 查询所有目录结构节点
	 * @author chenguang </p>
	 * @date 2020年11月23日下午3:12:57</p>
	 * @return</p>
	 */
	List<Dictionary> findAllIndex();

	/**
	 * 查询目录节点下的所有内容节点下的value值
	 * @author chenguang </p>
	 * @date 2020年11月23日下午3:29:31</p>
	 * @param id
	 * @return</p>
	 */
	List<String> findAllDistinctValueByParentIdsContaining(String id);

	/**
	 * 根据父id查询所有的子节点(数据内容节点)
	 * @author chenguang </p>
	 * @date 2020年11月24日上午9:58:23</p>
	 * @param id
	 * @return</p>
	 */
	List<Dictionary> findByParentIdsContainingAndTypeNot(String id);

	/**
	 * 保存或更新数据字典信息
	 * @author chenguang </p>
	 * @date 2020年12月3日下午1:44:49</p>
	 * @param dictionary</p>
	 */
	Dictionary save(Dictionary dictionary) throws Exception;

	/**
	 * 删除数据字典信息
	 * @author chenguang </p>
	 * @date 2020年12月3日下午1:47:07</p>
	 * @param ids</p>
	 */
	void removeDictionary(String nodeType, List<String> ids);
	/**
	 * 验证目录节点名称唯一性
	 * @author chenguang </p>
	 * @date 2020年12月12日下午1:12:36</p>
	 * @param name
	 * @param id
	 * @return</p>
	 */
	boolean validateName(String name, String id);

	/**
	 * 验证目录节点编码唯一性
	 * @author chenguang </p>
	 * @date 2020年12月12日下午1:14:55</p>
	 * @param value
	 * @param id
	 * @return</p>
	 */
	boolean validateValue(String value, String id);

	/**
	 * 验证显示值唯一性
	 * @author chenguang </p>
	 * @date 2020年12月30日上午9:37:30</p>
	 * @param displayName
	 * @param value
	 * @param id
	 * @return</p>
	 */
	boolean validateDisplayName(String displayName, String value, String id);

	boolean validateDisplayValue(String displayValue, String value, String id);

	/**
	 * 拖拽操作后将数据重新刷新至redis中
	 * @author chenguang
	 * @date 2021年8月3日下午1:41:29
	 * @param sourceId
	 */
	void refreshDataToRedis(String sourceId);
	
	/**
	 * 根据value查询
	 * @author durenniu
	 * @date 2022-03-08 15:46:43
	 * @param values
	 * @return
	 */
	Map<String, List<Dictionary>> getMapByValues(List<String> values);

	/**
	 * 获取指定数据字典值的数据
	 * @author houxiaohui
	 * @date 2022/4/19 10:55
	 * @param value	查询数据字典值
	 * @param search	搜索词
	 * @param pageable	分页信息
	 * @return org.springframework.data.domain.Page<com.gdctjt.backstage.sys.bs.dictionary.Dictionary>
	 */
	Page<Dictionary> listJson(String value, String search, Pageable pageable);

	/**
	 * 根据value查询Map<displayValue,displayName>
	 * @author liuxuxin
	 * @date 2023-02-15 16:22:58
	 */
	Map<String,String> getMapByValue(String value);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月18日
	 * @param values
	 * @return
	 * @return List<Dictionary>
	 */
	List<Dictionary> findByValues(List<String> values);
}
