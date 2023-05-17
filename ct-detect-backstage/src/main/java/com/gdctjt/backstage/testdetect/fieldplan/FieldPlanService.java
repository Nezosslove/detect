package com.gdctjt.backstage.testdetect.fieldplan;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.utils.Util;

/**
 * @ClassName: FieldPlanService
 * @Description: 外业计划
 * @author durenniu
 * @date 2023-05-17 01:49:26
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class FieldPlanService extends BackService<FieldPlan> implements IFieldPlanService
{
//	@Autowired
//	private FieldPlanRepository repository;

	@Override
	public Page<FieldPlan> listPage(List<String> rangDeptIdOriginList, String name, String deptName, String channelName,
			String createBy, Pageable pageable)
	{
		if (Util.blank.isBlank(rangDeptIdOriginList))
		{
			return new PageImpl<FieldPlan>(new ArrayList<FieldPlan>(0), pageable, 0);
		}
		StringBuffer condition = new StringBuffer();
		String collect = rangDeptIdOriginList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
		condition.append("deptId in (").append(collect).append(") and ");
		if (Util.blank.isNotBlank(name))
		{
			condition.append("name like '%").append(name).append("%' and ");
		}
		if (Util.blank.isNotBlank(deptName))
		{
			condition.append("deptName like '%").append(deptName).append("%' and ");
		}
		if (Util.blank.isNotBlank(channelName))
		{
			condition.append("channelName like '%").append(channelName).append("%' and ");
		}
		if (Util.blank.isNotBlank(createBy))
		{
			condition.append("createBy like '%").append(createBy).append("%' and ");
		}
		return this.fuzzySearch(null, pageable, condition.toString(), null, null);
	}
	
	
}
