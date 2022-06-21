package com.gdctjt.backstage.reviseconfig.fieldmetadata;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 15:27:55
 */
@Repository
public interface IFieldMetadataRepository extends IBaseRepository<FieldMetadata, String>
{

	/**
	 * 获取所有的类型.字段名信息.
	 * @author liyuci
	 * @date 2022-03-17 16:29:35
	 * @param delFlag
	 * @return
	 */
	@Query(value="select distinct typeFieldName from FieldMetadata where type in :listType and delFlag=:delFlag")
	List<String> listTypeFieldNameByTypes(@Param("listType") List<String> listType, @Param("delFlag") String delFlag);
	
	/**
	 * 获取字段名称信息.
	 * @author liyuci
	 * @date 2022-03-19 15:44:21
	 * @param type
	 * @param delFlag
	 * @return
	 */
	@Query(value="select distinct fieldName from FieldMetadata where type=:type and delFlag=:delFlag")
	List<String> listFieldName(@Param("type") String type, @Param("delFlag") String delFlag);
	
	/**
	 * 获取元数据信息列表.
	 * @author liyuci
	 * @date 2022-03-19 15:50:01
	 * @param type
	 * @param delFlag
	 * @return
	 */
	List<FieldMetadata> findByTypeAndDelFlagOrderBySortOrderAsc(String type, String delFlag);
	
	/**
	 * 获取所有类型相关的元数据信息.
	 * @author liyuci
	 * @date 2022-03-24 17:20:56
	 * @param listType
	 * @param delFlag
	 * @return
	 */
	List<FieldMetadata> findByTypeInAndDelFlagOrderByTypeAscSortOrderAsc(List<String> listType, String delFlag);
	
	/**
	 * 获取元数据信息列表.
	 * @author liyuci
	 * @date 2022-03-21 08:17:43
	 * @param type
	 * @param fieldName
	 * @param delFlag
	 * @return
	 */
	List<FieldMetadata> findByTypeAndFieldNameAndDelFlagOrderBySortOrderAsc(String type, String fieldName, String delFlag);
	
	/**
	 * 获取字段的默认值信息（可能会存在重复信息）.
	 * @author liyuci
	 * @date 2022-03-19 09:25:37
	 * @param type
	 * @param delFlag
	 * @return
	 */
	@Query(value="select new map(fieldName as fieldName, defaultValue as defaultValue) from FieldMetadata where type=:type and delFlag=:delFlag and defaultValue is not null")
	List<Map<String, Object>> getFieldNameAndDefaultValueMap(@Param("type") String type, @Param("delFlag") String delFlag);

	/**
	 * 根据业务类型/类名、字段标识Key获取数据
	 * @author linjianhui
	 * @date 2022-06-21 11:53:43
	 * @param typeList 业务类型/类名
	 */
	List<FieldMetadata> findByDelFlagAndFieldKeyAndTypeIn(String delFlag, String fieldKey, List<String> typeList);

}
