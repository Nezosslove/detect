package com.gdctjt.backstage.testdetect.originalrecordexport;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Date;

/**
 * 原始记录导出接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IOriginalRecordExportService extends IBackService<OriginalRecordExport>
{
	/**
	 * 获取原始记录导出信息
	 * @author zhangke
	 * @date 2022/4/7 10:03
	 * @param taskRegisterId 任务登记id
	 * @return OriginalRecordExport
	 */
	OriginalRecordExport getByTaskRegisterId(String taskRegisterId);

	/**
	 * 根据任务登记同步保存
	 * @author linjianhui
	 * @date 2022/6/9 15:03
	 * @param projectRegister 任务登记实体
	 */
	OriginalRecordExport saveByProjectRegister(ProjectRegister projectRegister);

	/**
	 * 列表
	 * @author linjianhui
	 * @date 2022/7/12 13:45
	 * @param projectName 工程名称
	 * @param trustDept 委托单位
	 * @param trustDateStart 委托日期
	 * @param trustDateEnd 委托日期
	 * @param pageable 分页
	 * @return Page<OriginalRecordExport>
	 */
	Page<OriginalRecordExport> listJson(String projectName, String trustDept, Date trustDateStart, Date trustDateEnd, Pageable pageable);

	/** 
	  * 初始化原始记录导出
	  * @author: yekuncai
	  * @date: 2023/3/16 15:52
	  * @param taskRegisterId 
	  * @return: 
	  */
	OriginalRecordExport initOriginalRecordExport(String taskRegisterId);
}
