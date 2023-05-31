package com.gdctjt.backstage.sys.bs.dictionary;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gdctjt.core.repository.IBaseRepository;


/**
 * 数据字典Repository.
 * @author liyuci
 * @date 2018-04-17 16:22:15
 */
@Repository
public interface DictionaryRepository extends IBaseRepository<Dictionary, String>
{
	/**
	 * 根据编码值获取数据字典信息.
	 * @author liyuci
	 * @date 2018-04-20 10:47:56
	 * @param value
	 * @param delFlag
	 * @param effectiveFlag
	 * @return
	 */
	List<Dictionary> findByValueAndDelFlagAndEffectiveFlagOrderBySortOrderAsc(String value, String delFlag, String effectiveFlag);

	/**
	 * 获取所有数据字典信息.
	 * @author liyuci
	 * @date 2018-04-20 10:55:41
	 * @param delFlag
	 * @param effectiveFlag
	 * @return
	 */
	List<Dictionary> findByDelFlagAndEffectiveFlagOrderBySortOrderAsc(String delFlag, String effectiveFlag);

	/**
	 * 根据编码值取得分页的信息列表.
	 * @author chenguang
	 * @date 2020年9月13日下午4:42:56
	 * @param value
	 * @param delFlag
	 * @param pageable
	 * @return
	 */
	Page<Dictionary> findByValueAndDelFlagOrderBySortOrderAsc(String value, String delFlag, Pageable pageable);

	/**
	 * 根据父id进行查询所有子节点的数量.
	 * @author liyuci
	 * @date 2018-04-28 11:02:55
	 * @param parentId
	 * @param delFlag
	 * @return
	 */
	@Query("select count(*) from Dictionary where parentId=:parentId and delFlag=:delFlag")
	int getCountByParentId(@Param("parentId") String parentId, @Param("delFlag") String delFlag);

	/**
	 * 根据显示名称获取对于的字典信息.
	 * @author yekuncai
	 * @date 2019-02-01 09:51:14
	 * @param displayName
	 * @param delFlag
	 * @return
	 */
	Dictionary findByDisplayNameAndDelFlag(String displayName, String delFlag);

	/**
	 * 删除数据字典节点(目录结构节点)
	 * @author chenguang </p>
	 * @date 2019-08-14 08:14:18 </p>
	 * @param delFlag </p>
	 * @param id </p>
	 * @return </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Dictionary d set d.delFlag=0 where d.delFlag=:delFlag and (d.id=:id or d.parentIds like CONCAT('%',:id,'%'))")
	void removeByIdOrParentIdsContaining(@Param("delFlag")String delFlag, @Param("id")String id);

	/**
	 * 删除数据字典节点(数据内容节点)
	 * @author chenguang </p>
	 * @date 2019-08-14 08:29:56 </p>
	 * @param delFlag
	 * @param value </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Dictionary d set d.delFlag=0 where d.delFlag=:delFlag and d.value=:value")
	void removeByValue(@Param("delFlag")String delFlag, @Param("value")String value);

	/**
	 * 批量删除数据内容节点
	 * @author chenguang </p>
	 * @date 2019-08-14 09:02:10 </p>
	 * @param delFlag
	 * @param ids </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Dictionary d set d.delFlag=0 where d.delFlag=:delFlag and d.id in (:ids)")
	void removeByIdsIn(@Param("delFlag")String delFlag, @Param("ids")List<String> ids);

	/**
	 * 查询所有的数据字典的内容节点的value值
	 * @author chenguang
	 * @date 2020年9月22日下午9:01:08
	 * @return
	 */
	@Query(value="select distinct d.value from Dictionary d where d.delFlag=:delFlag and d.type=:type")
	List<String> findAllDistinctValue(@Param("delFlag")String delFlag, @Param("type")String type);

	List<Dictionary> findByIdIn(List<String> idList);

	List<Dictionary> findByDelFlagAndType(String delFlag, String type);

	@Query(value="select distinct d.value from Dictionary d where d.delFlag=:delFlag and d.type='0' and d.parentIds like CONCAT('%',:parentId,'%')")
	List<String> findAllDistinctValueByParentIdsContaining(@Param("delFlag")String delFlag, @Param("parentId")String parentId);

	List<Dictionary> findByDelFlagAndParentIdsContainingAndTypeNot(String delFlag, String parentId, String type);

	Integer countByNameAndDelFlag(String name, String yes);

	Integer countByNameAndIdNotAndDelFlag(String name, String id, String yes);

	Integer countByValueAndDelFlag(String value, String yes);

	Integer countByValueAndIdNotAndDelFlag(String value, String id, String yes);

	Boolean existsByDisplayNameAndValueAndDelFlag(String displayName, String value, String yes);

	Boolean existsByDisplayNameAndValueAndIdNotAndDelFlag(String displayName, String value, String id, String yes);

	Boolean existsByDisplayValueAndValueAndDelFlag(String displayValue, String value, String yes);

	Boolean existsByDisplayValueAndValueAndIdNotAndDelFlag(String displayValue, String value, String id, String yes);

	List<Dictionary> findByValueAndDelFlagOrderBySortOrderAsc(String value, String delFlag);

	@Query(value = "SELECT * FROM ct_sys_dictionary WHERE `value` = ?1 and del_flag = ?2 ORDER BY CONVERT(display_name USING GBK) ", nativeQuery = true)
	List<Dictionary> findByValueAndDelFlagOrderByDisplayNameAsc(String value, String delFlag);
	
	/**
	 * 查询
	 * @author durenniu
	 * @date 2022-03-08 15:48:36
	 * @param value
	 * @return
	 */
	List<Dictionary> findByValueInAndDelFlagOrderBySortOrderAsc(List<String> value, String delFlag);
}
