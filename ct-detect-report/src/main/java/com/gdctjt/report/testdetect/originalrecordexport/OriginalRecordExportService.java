package com.gdctjt.report.testdetect.originalrecordexport;

import com.gdctjt.core.service.BaseService;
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
public class OriginalRecordExportService extends BaseService<OriginalRecordExport> implements IOriginalRecordExportService
{

	private final OriginalRecordExportRepository originalRecordExportRepository;

	@Override
	public OriginalRecordExport getByTaskRegisterId(String taskRegisterId)
	{
		return originalRecordExportRepository.getByTaskRegisterId(taskRegisterId);
	}

}
