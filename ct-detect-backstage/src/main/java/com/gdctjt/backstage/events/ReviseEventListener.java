package com.gdctjt.backstage.events;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ReflectUtil;
import com.gdctjt.backstage.core.entity.BaseRowEntity;
import com.gdctjt.backstage.core.entity.ReviseInfo;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.FieldMetadata;
import com.gdctjt.backstage.reviseconfig.fieldmetadata.IFieldMetadataService;
import com.gdctjt.backstage.reviseconfig.revisefield.IReviseFieldService;
import com.gdctjt.backstage.reviseconfig.reviserecord.IReviseRecordService;
import com.gdctjt.backstage.reviseconfig.reviserecord.ReviseRecord;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import javax.persistence.Transient;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 修订痕迹事件处理.
 * @author liyuci
 * @date 2022-03-19 14:50:26
 */
@Component
public class ReviseEventListener implements ApplicationListener<ReviseEvent>
{

	@Autowired
	private IFieldMetadataService fieldMetadataService;
	@Autowired
	private IReviseRecordService reviseRecordService;
	@Autowired
	private IReviseFieldService reviseFieldService;
	
	@Override
	public void onApplicationEvent(ReviseEvent event)
	{
		// 新旧对象
		Object newObj = event.getNewObj();
		Object oldObj = event.getOldObj();
		// 用户信息
		String userId = event.getUserId();
		String userName = event.getUserName();
		// 1、需要对比的字段信息
		String clazzName = "";
		if(Util.blank.isNotBlank(newObj))
		{
			clazzName = newObj.getClass().getSimpleName();
		}
		Set<String> fieldNameSet = getMetadataFieldNameSet(clazzName);
		if(Util.blank.isNotBlank(newObj) && Util.blank.isNotBlank(oldObj))
		{
			// 修订时间
			LocalDateTime reviseDate = getReviseDate(newObj);
			// 业务id
			String objId = getObjId(newObj);
			// 2、获取填写过的修订字段信息
			Set<String> filledFieldNameSet = getFilledFieldNameSet(newObj);
			
			// 3、对比字段信息（逐个字段进行对比），生成修订信息
			List<ReviseInfo> listReviseInfo = new ArrayList<>(); 
			if(Util.blank.isNotBlank(fieldNameSet) && Util.blank.isNotBlank(objId))
			{
				Map<String, Map<String, String>> fieldNameMap = getFieldNameMap(clazzName);
				for(String fieldName : fieldNameSet)
				{
					if(Util.reflect.isExistField(newObj.getClass(), fieldName))
					{
						// 生成修订记录信息
						ReviseInfo reviseInfo = getReviseInfo(newObj, oldObj, objId, clazzName, fieldName, userId, userName, reviseDate, filledFieldNameSet, fieldNameMap.getOrDefault(fieldName, new HashMap<>()));
						listReviseInfo.add(reviseInfo);
					}
				}
			}
			
			// 4、保存修订信息
			saveOrUpdateReviseInfo(listReviseInfo);
		}
		
		// 5、记录当前对象字段有值的数据信息
		saveOrUpdateReviseField(newObj, fieldNameSet);
	}
	
	/**
	 * 记录当前对象字段有值的数据信息.
	 * @author liyuci
	 * @date 2022-03-20 11:29:55
	 * @param newObj
	 * @param fieldNameSet
	 */
	private void saveOrUpdateReviseField(Object newObj, Set<String> fieldNameSet)
	{
		if(Util.blank.isNotBlank(newObj) && Util.blank.isNotBlank(fieldNameSet))
		{
			// 业务id
			String objId = getObjId(newObj);
			String type = newObj.getClass().getSimpleName();
			if(Util.blank.isNotBlank(objId))
			{
				// 1、获取已有填写过的字段信息
				Set<String> filledFieldNameSet = getFilledFieldNameSet(newObj);
				
				// 2、检查当前对象的填写字段信息
				Set<String> fillingFieldNameSet = new HashSet<>();
				for(String fieldName : fieldNameSet)
				{
					// 字段是否存在值
					if(fieldHasValue(newObj, fieldName))
					{
						fillingFieldNameSet.add(fieldName);
					}
				}
				
				// 3、合并集合信息
				if(Util.blank.isNotBlank(fillingFieldNameSet))
				{
					filledFieldNameSet.addAll(fillingFieldNameSet);
				}
				
				// 4、保存修订字段信息
				saveOrUpdateReviseField(type, objId, filledFieldNameSet);
			}
		}
	}
	
	/**
	 * 保存修订字段信息.
	 * @author liyuci
	 * @date 2022-03-25 10:10:46
	 * @param type
	 * @param objId
	 * @param filledFieldNameSet
	 */
	private void saveOrUpdateReviseField(String type, String objId, Set<String> filledFieldNameSet)
	{
		// 1、保存在数据库中
		this.reviseFieldService.saveOrUpdate(type, objId, filledFieldNameSet);
		
		// 2、保存在缓存中，Key：ReviseField:AppName:类名:业务id
		BaseUtils.reviseCache.saveOrUpdateReviseField(BaseUtils.appContext.getAppName(), type, objId, filledFieldNameSet);
	}
	
	/**
	 * 判断字段是否存在值.
	 * @author liyuci
	 * @date 2022-03-20 12:27:03
	 * @param obj
	 * @param fieldName
	 * @return
	 */
	private boolean fieldHasValue(Object obj, String fieldName)
	{
		boolean hasValue = false;
		try
		{
			Object value = Util.reflect.getObject(obj, fieldName);
			if(Util.blank.isNotBlank(value))
			{
				hasValue = true;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return hasValue;
	}
	
	/**
	 * 获取已有填写过的字段信息.
	 * @author liyuci
	 * @date 2022-03-20 11:46:09
	 * @param newObj
	 * @return
	 */
	private Set<String> getFilledFieldNameSet(Object newObj)
	{
		String clazzName = newObj.getClass().getSimpleName();
		String objId = getObjId(newObj);
		// 1、从缓存中获取，Key：ReviseField:AppName:类名:业务id
		Set<String> reviseFieldNameSet = BaseUtils.reviseCache.getReviseFieldSet(BaseUtils.appContext.getAppName(), clazzName, objId);
		
		// 2、从数据库中获取
		if(Util.blank.isBlank(reviseFieldNameSet))
		{
			reviseFieldNameSet = this.reviseFieldService.getFieldNameSet(clazzName, objId);
		}
		return reviseFieldNameSet;
	}

	/**
	 * 获取注解注释字段信息
	 * @author leiyunhong
	 * @date 2023-02-17 11:55:14
	 * @param type
	 */
	private Map<String, Map<String, String>> getFieldNameMap(String type)
	{
		Map<String, Map<String, String>> map = new HashMap<>();
		List<FieldMetadata> fieldMetadataList = this.fieldMetadataService.listByType(type);
		for (FieldMetadata fieldMetadata : fieldMetadataList)
		{
			Map<String, String> map1 = map.getOrDefault(fieldMetadata.getFieldName(), new HashMap<>());
			map1.put(fieldMetadata.getFieldKey(), fieldMetadata.getFieldValue());
			map.put(fieldMetadata.getFieldName(), map1);
		}
		return map;
	}
	
	/**
	 * 保存修订信息.
	 * @author liyuci
	 * @date 2022-03-20 10:10:35
	 * @param listReviseInfo
	 */
	private void saveOrUpdateReviseInfo(List<ReviseInfo> listReviseInfo)
	{
		if(Util.blank.isNotBlank(listReviseInfo))
		{
			List<ReviseRecord> listReviseRecord = new ArrayList<>();
			for(ReviseInfo reviseInfo : listReviseInfo)
			{
				if(Util.blank.isNotBlank(reviseInfo.getReviseRecord()))
				{
					listReviseRecord.add(reviseInfo.getReviseRecord());
				}
			}
			// 1、保存修订记录信息
			if(Util.blank.isNotBlank(listReviseRecord))
			{
				this.reviseRecordService.batchInsert(listReviseRecord);
			}
		}
	}
	
	/**
	 * 获取业务id.
	 * @author liyuci
	 * @date 2022-03-20 10:01:50
	 * @param newObj
	 * @return
	 */
	private String getObjId(Object newObj)
	{
		String id = null;
		if(Util.reflect.isExistField(newObj.getClass(), Constant.field.FIELD_ID)
				&& Util.blank.isNotBlank(newObj))
		{
			try
			{
				id = Util.reflect.getString(newObj, Constant.field.FIELD_ID);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		return id;
	}
	
	/**
	 * 获取修订记录信息.
	 * @author liyuci
	 * @date 2022-03-20 12:53:39
	 * @param newObj
	 * @param oldObj
	 * @param objId
	 * @param type
	 * @param fieldName
	 * @param userId
	 * @param userName
	 * @param reviseDate
	 * @param filledFieldNameSet
	 * @return
	 */
	private ReviseInfo getReviseInfo(Object newObj, Object oldObj, String objId, String type, String fieldName, 
			String userId, String userName, LocalDateTime reviseDate, Set<String> filledFieldNameSet, Map<String, String> fieldNameMap)
	{
		ReviseInfo reviseInfo = new ReviseInfo();
		// 获取字段类型信息简称
		String fieldValueType = getFieldValueType(newObj, fieldName);
		if(Util.blank.isNotBlank(fieldValueType))
		{
			String newValue = getFieldValue(newObj, fieldName, fieldValueType);
			String oldValue = getFieldValue(oldObj, fieldName, fieldValueType);
			// 处理修订数据
			if(filledFieldNameSet.contains(fieldName) && !newValue.equals(oldValue))
			{
				// 1、设置修订记录信息
				ReviseRecord reviseRecord = new ReviseRecord();
				reviseRecord.setFieldName(fieldName);
				if (fieldNameMap.containsKey("字段名称"))
				{
					reviseRecord.setFieldChineseName(fieldNameMap.get("字段名称"));
				}
				// 单元格位置
				String cellLocation = "";
				// 行数据类型
				if (BaseRowEntity.class.isAssignableFrom(newObj.getClass()))
				{
					BaseRowEntity baseRowEntity = (BaseRowEntity) newObj;
					cellLocation = "第" + baseRowEntity.getRowNo() + "行" + fieldNameMap.getOrDefault("单元格位置", "");
					reviseRecord.setPageNo(baseRowEntity.getPageNo());
					reviseRecord.setRowNo(baseRowEntity.getRowNo());
				}
				else
				{
					cellLocation = fieldNameMap.getOrDefault("单元格位置", "");
					Integer pageNo = null;
					if (ReflectUtil.hasField(newObj.getClass(), "pageNo")&&!ReflectUtil.getField(newObj.getClass(),"pageNo").isAnnotationPresent(Transient.class))
					{
						if(Util.blank.isNotBlank(ReflectUtil.getFieldValue(newObj, "pageNo")))
						{
							pageNo = Convert.toInt(ReflectUtil.getFieldValue(newObj, "pageNo"));
						}
					}
					reviseRecord.setPageNo(pageNo);
				}
				reviseRecord.setCellLocation(cellLocation);
				reviseRecord.setObjId(objId);
				reviseRecord.setType(type);
				reviseRecord.setReviseDate(reviseDate);
				reviseRecord.setReviseUserId(userId);
				reviseRecord.setReviseUserName(userName);
				reviseRecord.setReviseBefore(oldValue);
				reviseRecord.setReviseAfter(newValue);
				reviseInfo.setReviseRecord(reviseRecord);
				if(Util.blank.isNotBlank(oldValue))
				{
					reviseRecord.setOperateType("修改");
				}
				else
				{
					reviseRecord.setOperateType("新增");
				}

			}
		}
		return reviseInfo;
	}
	
	/**
	 * 根据数据类型获取数据值信息.
	 * @author liyuci
	 * @date 2022-03-20 09:50:46
	 * @param obj
	 * @param fieldName
	 * @param fieldValueType
	 * @return
	 */
	private String getFieldValue(Object obj, String fieldName, String fieldValueType)
	{
		String fieldValue = "";
		// 字段类型信息暂时有两种：String和BigDecimal
		if(fieldValueType.equals(String.class.getSimpleName()))
		{
			try
			{
				fieldValue = Util.reflect.getString(obj, fieldName);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		else if(fieldValueType.equals(BigDecimal.class.getSimpleName()))
		{
			try
			{
				Object value = Util.reflect.getObject(obj, fieldName);
				if(Util.blank.isNotBlank(value))
				{
					BigDecimal bigDecimal = (BigDecimal)value;
					// 去除后面小数点后面的0，并消除科学记数法展示
					fieldValue = bigDecimal.stripTrailingZeros().toPlainString();
				}
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
		return fieldValue;
	}
	
	/**
	 * 获取字段类型信息简称.
	 * @author liyuci
	 * @date 2022-03-20 09:39:17
	 * @param obj
	 * @param fieldName
	 * @return
	 */
	private String getFieldValueType(Object obj, String fieldName)
	{
		String fieldValueType = null;
		try
		{
			// 获取字段值类型信息
			fieldValueType = Util.reflect.getTypeOfField(obj, fieldName);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return fieldValueType;
	}
	
	/**
	 * 获取元数据字段名称信息.
	 * @author liyuci
	 * @date 2022-03-19 15:41:26
	 * @param clazzName
	 * @return
	 */
	private Set<String> getMetadataFieldNameSet(String clazzName)
	{
		// 1、从缓存中获取，Key：ReviseMetadata:AppName:类名:fields
		Set<String> fieldNameSet = BaseUtils.reviseCache.getMetadataFieldNameSet(BaseUtils.appContext.getAppName(), clazzName);
		
		// 2、从数据库中获取相关信息
		if(Util.blank.isBlank(fieldNameSet) && Util.blank.isNotBlank(clazzName))
		{
			List<String> listFieldName = this.fieldMetadataService.listFieldName(clazzName);
			if(Util.blank.isNotBlank(listFieldName))
			{
				fieldNameSet.addAll(listFieldName);
			}
		}
		return fieldNameSet;
	}
	
	/**
	 * 获取修订日期.
	 * @author liyuci
	 * @date 2022-03-19 15:35:11
	 * @param obj
	 * @return
	 */
	private LocalDateTime getReviseDate(Object obj)
	{
		LocalDateTime reviseDate;
		if(Util.blank.isNotBlank(obj)
				&& Util.reflect.isExistField(obj.getClass(), Constant.field.FIELD_UPDATEDATE))
		{
			reviseDate = BaseUtils.reflect.getLocalDateTime(obj, Constant.field.FIELD_UPDATEDATE);
			if(Util.blank.isNotBlank(reviseDate))
			{
				return reviseDate;
			}
		}
		return LocalDateTime.now();
	}

}
