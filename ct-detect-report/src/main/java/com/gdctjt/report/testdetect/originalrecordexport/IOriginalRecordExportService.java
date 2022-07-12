package com.gdctjt.report.testdetect.originalrecordexport;

import com.gdctjt.core.service.IService;

/**
 * 原始记录导出接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IOriginalRecordExportService extends IService<OriginalRecordExport>
{
	/**
	 * 获取原始记录导出信息
	 * @author zhangke
	 * @date 2022/4/7 10:03
	 * @param taskRegisterId 任务登记id
	 * @return OriginalRecordExport
	 */
	OriginalRecordExport getByTaskRegisterId(String taskRegisterId);
}
