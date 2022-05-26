package com.gdctjt.backstage.testdetect.taskregister;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.utils.CollectionUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * app任务登记接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TaskRegisterService extends BackService<TaskRegister> implements ITaskRegisterService
{

	private final TaskRegisterRepository taskRegisterRepository;

	@Override
	public Page<TaskRegister> listJson(String search, String projectName, String trustDept, String deptIds,
									   Date trustDateStart, Date trustDateEnd, String createBy, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		if (StrUtil.isNotBlank(projectName))
		{
			condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
		}

		if (StrUtil.isNotBlank(trustDept))
		{
			condition.append("trustDept like '%").append(trustDept.trim()).append("%' and ");
		}
		if (StrUtil.isNotBlank(deptIds))
		{
			String deptCondition = "";
			List<String> list = StrUtil.split(deptIds, ',');
			list = list.stream().distinct().collect(Collectors.toList());
			condition.append("(");
			for (String deptId : list) {
				deptCondition += "deptIds like '%" + deptId.trim() + "%' or ";
			}
			String substring = deptCondition.substring(0, deptCondition.length() - 3);
			condition.append(substring).append(") and ");
		}
		if (ObjectUtil.isNotNull(trustDateStart))
		{
			condition.append("DATE_FORMAT(trustDate,'%Y-%m-%d') >= '").append(DateUtil.format(trustDateStart, "yyyy-MM-dd")).append("' and ");
		}
		if (ObjectUtil.isNotNull(trustDateEnd))
		{
			condition.append("DATE_FORMAT(trustDate,'%Y-%m-%d') >= '").append(DateUtil.format(trustDateEnd, "yyyy-MM-dd")).append("' and ");
		}
		if (StrUtil.isNotBlank(createBy))
		{
			condition.append("createBy like '%").append(createBy.trim()).append("%' and ");
		}
		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public Page<TaskRegister> listJson(String projectName, String trustDept, Date trustDate, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		if (StrUtil.isNotBlank(projectName))
		{
			condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
		}

		if (StrUtil.isNotBlank(trustDept))
		{
			condition.append("trustDept like '%").append(trustDept.trim()).append("%' and ");
		}

		if (ObjectUtil.isNotNull(trustDate))
		{
			condition.append("DATE_FORMAT(trustDate,'%Y-%m-%d') = '").append(DateUtil.format(trustDate, "yyyy-MM-dd")).append("' and ");
		}
		return fuzzySearch("", pageable, condition.toString(), null, null);
	}

	@Override
	public List<TaskRegister> findByIds(List<String> ids)
	{
		return taskRegisterRepository.findByIds(ids);
	}
}
