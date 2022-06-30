package com.gdctjt.report.testdetect.businesstable.report;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.minio.FileDTO;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.feign.upload.minio.MinioDTO;
import com.gdctjt.report.core.constants.ReportTypeEnum;
import com.gdctjt.report.core.util.ExpertUtil;
import com.gdctjt.report.properties.PathProperties;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.report.testdetect.businesstable.taskregister.ITaskRegisterService;
import com.gdctjt.report.testdetect.businesstable.taskregister.TaskRegister;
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

import javax.servlet.ServletContext;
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

	@GetMapping(value = "/generalPdfFile")
	@ApiOperation(value = "生成pdf文件")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", paramType = "query")})
	public RestResult generalPdfFile(@RequestParam("id") String id)
	{
		List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterId(id);
		List<String> recordReviewIdList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList =  recordReviewTableService.findByRecordReviewIdIn(recordReviewIdList);
		List<String> filePaths = new ArrayList<>();
		// 临时路径
		String tmpPath = pathProperties.getTmpPath() + File.separator + id ;
		for(RecordReviewTable recordReviewTable:recordReviewTableList)
		{
			String name = "";
			if(ReportTypeEnum.BRIDGETECHNICALCONDITIONSCHEDULE.getValue().equals(recordReviewTable.getType()))
			{
				//桥梁技术状况试验检测记录表（附图）.rpx
				name = ReportTypeEnum.BRIDGETECHNICALCONDITIONSCHEDULE.getDescription();
			}
			else if(ReportTypeEnum.BRIDGETECHNICALCONDITION.getValue().equals(recordReviewTable.getType()))
			{
				//桥梁技术状况试验检测记录表.rpx
				name = ReportTypeEnum.BRIDGETECHNICALCONDITION.getDescription();
			}
			else if(ReportTypeEnum.SOILLIMITMOISTURE.getValue().equals(recordReviewTable.getType()))
			{
				//土的界限含水率试验检测表（液塑限联合测定仪法）.rpx
				name = ReportTypeEnum.SOILLIMITMOISTURE.getDescription();
			}
			else if(ReportTypeEnum.CEMENTWATERCONDENSE.getValue().equals(recordReviewTable.getType()))
			{
				//水泥标准稠度用水量、凝结时间试验检测记录表.rpx
				name = ReportTypeEnum.CEMENTWATERCONDENSE.getDescription();
			}
			else if(ReportTypeEnum.TUNNELTECHNICALSTATUS.getValue().equals(recordReviewTable.getType()))
			{
				//隧道技术状况试验检测记录表.rpx
				name = ReportTypeEnum.TUNNELTECHNICALSTATUS.getDescription();
			}
			else if(ReportTypeEnum.TUNNELTECHNICALSTATUSIMG.getValue().equals(recordReviewTable.getType()))
			{
				//隧道技术状况试验检测记录表（附图）.rpx
				name = ReportTypeEnum.TUNNELTECHNICALSTATUSIMG.getDescription();
			}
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
