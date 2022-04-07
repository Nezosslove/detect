package com.gdctjt.backstage.testdetect.originalrecordexport;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
public interface OriginalRecordExportRepository extends IBaseRepository<OriginalRecordExport, String>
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
