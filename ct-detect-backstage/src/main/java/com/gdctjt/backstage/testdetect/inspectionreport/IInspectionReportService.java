package com.gdctjt.backstage.testdetect.inspectionreport;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.document.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.IOException;
import java.util.Map;

/**
 * 文件管理接口
 * @author qianxinghui
 * @date 2022/4/1 14:09
 */
public interface IInspectionReportService extends IBackService<InspectionReport>
{

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param search 模糊查询
	 * @param modular 模块
	 * @param fileName 文件名称
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<InspectionReport> listJson(String search, String modular, String fileName,Pageable pageable);

	Map<String,Object> getDetail(String id) throws IOException,Exception;

}
