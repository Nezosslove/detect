package com.gdctjt.backstage.reviseconfig.fieldmetadata;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;
import java.util.Map;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 14:45:06
 */
public interface IFieldMetadataService extends IBackService<FieldMetadata>
{

	/**
	 * 获取所有的类型.字段名信息.
	 * @author liyuci
	 * @date 2022-03-17 16:36:49
	 * @return
	 */
	public List<String> listTypeFieldNameByTypes(List<String> listType);
	
	/**
	 * 获取字段名称信息.
	 * @author liyuci
	 * @date 2022-03-19 15:45:00
	 * @param clazzName
	 * @return
	 */
	public List<String> listFieldName(String type);
	
	/**
	 * 获取元数据信息列表.
	 * @author liyuci
	 * @date 2022-03-19 15:50:41
	 * @param type
	 */
	public List<FieldMetadata> listByType(String type);
	
	/**
	 * 获取所有类型相关的元数据信息.
	 * @author liyuci
	 * @date 2022-03-24 17:18:52
	 * @param listType
	 * @return
	 */
	public List<FieldMetadata> listByTypes(List<String> listType);
	
	/**
	 * 获取字段对应的默认值信息.
	 * @author liyuci
	 * @date 2022-03-19 09:13:13
	 * @param type
	 * @return
	 */
	public Map<String, String> getFieldNameAndDefaultValueMap(String type);
	
	/**
	 * 获取元数据信息列表.
	 * @author liyuci
	 * @date 2022-03-21 08:16:46
	 * @param type
	 * @param fieldName
	 * @return
	 */
	public List<FieldMetadata> listByTypeAndFieldName(String type, String fieldName);

	/**
	 * 根据业务类型/类名获取数据
	 * @author linjianhui
	 * @date 2022-06-21 11:53:43
	 * @param typeList 业务类型/类名
	 */
	public List<FieldMetadata> findByFieldKeyAndTypeIn(String fieldKey, List<String> typeList);

}
