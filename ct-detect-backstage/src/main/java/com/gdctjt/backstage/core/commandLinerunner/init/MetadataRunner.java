package com.gdctjt.backstage.core.commandLinerunner.init;

import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.FieldMetadata;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.IFieldMetadataService;
import com.gdctjt.backstage.reviseconfig.tablemetadata.ITableMetadataService;
import com.gdctjt.backstage.reviseconfig.tablemetadata.TableMetadata;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import com.gdctjt.core.utils.Util;
import org.hibernate.metamodel.internal.MetamodelImpl;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.persistence.EntityManagerFactory;
import java.lang.reflect.Field;
import java.util.*;

/**
 * .
 * @author liyuci
 * @date 2022-03-17 11:39:13
 */
@Component
public class MetadataRunner
{
	// 是否开启元数据生成功能，默认为开启
	@Value("${gdctjt.metadata.enable:true}")
	private boolean isEnable;
	
	@Resource
	private EntityManagerFactory entityManagerFactory;
	@Resource
	private ITableMetadataService tableMetadataService;
	@Resource
	private IFieldMetadataService fieldMetadataService;

	public void run() throws Exception
	{
		// 1、是否开启元数据生成功能
		if(isEnable)
		{
			List<TableMetadata> listTableMetadata = new ArrayList<>();
        	List<FieldMetadata> listFieldMetadata = new ArrayList<>();
        	TableMetadata tableMetadata = null;
        	FieldMetadata fieldMetadata = null;
			// 2、获取所有的实体信息
			MetamodelImpl metaData = (MetamodelImpl)entityManagerFactory.getMetamodel();
			Map<String, EntityPersister> persisterMap  = metaData.entityPersisters();
	        for(Map.Entry<String,EntityPersister> entity : persisterMap.entrySet())
	        {
	        	Class<?> clazz = entity.getValue().getMappedClass();
	        	// 2.1、判断实体是否包含有@TableMetadataAnno注解，并封装业务类型元数据
	        	TableMetadataAnno tableMetadataAnno = clazz.getAnnotation(TableMetadataAnno.class);
	        	if(tableMetadataAnno != null)
	        	{
	        		tableMetadata = new TableMetadata();
	        		String code = tableMetadataAnno.code();
	        		String name = tableMetadataAnno.name();
	        		String type = clazz.getSimpleName();
	        		tableMetadata.setCode(code);
	        		tableMetadata.setName(name);
	        		tableMetadata.setType(type);
	        		tableMetadata.setAppName(BaseUtils.appContext.getAppName());
	        		listTableMetadata.add(tableMetadata);
	        		
	        		// 2.2、获取实体字段是否包含有@FieldMetadataAnno，并封装基础数据元数据
	        		Field[] declaredFields = clazz.getDeclaredFields();
	        		for(Field field : declaredFields)
	        		{
	        			FieldMetadataAnno fieldMetadataAnno = field.getAnnotation(FieldMetadataAnno.class);
	        			if(fieldMetadataAnno != null)
	        			{
	        				String[] keys = fieldMetadataAnno.keys();
	        				String[] values = fieldMetadataAnno.values();
	        				String defaultValue = null;
	        				if(Util.blank.isNotBlank(fieldMetadataAnno.defaultValue()))
	        				{
	        					defaultValue = fieldMetadataAnno.defaultValue();
	        				}
	        				if(Util.blank.isNotBlank(keys) && Util.blank.isNotBlank(values))
	        				{
	        					for(int i = 0; i < keys.length; i++)
	        					{
	        						fieldMetadata = new FieldMetadata();
	        						fieldMetadata.setType(type);
	        						fieldMetadata.setFieldName(field.getName());
	        						fieldMetadata.setTypeFieldName(type + "." + field.getName());
	        						fieldMetadata.setFieldKey(keys[i]);
	        						fieldMetadata.setSortOrder(i + 1L);
	        						fieldMetadata.setDefaultValue(defaultValue);
	        						if(i <= values.length - 1)
	        						{
	        							fieldMetadata.setFieldValue(values[i]);
	        						}
	        						listFieldMetadata.add(fieldMetadata);
	        					}
	        				}
	        			}
	        		}
	        	}
	        }

        	// 3、处理元数据信息
	        // 3.1、处理业务类型元数据
	        handleTableMetadatas(listTableMetadata);
	        // 3.2、处理基础数据元数据
	        handleFieldMetadatas(listFieldMetadata);
	        
	        // 4、将元数据信息刷到Redis中
			BaseUtils.reviseCache.handleAllMetadatasToCache(BaseUtils.appContext.getAppName());
		}
	}
	
	/**
	 * 处理业务类型元数据（有记录则不插入）.
	 * @author liyuci
	 * @date 2022-03-17 15:19:26
	 * @param listTableMetadata
	 */
	private void handleTableMetadatas(List<TableMetadata> listTableMetadata)
	{
		// 1、获取数据库中所有已存在的业务类型元数据的类型信息
		List<String> listType = this.tableMetadataService.listType(BaseUtils.appContext.getAppName());
		Set<String> existTypeSet = new HashSet<>();
		if(Util.blank.isNotBlank(listType))
		{
			existTypeSet.addAll(listType);
		}
		
		// 2、需要插入到数据库的业务类型元数据
		Set<String> insertTypeSet = new HashSet<>();
		for(TableMetadata tableMetadata : listTableMetadata)
		{
			insertTypeSet.add(tableMetadata.getType());
		}
		
		// 3、获取两个集合的差集
		insertTypeSet.removeAll(existTypeSet);
		
		List<TableMetadata> listInsertTableMetadata = new ArrayList<>();
		for(TableMetadata tableMetadata : listTableMetadata)
		{
			if(insertTypeSet.contains(tableMetadata.getType()))
			{
				listInsertTableMetadata.add(tableMetadata);
			}
		}
		
		// 4、批量插入
		if(Util.blank.isNotBlank(listInsertTableMetadata))
		{
			this.tableMetadataService.batchInsert(listInsertTableMetadata);
		}
	}
	
	/**
	 * 处理基础数据元数据（有记录则不插入）.
	 * @author liyuci
	 * @date 2022-03-17 15:19:17
	 * @param listFieldMetadata
	 */
	private void handleFieldMetadatas(List<FieldMetadata> listFieldMetadata)
	{
		if(Util.blank.isNotBlank(listFieldMetadata))
		{
			// 1、获取所有的业务类型/类名信息
			Set<String> typeSet = new HashSet<>();
			for(FieldMetadata fieldMetadata : listFieldMetadata)
			{
				if(Util.blank.isNotBlank(fieldMetadata.getType()))
				{
					typeSet.add(fieldMetadata.getType());
				}
			}
			
			if(Util.blank.isNotBlank(typeSet))
			{
				// 2、获取数据库中所有已存在的基础数据元数据的类型信息
				List<String> listTypeFieldName = this.fieldMetadataService.listTypeFieldNameByTypes(new ArrayList<String>(typeSet));
				Set<String> existTypeFieldNameSet = new HashSet<>();
				if(Util.blank.isNotBlank(listTypeFieldName))
				{
					existTypeFieldNameSet.addAll(listTypeFieldName);
				}
				
				// 3、需要插入到数据库的业务类型元数据
				Set<String> insertTypeFieldNameSet = new HashSet<>();
				for(FieldMetadata fieldMetadata : listFieldMetadata)
				{
					insertTypeFieldNameSet.add(fieldMetadata.getTypeFieldName());
				}
				
				// 4、获取两个集合的差集
				insertTypeFieldNameSet.removeAll(existTypeFieldNameSet);
				
				List<FieldMetadata> listInsertFieldMetadata = new ArrayList<>();
				for(FieldMetadata fieldMetadata : listFieldMetadata)
				{
					if(insertTypeFieldNameSet.contains(fieldMetadata.getTypeFieldName()))
					{
						listInsertFieldMetadata.add(fieldMetadata);
					}
				}
				
				// 5、批量插入
				if(Util.blank.isNotBlank(listInsertFieldMetadata))
				{
					this.fieldMetadataService.batchInsert(listInsertFieldMetadata);
				}
			}
		}
	}
	
}
