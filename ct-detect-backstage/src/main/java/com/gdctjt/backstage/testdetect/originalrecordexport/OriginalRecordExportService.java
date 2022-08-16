package com.gdctjt.backstage.testdetect.originalrecordexport;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 原始记录导出接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class OriginalRecordExportService extends BackService<OriginalRecordExport> implements IOriginalRecordExportService
{

	private final OriginalRecordExportRepository originalRecordExportRepository;

	@Override
	public OriginalRecordExport getByTaskRegisterId(String taskRegisterId)
	{
		return originalRecordExportRepository.getByTaskRegisterId(taskRegisterId);
	}

	@Override
	public OriginalRecordExport saveByProjectRegister(ProjectRegister projectRegister)
	{
		OriginalRecordExport originalRecordExport = new OriginalRecordExport();
		if(Util.blank.isBlank(projectRegister))
		{
			return originalRecordExport;
		}
		originalRecordExport.setTaskRegisterId(projectRegister.getId());
		originalRecordExport.setProjectName(projectRegister.getProjectName());
		originalRecordExport.setTrustDept(projectRegister.getTrustDept());
		originalRecordExport.setTrustDate(projectRegister.getTrustDate());
		originalRecordExport.setCreateBy(projectRegister.getCreateBy());
		originalRecordExport.setCreateDate(projectRegister.getCreateDate());
		originalRecordExport = this.saveOrUpdate(originalRecordExport);
		return originalRecordExport;
	}

	@Override
	public Page<OriginalRecordExport> listJson(String projectName, String trustDept, Date trustDateStart, Date trustDateEnd, Pageable pageable)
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
		if (Util.blank.isNotBlank(trustDateStart))
		{
			condition.append("DATE_FORMAT(trustDate, '%Y-%m-%d %H:%i:%S')>='").append(trustDateStart).append("' and ");
		}
		if (Util.blank.isNotBlank(trustDateStart))
		{
			condition.append("DATE_FORMAT(trustDate, '%Y-%m-%d %H:%i:%S')<='").append(trustDateEnd).append("' and ");
		}
		return fuzzySearch("", pageable, condition.toString(), null, null);
	}
}
