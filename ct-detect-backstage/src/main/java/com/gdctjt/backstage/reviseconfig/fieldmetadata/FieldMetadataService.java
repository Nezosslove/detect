package com.gdctjt.backstage.reviseconfig.fieldmetadata;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 14:45:14
 */
@Service
public class FieldMetadataService extends BackService<FieldMetadata> implements IFieldMetadataService
{
	
	@Autowired
	private IFieldMetadataRepository fieldMetadataRepository;
	
	@Override
	public List<String> listTypeFieldNameByTypes(List<String> listType)
	{
		if(Util.blank.isNotBlank(listType))
		{
			return this.fieldMetadataRepository.listTypeFieldNameByTypes(listType, Constant.entity.YES);
		}
		return new ArrayList<String>();
	}
	
	@Override
	public List<String> listFieldName(String type)
	{
		return this.fieldMetadataRepository.listFieldName(type, Constant.entity.YES);
	}
	
	@Override
	public List<FieldMetadata> listByType(String type)
	{
		return this.fieldMetadataRepository.findByTypeAndDelFlagOrderBySortOrderAsc(type, Constant.entity.YES);
	}
	
	@Override
	public List<FieldMetadata> listByTypes(List<String> listType)
	{
		List<FieldMetadata> listFieldMetadata = new ArrayList<>();
		if(Util.blank.isNotBlank(listType))
		{
			listFieldMetadata = this.fieldMetadataRepository.findByTypeInAndDelFlagOrderByTypeAscSortOrderAsc(listType, Constant.entity.YES);
		}
		return listFieldMetadata;
	}

	@Override
	public Map<String, String> getFieldNameAndDefaultValueMap(String type)
	{
		Map<String, String> fieldNameAndDefaultValueMap = new HashMap<>();
		List<Map<String, Object>> listFieldNameAndValueMap = this.fieldMetadataRepository.getFieldNameAndDefaultValueMap(type, Constant.entity.YES);
		if(Util.blank.isNotBlank(listFieldNameAndValueMap))
		{
			for(Map<String, Object> fieldNameAndValueMap : listFieldNameAndValueMap)
			{
				if(fieldNameAndValueMap.containsKey("fieldName") && fieldNameAndValueMap.containsKey("defaultValue")
						&& Util.blank.isNotBlank(fieldNameAndValueMap.get("defaultValue")))
				{
					fieldNameAndDefaultValueMap.put(fieldNameAndValueMap.get("fieldName").toString(), fieldNameAndValueMap.get("defaultValue").toString());
				}
			}
		}
		return fieldNameAndDefaultValueMap;
	}

	@Override
	public List<FieldMetadata> listByTypeAndFieldName(String type, String fieldName)
	{
		return this.fieldMetadataRepository.findByTypeAndFieldNameAndDelFlagOrderBySortOrderAsc(type, fieldName, Constant.entity.YES);
	}

	@Override
	public List<FieldMetadata> findByFieldKeyAndTypeIn(String fieldKey, List<String> typeList)
	{
		return this.fieldMetadataRepository.findByDelFlagAndFieldKeyAndTypeIn(Constant.entity.YES, fieldKey, typeList);
	}

}
