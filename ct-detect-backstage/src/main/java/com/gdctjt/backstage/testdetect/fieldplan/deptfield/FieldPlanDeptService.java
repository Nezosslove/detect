package com.gdctjt.backstage.testdetect.fieldplan.deptfield;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;

import cn.hutool.core.collection.CollectionUtil;

/**
 * @ClassName: FieldPlanDeptService
 * @Description: 外业计划机构关联表
 * @author durenniu
 * @date 2023-05-17 11:59:13
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class FieldPlanDeptService extends BackService<FieldPlanDept> implements IFieldPlanDeptService
{
	@Autowired
	private FieldPlanDeptRepository repository;

	@Override
	public void save(String id, List<String> deptIdList)
	{
		// 删除旧数据
		List<FieldPlanDept> list = repository.findByFieldPlanIdAndDelFlag(id, Constant.operate.YES);
		if(!list.isEmpty()) 
		{
			List<String> listId = list.stream().map(FieldPlanDept::getId).collect(Collectors.toList());
			this.removeByIds(listId);
		}
		if(CollectionUtil.isNotEmpty(deptIdList)) 
		{
			list = new ArrayList<FieldPlanDept>(deptIdList.size());
			FieldPlanDept channel = null;
			for (String deptId : deptIdList)
			{
				channel = new FieldPlanDept();
				channel.setDeptId(deptId);
				channel.setFieldPlanId(id);
				list.add(channel);
			}
			repository.saveAll(list);
		}
	}

	@Override
	public List<FieldPlanDept> findByFieldPlanId(String fieldPlanId)
	{
		return repository.findByFieldPlanIdAndDelFlag(fieldPlanId, Constant.operate.YES);
	}

	@Override
	public List<String> findDeptIdListByFieldPlanId(String fieldPlanId)
	{
		return repository.findDeptIdListByFieldPlanId(fieldPlanId, Constant.operate.YES);
	}

	@Override
	public void removeByFieldPlanId(List<String> fieldPlanIdList)
	{
		repository.removeByFieldPlanId(fieldPlanIdList);		
	}

	@Override
	public List<FieldPlanDept> findByFieldPlanIdIn(List<String> fieldPlanIdList)
	{
		return repository.findByFieldPlanIdInAndDelFlag(fieldPlanIdList, Constant.operate.YES);
	}

	@Override
	public List<String> findFieldPlanIdListByDeptIdIn(List<String> deptIdList)
	{
		return repository.findFieldPlanIdListByDeptIdIn(deptIdList, Constant.operate.YES);
	}
	
}
