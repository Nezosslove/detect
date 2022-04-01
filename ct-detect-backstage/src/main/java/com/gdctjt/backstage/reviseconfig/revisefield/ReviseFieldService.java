package com.gdctjt.backstage.reviseconfig.revisefield;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * .
 * @author liyuci
 * @date 2022-03-20 11:12:37
 */
@Service
public class ReviseFieldService extends BackService<ReviseField> implements IReviseFieldService
{
	@Autowired
	private IReviseFieldRepository reviseFieldRepository;
	
	@Override
	public Set<String> getFieldNameSet(String type, String objId)
	{
		Set<String> fieldNameSet = new HashSet<>();
		ReviseField reviseField = this.reviseFieldRepository.findByTypeAndObjIdAndDelFlag(type, objId, Constant.entity.YES);
		if(Util.blank.isNotBlank(reviseField) && Util.blank.isNotBlank(reviseField.getFieldNames()))
		{
			String[] arrFieldName = reviseField.getFieldNames().split(",");
			fieldNameSet.addAll(Arrays.asList(arrFieldName));
		}
		return fieldNameSet;
	}

	@Override
	public ReviseField getByTypeAndObjId(String type, String objId)
	{
		return this.reviseFieldRepository.findByTypeAndObjIdAndDelFlag(type, objId, Constant.entity.YES);
	}

	@Override
	public void saveOrUpdate(String type, String objId, Set<String> fieldNameSet)
	{
		ReviseField reviseField = this.reviseFieldRepository.findByTypeAndObjIdAndDelFlag(type, objId, Constant.entity.YES);
		if(Util.blank.isBlank(reviseField))
		{
			reviseField = new ReviseField();
		}
		reviseField.setObjId(objId);
		reviseField.setType(type);
		String fieldNames = "";
		if(Util.blank.isNotBlank(fieldNameSet))
		{
			fieldNames = StringUtils.join(fieldNameSet.toArray(), ",");
		}
		reviseField.setFieldNames(fieldNames);
		this.saveOrUpdate(reviseField);
	}

}
