package com.gdctjt.core.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * 通用service方法
 * @author chenguang
 * @date 2019-06-23 11:28:36
 */
public interface IService<T> {
	/**
	 * 获取泛型的class.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:29:42 </p>
	 * @return </p>
	 */
	Class<? super T> getClazz();

	/**
	 * 根据id软删除对象.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:29:54 </p>
	 * @param id
	 * @return </p>
	 */
	boolean remove(String id);

	/**
	 * 软删除对象.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:30:06 </p>
	 * @param t
	 * @return </p>
	 */
	boolean remove(T t);

	/**
	 * 根据ids软删除对象.
	 * @author chenguang
	 * @date 2020年9月13日下午5:37:07
	 * @param ids
	 * @return
	 */
	boolean removeByIds(List<String> ids);

	/**
	 * 根据ids软删除对象.
	 * @author chenguang
	 * @date 2020年9月13日下午5:37:07
	 * @param ids
	 * @return
	 */
	boolean removeByIds(String ids);

	/**
	 * 根据id硬删除对象.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:31:01 </p>
	 * @param id </p>
	 */
	void removeForHard(String id);

	/**
	 * 硬删除对象.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:31:11 </p>
	 * @param t </p>
	 */
	void removeForHard(T t);

	/**
	 * 根据id查找对象.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:31:19 </p>
	 * @param id
	 * @return </p>
	 */
	T getOne(String id);

	/**
	 * 分页信息列表.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:31:48 </p>
	 * @param pageable
	 * @return </p>
	 */
	Page<T> list(Pageable pageable);

	/**
	 * list信息列表.
	 * @author chenguang </p>
	 * @date 2019-06-23 11:31:58 </p>
	 * @return </p>
	 */
	List<T> list();

	/**
	 * 根据软删除表示查询数据
	 * @author chenguang
	 * @date 2021年7月13日上午10:47:02
	 * @param delFlag
	 * @return
	 */
	List<T> listByDelFlag(String delFlag);

	/**
	 * 更新或保存对象.
	 * @author chenguang </p>
	 * @date 2019-08-13 08:21:01 </p>
	 * @param t
	 * @return </p>
	 */
	T saveOrUpdate(T t);

	/**
	 * 获取下一个排序值.
	 * @author chenguang </p>
	 * @date 2019-08-13 08:22:41 </p>
	 * @return </p>
	 */
	Long nextSortOrder();
	/**
	 * 根据parentId获取下一个排序值.
	 * @author liyuci
	 * @date 2018-05-04 17:09:32
	 * @param parentId
	 * @return
	 */
	Long nextSortOrderByParentId(String targetId);

	/**
	 * 获取所有子节点的id信息列表.
	 * @author liyuci </p>
	 * @date 2018-05-10 08:56:06 </p>
	 * @param parentId
	 * @return </p>
	 */
	List<String> getIdsByParentId(String parentId);

	/**
	 * 对节点信息进行重新排序(以传入的list顺序为准).
	 * @author liyuci
	 * @date 2018-05-10 14:00:58
	 * @param listIds
	 */
	void reUpdateSortOrder(List<String> listMovedIds);

	/**
	 * 批量执行jpql.
	 * @author liyuci
	 * @date 2018-05-11 08:49:10
	 * @param listJpql
	 */
	void batchJpql(List<String> listJpql);

	/**
	 * 根据parentId获取所有的子节点信息.
	 * @author liyuci
	 * @date 2018-05-11 09:38:50
	 * @param parentId
	 * @return
	 */
	List<T> listSub(String parentId);

	/**
	 * 批量更新.
	 * @author liyuci
	 * @date 2018-04-27 14:12:37
	 * @param list
	 */
	void batchUpdate(List<T> list);

	/**
	 * 批量插入.
	 * @author liyuci
	 * @date 2018-04-27 14:12:26
	 * @param list
	 */
	void batchInsert(List<T> list);

	/**
	 * 模糊查询
	 * @author durenniu
	 * @date 2021-11-25 17:13:45
	 * @param search
	 * @param pageable
	 * @param condition
	 * @param extraCondition
	 * @param extraConditionDateName
	 * @return
	 */
	Page<T> fuzzySearch(String search, Pageable pageable, String condition, String extraCondition,
			String extraConditionDateName);

	/**
	 * 根据parentId获取所有的子节点id信息[多层次下级节点id信息].
	 * @author liyuci
	 * @date 2019-07-10 17:42:53
	 * @param parentId
	 * @param isIncludeCurrentIdFlag	是否包含当前节点.
	 * @return
	 */
	Set<String> getSubIds(String parentId, boolean isIncludeCurrentIdFlag);
	
	/**
	 * 校验字段唯一性
	 * @author houxiaohui
	 * @date 2021/8/5 9:53
	 * @param id id
	 * @param field 字段名称
	 * @param fieldValue 字段值
	 * @return boolean
	 */
	boolean validateUnique(String id, String field, String fieldValue);

	/**
	 * 模糊查询（不分页）
	 * @author durenniu
	 * @date 2022-02-23 14:33:05
	 * @param search
	 * @param condition
	 * @param extraCondition
	 * @param extraConditionDateName
	 * @param columnName 模糊搜索的字段名
	 * @return
	 */
	List<T> fuzzyQuerySearch(String search, String condition, String extraCondition, String extraConditionDateName, String orderBy, List<String> columnName);

	/**
	 * 更新或保存对象（就算字段为空也不忽略数值型字段信息）.
	 * @author liyuci
	 * @date 2022-03-20 14:41:32
	 * @param t
	 * @return
	 */
	T saveOrUpdateWithNumeric(T t);

	/**
	 * 获取当前节点的parentIds.
	 * @author liyuci
	 * @date 2018-04-26 16:09:12
	 * @param id
	 * @return
	 */
	String getParentIds(String id);

	/**
	 * 获取推荐信息
	 * @author zhangke
	 * @date 2022/5/10 10:58
	 * @param fieldName 推荐字段名称
	 * @param search 搜索值
	 * @return List<String>
	 */
	List<String> getRecommend(String fieldName, String search);

	/**
	 * 获取推荐信息
	 * @author zhangke
	 * @date 2022/5/10 10:58
	 * @param fieldNames 推荐字段名称
	 * @param search 搜索值
	 * @return List<String>
	 */
	List<String> getRecommend(List<String> fieldNames, String search);

	/**
	 * 获取前缀相同的所有字段列表（用于实现模板模式，子类需覆盖）
	 * @author houxiaohui
	 * @date 2022/6/16 9:19
	 * @param fieldName	字段名
	 * @return java.util.List<java.lang.String>
	 */
	List<String> generateFieldNameList(String fieldName);

	/**
	 * 获取指定表的前缀相同字段的值集合（模板模式）
	 * @author houxiaohui
	 * @date 2022/6/16 9:21
	 * @param fieldName	字段名
	 * @param search	待查询词
	 * @return java.util.List<java.lang.String>
	 */
	List<String> recommendList(String fieldName, String search);

	/**
	 * 自动推荐入口(模板)
	 * @author houxiaohui
	 * @date 2022/6/16 13:43
	 * @param fieldName	字段名
	 * @param search	待查询词
	 * @return java.util.List<java.lang.String>
	 */
	List<String> recommend(String fieldName, String search);

	/**
	 * 各个业务表检查是否为特殊处理的前缀字段（有需特殊处理的前缀字段,子类要覆盖）
	 * @author houxiaohui
	 * @date 2022/6/16 13:43
	 * @param fieldName 字段名
	 * @return boolean
	 */
	boolean checkFieldName(String fieldName);
}
