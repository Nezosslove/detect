package com.gdctjt.backstage.testdetect.originalrecordexport;

import com.gdctjt.backstage.core.service.BackService;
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
}
