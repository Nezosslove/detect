package com.gdctjt.report.testdetect.businesstable.report;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.core.constants.BusinessTableEnum;
import com.gdctjt.report.core.util.ExpertUtil;
import com.gdctjt.report.properties.PathProperties;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.report.testdetect.businesstable.taskregister.ITaskRegisterService;
import com.gdctjt.report.testdetect.originalrecordexport.IOriginalRecordExportService;
import com.gdctjt.report.testdetect.originalrecordexport.OriginalRecordExport;
import com.raqsoft.report.model.ReportDefine;
import com.raqsoft.report.usermodel.Context;
import com.raqsoft.report.usermodel.Engine;
import com.raqsoft.report.usermodel.IReport;
import com.raqsoft.report.util.ReportUtils;
import com.raqsoft.report.view.ReportExporter;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author zhangke
 * @date 2021/7/22 8:55
 */
@Api(value = "生成报表文件",tags = "生成报表文件")
@RestController
@RequestMapping("/report")
@AllArgsConstructor
@Slf4j
public class reportSetController
{

	private final IMinioFeign minioFeign;
	private final PathProperties pathProperties;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;
	private final IOriginalRecordExportService originalRecordExportService;
	private final ITaskRegisterService taskRegisterService;

	@GetMapping(value = "/generalPdfFile")
	@ApiOperation(value = "生成pdf文件")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "原始记录导出id", paramType = "query")})
	public RestResult generalPdfFile(@RequestParam("id") String id)
	{
		OriginalRecordExport export = originalRecordExportService.getOne(id);
//		TaskRegister taskRegister = taskRegisterService.getOne(export.getTaskRegisterId());
		List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterId(export.getTaskRegisterId());
		List<String> recordReviewIdList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList =  recordReviewTableService.findByRecordReviewIdIn(recordReviewIdList);
		List<String> filePaths = new ArrayList<>();
		// 临时路径
		String tmpPath = pathProperties.getTmpPath() + File.separator + id ;
		for(RecordReviewTable recordReviewTable:recordReviewTableList)
		{
			String name = BusinessTableEnum.getDescription(recordReviewTable.getType());

			String reportFile = pathProperties.getReportPath() + File.separator +"fillReport" + File.separator + name;
			File dir = new File(pathProperties.getTmpPath());
			if(!dir.exists())
			{
				dir.mkdirs();
			}
			String exportFile = pathProperties.getTmpPath() + File.separator + id + "/report-" + IdUtil.simpleUUID() + ".pdf";
			Context cxt = new Context();
			try
			{
				ReportDefine rd = (ReportDefine) ReportUtils.read(reportFile);
				cxt.setParamValue("id", id);
				// 构造报表引擎
				Engine engine = new Engine(rd, cxt);
				// 运算报表
				IReport iReport = engine.calc();
				// 导出为分页的PDF
				ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE);
				re.export(iReport);
				File file = new File(exportFile);
				filePaths.add(exportFile);
			} catch (Throwable e)
			{
				e.printStackTrace();
			}
		}
		String fileName = "工程质量检测原始记录_" + DateUtil.format(new Date(), "yyyyMMddHHmmssSSS");
		if (CollectionUtil.isNotEmpty(filePaths))
		{
			ExpertUtil.pdfUtil.mergePDF(tmpPath + File.separator, fileName, filePaths);
			File file = new File(tmpPath + File.separator + fileName + ".pdf");
			// 下载合成的pdf文件
			try
			{
				FileInputStream inputStream = new FileInputStream(file);
				inputStream.close();
			}
			catch (Exception e)
			{
				e.printStackTrace();
				return RestResult.failure();
			}
		}
		return RestResult.ok();
	}
}
