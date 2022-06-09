package com.gdctjt.backstage.testdetect.originalrecordexport;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
	public OriginalRecordExport saveByTaskRegister(TaskRegister taskRegister)
	{
		OriginalRecordExport originalRecordExport = new OriginalRecordExport();
		if(Util.blank.isBlank(taskRegister))
		{
			return originalRecordExport;
		}
		originalRecordExport.setTaskRegisterId(taskRegister.getId());
		originalRecordExport.setProjectName(taskRegister.getProjectName());
		originalRecordExport.setTrustDept(taskRegister.getTrustDept());
		originalRecordExport.setTrustDate(taskRegister.getTrustDate());
		originalRecordExport.setCreateBy(taskRegister.getCreateBy());
		originalRecordExport.setCreateDate(taskRegister.getCreateDate());
		originalRecordExport = this.saveOrUpdate(originalRecordExport);
		return originalRecordExport;
	}
}
