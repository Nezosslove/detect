package com.gdctjt.report.testdetect.businesstable.report;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ReflectUtil;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.core.constants.BusinessTableEnum;
import com.gdctjt.report.core.constants.DetectConstant;
import com.gdctjt.report.core.util.ExpertUtil;
import com.gdctjt.report.core.util.FileUtil;
import com.gdctjt.report.properties.PathProperties;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.report.testdetect.originalrecordexport.IOriginalRecordExportService;
import com.gdctjt.report.testdetect.originalrecordexport.OriginalRecordExport;
import com.gdctjt.report.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.report.testdetect.taskregister.TaskRegister;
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
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.*;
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
	public RestResult generalPdfFile(@RequestParam("id") String id, @RequestParam("employeeNumber") String employeeNumber, @ApiIgnore HttpServletRequest request, @ApiIgnore HttpServletResponse response)
	{
		OriginalRecordExport export = originalRecordExportService.getByTaskRegisterId(id);
		//OriginalRecordExport export = originalRecordExportService.getOne(id);
//		TaskRegister taskRegister = taskRegisterService.getOne(export.getTaskRegisterId());
		//List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterIdAndStatusOrderByRecordCode(export.getTaskRegisterId(), DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
		List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterIdAndStatusOrderByRecordCode(id, DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
		List<String> recordReviewIdList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList =  recordReviewTableService.findByRecordReviewIdIn(recordReviewIdList);
		List<String> filePaths = new ArrayList<>();
		String fileName = "";
		if(Util.blank.isNotBlank(recordReviewList))
		{
			TaskRegister taskRegister = this.taskRegisterService.getOne(recordReviewList.get(0).getTaskRegisterId());
			fileName = recordReviewList.get(0).getProjectName() + taskRegister.getTaskRegisterName();
		}
		else
		{
			//无数据
			fileName = "工程质量检测原始记录_" + DateUtil.format(new Date(), "yyyyMMddHHmmssSSS");
		}
		// 临时路径
		String tmpPath = pathProperties.getTmpPath() + File.separator + id;
		File dir = new File(tmpPath);
		if(!dir.exists())
		{
			dir.mkdirs();
		}
		//封面
		if(Util.blank.isNotBlank(export))
		{
			String reportFile = pathProperties.getReportPath() + File.separator + "封面.rpx";

			String exportFile = tmpPath  + "/report-" + IdUtil.simpleUUID() + ".pdf";
			Context cxt = new Context();
			try
			{
				ReportDefine rd = (ReportDefine) ReportUtils.read(reportFile);
				cxt.setParamValue("id", export.getTaskRegisterId());
				// 构造报表引擎
				Engine engine = new Engine(rd, cxt);
				// 运算报表
				IReport iReport = engine.calc();
				// 导出为分页的PDF
				ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE_TEXT);
				re.export(iReport);
				File file = new File(exportFile);
				filePaths.add(exportFile);
			} catch (Throwable e)
			{
				e.printStackTrace();
			}
		}
		//试验检测
		for(RecordReviewTable recordReviewTable:recordReviewTableList)
		{
			String name = BusinessTableEnum.getDescription(recordReviewTable.getType());

			String reportFile = pathProperties.getReportPath() + File.separator + name + ".rpx";;
			Context cxt = new Context();
			try
			{
				ReportDefine rd = (ReportDefine) ReportUtils.read(reportFile);
				Object object = recordReviewService.findByClassNameAndId(recordReviewTable.getType(),recordReviewTable.getObjId());
				cxt.setParamValue("id", recordReviewTable.getObjId());
				cxt.setParamValue("employeeNumber", employeeNumber);
				String exportFile = tmpPath  + "/report-" + IdUtil.simpleUUID() + ".pdf";
				if(Util.blank.isNotBlank(object))
				{
					Class<Object> aClass = ClassUtil.getClass(object);
					// 判断是否为行表
					if (Util.blank.isNotBlank(BusinessTableEnum.getRowTotal(recordReviewTable.getType())) && ReflectUtil.hasField(aClass, "totalPage"))
					{
						Integer totalPage = (Integer) ReflectUtil.getFieldValue(object, "totalPage");
						if (Util.blank.isNotBlank(totalPage))
						{
							for (int i = 0; i < totalPage; i++)
							{
								exportFile = tmpPath  + "/report-" + IdUtil.simpleUUID() + ".pdf";
								cxt.setParamValue("pageNo", i+1);
								// 构造报表引擎
								Engine engine = new Engine(rd, cxt);
								// 运算报表
								IReport iReport = engine.calc();
								// 导出为分页的PDF
								ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE_TEXT);
								re.export(iReport);
								filePaths.add(exportFile);
							}
						}
					}
					else
					{
						// 构造报表引擎
						Engine engine = new Engine(rd, cxt);
						// 运算报表
						IReport iReport = engine.calc();
						// 导出为分页的PDF
						ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE_TEXT);
						re.export(iReport);
						filePaths.add(exportFile);
					}
				}
				else
				{
					// 构造报表引擎
					Engine engine = new Engine(rd, cxt);
					// 运算报表
					IReport iReport = engine.calc();
					// 导出为分页的PDF
					ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE_TEXT);
					re.export(iReport);
					filePaths.add(exportFile);
				}
			} catch (Throwable e)
			{
				e.printStackTrace();
			}
		}
		//修改痕迹
		if(Util.blank.isNotBlank(export))
		{
			String reportFile = pathProperties.getReportPath() + File.separator + "修改痕迹.rpx";
			String exportFile = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
			Context cxt = new Context();
			try
			{
				ReportDefine rd = (ReportDefine) ReportUtils.read(reportFile);
				cxt.setParamValue("id", export.getTaskRegisterId());
				// 构造报表引擎
				Engine engine = new Engine(rd, cxt);
				// 运算报表
				IReport iReport = engine.calc();
				// 导出为分页的PDF
				ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE_TEXT);
				re.export(iReport);
				File file = new File(exportFile);
				filePaths.add(exportFile);
			} catch (Throwable e)
			{
				e.printStackTrace();
			}
		}

		//String fileName = "工程质量检测原始记录_" + DateUtil.format(new Date(), "yyyyMMddHHmmssSSS");
		if (CollectionUtil.isNotEmpty(filePaths))
		{
			ExpertUtil.pdfUtil.mergePDF(tmpPath + File.separator, fileName, filePaths);
			File file = new File(tmpPath + File.separator + fileName + ".pdf");
			// 下载合成的pdf文件
			OutputStream out = null;
			FileInputStream in = null;
			try
			{
				in = new FileInputStream(file);
				fileName = fileName + ".pdf";
				response.reset();
				// 获得请求头中的User-Agent
				String agent = request.getHeader("User-Agent").toUpperCase();
				//解决ie下载时文件名乱码的问题
				String filename;
				if (agent.contains("MSIE") || agent.contains("TRIDENT") || agent.contains("EDGE"))
				{
					filename = URLEncoder.encode(fileName, "utf-8");
				}
				else
				{
					filename = new String(fileName.getBytes("utf-8"), "ISO8859-1");
				}
				response.setHeader("Content-Disposition", "attachment;fileName=" + filename);
				int len;
				byte[] buffer = new byte[1024];
				out = response.getOutputStream();
				while ((len = in.read(buffer)) > 0)
				{
					out.write(buffer, 0, len);
				}
				FileUtil.deleteFile(tmpPath); // 删除临时文件夹的所有文件,包括临时文件夹
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
			finally
			{
				try
				{
					if (null != out)
					{
						out.close();
					}
					if (null != in)
					{
						in.close();
					}
				}
				catch (IOException var3)
				{
					var3.printStackTrace();
				}
			}
		}

		return null;
	}
}
