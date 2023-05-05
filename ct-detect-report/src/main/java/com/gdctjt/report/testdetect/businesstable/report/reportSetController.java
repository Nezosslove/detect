package com.gdctjt.report.testdetect.businesstable.report;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ReflectUtil;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.originalrecordexport.IOriginalRecordExportFeign;
import com.gdctjt.feign.backstage.originalrecordexport.OriginalRecordExportVO;
import com.gdctjt.feign.backstage.originalrecordexport.ReviseRecordVO;
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.feign.upload.file.IFileFeign;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import com.gdctjt.report.core.constants.BusinessTableEnum;
import com.gdctjt.report.core.constants.DetectConstant;
import com.gdctjt.report.core.util.ExpertUtil;
import com.gdctjt.report.core.util.FileUtil;
import com.gdctjt.report.properties.PathProperties;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.ICulvertTechnicalStatusRowService;
import com.gdctjt.report.testdetect.businesstable.recordreview.IRecordReviewService;
import com.gdctjt.report.testdetect.businesstable.recordreview.RecordReview;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.report.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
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
	private final ICulvertTechnicalStatusRowService culvertTechnicalStatusRowService;
	private final IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService;
	private final ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService;
	private final IFileFeign fileFeign;
	private final IOriginalRecordExportFeign originalRecordExportFeign;

	@GetMapping(value = "/generalPdfFile")
	@ApiOperation(value = "生成pdf文件")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "原始记录导出id", paramType = "query")})
	public RestResult generalPdfFile(@RequestParam("id") String id, @RequestParam("employeeNumber") String employeeNumber, @ApiIgnore HttpServletRequest request, @ApiIgnore HttpServletResponse response)
	{
		RestResult<OriginalRecordExportVO> restResult = originalRecordExportFeign.getByTaskRegisterId(id);
		OriginalRecordExportVO originalRecordExportVO = (OriginalRecordExportVO)restResult.getData();
		OriginalRecordExport export = new OriginalRecordExport();
		BeanUtil.copyProperties(originalRecordExportVO,export);
		//OriginalRecordExport export = originalRecordExportService.getOne(id);
//		TaskRegister taskRegister = taskRegisterService.getOne(export.getTaskRegisterId());
		//List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterIdAndStatusOrderByRecordCode(export.getTaskRegisterId(), DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
		List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterIdOrderByRecordCode(id);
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
				cxt.setParamValue("id", id);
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
		for(int j=0;j<recordReviewTableList.size();j++)
		{
			String name = BusinessTableEnum.getDescription(recordReviewTableList.get(j).getType());

			String reportFile = pathProperties.getReportPath() + File.separator + name + ".rpx";
			Context cxt = new Context();
			try
			{

				Object object = recordReviewService.findByClassNameAndId(recordReviewTableList.get(j).getType(),recordReviewTableList.get(j).getObjId());
				cxt.setParamValue("id", recordReviewTableList.get(j).getObjId());
				cxt.setParamValue("employeeNumber", employeeNumber);
				String exportFile = tmpPath  + "/report-" + IdUtil.simpleUUID() + ".pdf";
				if(Util.blank.isNotBlank(object))
				{
					Class<Object> aClass = ClassUtil.getClass(object);
					// 判断是否为行表
					if (Util.blank.isNotBlank(BusinessTableEnum.getRowTotal(recordReviewTableList.get(j).getType())) && ReflectUtil.hasField(aClass, "totalPage"))
					{
						Integer totalPage = (Integer) ReflectUtil.getFieldValue(object, "totalPage");
						if (Util.blank.isNotBlank(totalPage))
						{
							for (int i = 0; i < totalPage; i++)
							{
								Context context = new Context();
								ReportDefine rdTotalPage = (ReportDefine) ReportUtils.read(reportFile);
								exportFile = tmpPath  + "/report-" + IdUtil.simpleUUID() + ".pdf";
								context.setParamValue("pageNo", i+1);
								context.setParamValue("id", recordReviewTableList.get(j).getObjId());
								context.setParamValue("employeeNumber", employeeNumber);
								// 构造报表引擎
								Engine engine = new Engine(rdTotalPage, context);
								// 运算报表
								IReport iReport = engine.calc();
								// 导出为分页的PDF
								ReportExporter re = new ReportExporter(exportFile, ReportExporter.EXPORT_PDF_PAGE_TEXT);
								re.export(iReport);
								filePaths.add(exportFile);
							}
						}
						//行表附图
						List<String> sessionIdList = new ArrayList<>();
						List<String> idList = new ArrayList<>();
						if(recordReviewTableList.get(j).getType().equals("CulvertTechnicalStatus"))
						{
							List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = this.culvertTechnicalStatusRowService.findByRowParentId(recordReviewTableList.get(j).getObjId());
							List<String> imgListId = culvertTechnicalStatusRowList.stream().map(CulvertTechnicalStatusRow::getImgSessionId).collect(Collectors.toList());
							List<String> photoListId = culvertTechnicalStatusRowList.stream().map(CulvertTechnicalStatusRow::getPhotoSessionId).collect(Collectors.toList());
							sessionIdList.addAll(imgListId);
							sessionIdList.addAll(photoListId);

						}
						if(recordReviewTableList.get(j).getType().equals("TunnelTechnicalStatus"))
						{
							List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = this.tunnelTechnicalStatusRowService.findByRowParentId(recordReviewTableList.get(j).getObjId());
							List<String> imgListId = tunnelTechnicalStatusRowList.stream().map(TunnelTechnicalStatusRow::getImgSessionId).collect(Collectors.toList());
							List<String> photoListId = tunnelTechnicalStatusRowList.stream().map(TunnelTechnicalStatusRow::getPhotoSessionId).collect(Collectors.toList());
							sessionIdList.addAll(imgListId);
							sessionIdList.addAll(photoListId);
						}
						if(recordReviewTableList.get(j).getType().equals("BridgeTechnicalCondition"))
						{
							List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = this.bridgeTechnicalConditionRowService.findByRowParentId(recordReviewTableList.get(j).getObjId());
							List<String> imgListId = bridgeTechnicalConditionRowList.stream().map(BridgeTechnicalConditionRow::getPictureSessionId).collect(Collectors.toList());
							List<String> photoListId = bridgeTechnicalConditionRowList.stream().map(BridgeTechnicalConditionRow::getPhotoSessionId).collect(Collectors.toList());
							sessionIdList.addAll(imgListId);
							sessionIdList.addAll(photoListId);
						}

						RestResult<List<AttachmentVO>> result = fileFeign.findBySessionIds(String.join(",", sessionIdList));
						List<AttachmentVO> attachmentVOList = new ArrayList<>();
						if(RestCode.FAILURE.getCode()!=result.getCode())
						{
							attachmentVOList = result.getData();
						}
						for(AttachmentVO attachment:attachmentVOList)
						{
//							String ids = attachment.getSessionId()+"-"+attachment.getId();
							idList.add(attachment.getId());
						}
						//每四张图作为一页
						//sum总页数
						int sum = 0;
						if(idList.size()%4==0) {
							sum = idList.size()/4;
						}
						else
						{
							sum = idList.size()/4 +1;
						}
						for(int num =1;num<=idList.size();num++)
						{
							//pageNo第几页
							int pageNo = ((num-1)/4)+1;
							if(num%4==0)
							{
								String reportFileImg = pathProperties.getReportPath() + File.separator + name + "（附图）.rpx";
								String exportFileImg = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
								Context cxtImg = new Context();
								ReportDefine rdImg = (ReportDefine) ReportUtils.read(reportFileImg);
								cxtImg.setParamValue("id", recordReviewTableList.get(j).getObjId());
								cxtImg.setParamValue("id1", idList.get(num-4));
								cxtImg.setParamValue("id2", idList.get(num-3));
								cxtImg.setParamValue("id3", idList.get(num-2));
								cxtImg.setParamValue("id4", idList.get(num-1));
								cxtImg.setParamValue("pageNo", pageNo);
								cxtImg.setParamValue("totalPage", sum);
								// 构造报表引擎
								Engine engineImg = new Engine(rdImg, cxtImg);
								// 运算报表
								IReport iReportImg = engineImg.calc();
								// 导出为分页的PDF
								ReportExporter reImg = new ReportExporter(exportFileImg, ReportExporter.EXPORT_PDF);
								reImg.export(iReportImg);
								File fileImg = new File(exportFileImg);
								filePaths.add(exportFileImg);
							}
							else if(num%4==1&&num==idList.size())
							{
								String reportFileImg = pathProperties.getReportPath() + File.separator + name + "（附图）.rpx";
								String exportFileImg = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
								Context cxtImg = new Context();
								ReportDefine rdImg = (ReportDefine) ReportUtils.read(reportFileImg);
								cxtImg.setParamValue("id", recordReviewTableList.get(j).getObjId());
								cxtImg.setParamValue("id1", idList.get(num-1));
								cxtImg.setParamValue("id2", null);
								cxtImg.setParamValue("id3", null);
								cxtImg.setParamValue("id4", null);
								cxtImg.setParamValue("pageNo", pageNo);
								cxtImg.setParamValue("totalPage", sum);
								// 构造报表引擎
								Engine engineImg = new Engine(rdImg, cxtImg);
								// 运算报表
								IReport iReportImg = engineImg.calc();
								// 导出为分页的PDF
								ReportExporter reImg = new ReportExporter(exportFileImg, ReportExporter.EXPORT_PDF);
								reImg.export(iReportImg);
								File fileImg = new File(exportFileImg);
								filePaths.add(exportFileImg);
							}
							else if(num%4==2&&num==idList.size())
							{
								String reportFileImg = pathProperties.getReportPath() + File.separator + name + "（附图）.rpx";
								String exportFileImg = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
								Context cxtImg = new Context();
								ReportDefine rdImg = (ReportDefine) ReportUtils.read(reportFileImg);
								cxtImg.setParamValue("id", recordReviewTableList.get(j).getObjId());
								cxtImg.setParamValue("id1", idList.get(num-2));
								cxtImg.setParamValue("id2", idList.get(num-1));
								cxtImg.setParamValue("id3", null);
								cxtImg.setParamValue("id4", null);
								cxtImg.setParamValue("pageNo", pageNo);
								cxtImg.setParamValue("totalPage", sum);
								// 构造报表引擎
								Engine engineImg = new Engine(rdImg, cxtImg);
								// 运算报表
								IReport iReportImg = engineImg.calc();
								// 导出为分页的PDF
								ReportExporter reImg = new ReportExporter(exportFileImg, ReportExporter.EXPORT_PDF);
								reImg.export(iReportImg);
								File fileImg = new File(exportFileImg);
								filePaths.add(exportFileImg);
							}
							else if(num%4==3&&num==idList.size())
							{
								String reportFileImg = pathProperties.getReportPath() + File.separator + name + "（附图）.rpx";
								String exportFileImg = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
								Context cxtImg = new Context();
								ReportDefine rdImg = (ReportDefine) ReportUtils.read(reportFileImg);
								cxtImg.setParamValue("id", recordReviewTableList.get(j).getObjId());
								cxtImg.setParamValue("id1", idList.get(num-3));
								cxtImg.setParamValue("id2", idList.get(num-2));
								cxtImg.setParamValue("id3", idList.get(num-1));
								cxtImg.setParamValue("id4", null);
								cxtImg.setParamValue("pageNo", pageNo);
								cxtImg.setParamValue("totalPage", sum);
								// 构造报表引擎
								Engine engineImg = new Engine(rdImg, cxtImg);
								// 运算报表
								IReport iReportImg = engineImg.calc();
								// 导出为分页的PDF
								ReportExporter reImg = new ReportExporter(exportFileImg, ReportExporter.EXPORT_PDF);
								reImg.export(iReportImg);
								File fileImg = new File(exportFileImg);
								filePaths.add(exportFileImg);
							}
						}

					}
					else
					{
						ReportDefine rd = (ReportDefine) ReportUtils.read(reportFile);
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
					ReportDefine rd = (ReportDefine) ReportUtils.read(reportFile);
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

			//修改痕迹
			if(Util.blank.isNotBlank(export))
			{
				RestResult<List<ReviseRecordVO>> restResult1 = originalRecordExportFeign.getReviseRecord(recordReviewTableList.get(j).getRecordReviewId());
				List<ReviseRecordVO> reviseRecordVOList = restResult1.getData();
				if(j<recordReviewTableList.size()-1)
				{
					String id1 =  recordReviewTableList.get(j).getRecordReviewId();
					String id2 =  recordReviewTableList.get(j+1).getRecordReviewId();
					if(!id1.equals(id2))
					{
						if(Util.blank.isNotBlank(reviseRecordVOList))
						{
							String reportFileRevise = pathProperties.getReportPath() + File.separator + "修改痕迹.rpx";
							String exportFileRevise = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
							Context cxtRevise = new Context();
							try
							{
								ReportDefine rd = (ReportDefine) ReportUtils.read(reportFileRevise);
								cxtRevise.setParamValue("id", recordReviewTableList.get(j).getRecordReviewId());
								// 构造报表引擎
								Engine engine = new Engine(rd, cxtRevise);
								// 运算报表
								IReport iReport = engine.calc();
								// 导出为分页的PDF
								ReportExporter re = new ReportExporter(exportFileRevise, ReportExporter.EXPORT_PDF_PAGE_TEXT);
								re.export(iReport);
								File file = new File(exportFileRevise);
								filePaths.add(exportFileRevise);
							} catch (Throwable e)
							{
								e.printStackTrace();
							}
						}
					}
				}
				else
				{
					if(Util.blank.isNotBlank(reviseRecordVOList))
					{
						String reportFileRevise = pathProperties.getReportPath() + File.separator + "修改痕迹.rpx";
						String exportFileRevise = tmpPath + "/report-" + IdUtil.simpleUUID() + ".pdf";
						Context cxtRevise = new Context();
						try
						{
							ReportDefine rd = (ReportDefine) ReportUtils.read(reportFileRevise);
							cxtRevise.setParamValue("id", recordReviewTableList.get(j).getRecordReviewId());
							// 构造报表引擎
							Engine engine = new Engine(rd, cxtRevise);
							// 运算报表
							IReport iReport = engine.calc();
							// 导出为分页的PDF
							ReportExporter re = new ReportExporter(exportFileRevise, ReportExporter.EXPORT_PDF_PAGE_TEXT);
							re.export(iReport);
							File file = new File(exportFileRevise);
							filePaths.add(exportFileRevise);
						} catch (Throwable e)
						{
							e.printStackTrace();
						}
					}
				}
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
