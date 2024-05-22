package com.gdctjt.backstage.testdetect.inspectionreport;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.plugin.table.HackLoopTableRenderPolicy;
import com.deepoove.poi.policy.TableRenderPolicy;
import com.deepoove.poi.xwpf.NiceXWPFDocument;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.minio.MinioConfig;
import com.gdctjt.backstage.core.service.IExportService;
import com.gdctjt.backstage.properties.PathProperties;
import com.gdctjt.backstage.testdetect.boardset.BoardSet;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfo;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoRepository;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.IBridgeInfoService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRowRepository;
import com.gdctjt.backstage.testdetect.document.Document;
import com.gdctjt.backstage.testdetect.document.IDocumentService;
import com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail.InspectionReportDetail;
import com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail.InspectionReportDetailRepository;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.attachment.IAttachmentFeign;
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.feign.upload.file.IFileFeign;
import com.gdctjt.feign.upload.minio.IMinioFeign;
import io.minio.MinioClient;
import io.swagger.annotations.*;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 桥梁检测报告管理模块Controller
 * @author qianxinghui
 * @date 2022/6/29 14:06
 */
@Validated
@RestController
@RequestMapping("/testdetect/inspectionreport")
@AllArgsConstructor
@Api(value = "桥梁检测报告管理模块",tags = "桥梁检测报告管理模块")
public class InspectionReportController extends BackController<InspectionReport>
{
	private final IInspectionReportService inspectionReportService;

	private final InspectionReportDetailRepository inspectionReportDetailRepository;

	private final IProjectRegisterService projectRegisterService;

	private final BridgeInfoRepository bridgeInfoRepository;

	private final PathProperties pathProperties;

	private final IMinioFeign minioFeign;
	private final MinioClient minioClient;
	private final MinioConfig minioConfig;
	private final IAttachmentFeign attachmentFeign;
	@Autowired
	private IExportService exportService;

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "name", value = "报告名称"),
			@ApiImplicitParam(name = "projectName", value = "模块"),
			@ApiImplicitParam(name = "status", value = "报告生成状态")})
	public RestPageResult listJson(String name, String projectName, String status,GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("sortOrder");
		}
		Page<InspectionReport> page = inspectionReportService.listJson(name, projectName, status,buildPageRequest(gridPageInfo));
		for(InspectionReport inspectionReport:page.getContent())
		{
			if("生成失败".equals(inspectionReport.getStatus()))
			{
				inspectionReport.getShowTableBtns().add("generate");
				inspectionReport.getShowTableBtns().add("edit");
			}
			else if("已生成".equals(inspectionReport.getStatus()))
			{
				inspectionReport.getShowTableBtns().add("downLoad");
				inspectionReport.getShowTableBtns().add("generate");
				inspectionReport.getShowTableBtns().add("edit");
			}
		}
		//试验检测数据状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		return toList(page, fieldNameAndDictValueMap);
	}


	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody InspectionReport inspectionReport)
	{
		inspectionReport.setStatus("生成中");
		BridgeInfo bridgeInfo = this.bridgeInfoRepository.findByTaskRegisterId(inspectionReport.getTaskId());
		if(Util.blank.isNotBlank(bridgeInfo))
		{
			inspectionReport.setBridgeInfoId(bridgeInfo.getId());
		}
		inspectionReportService.saveOrUpdate(inspectionReport);
		List<InspectionReportDetail> inspectionReportDetailList = inspectionReport.getInspectionReportDetailList();
		for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailList)
		{
			inspectionReportDetail.setInspectionReportId(inspectionReport.getId());
		}
		inspectionReportDetailRepository.saveAll(inspectionReportDetailList);
		return toAddEdit(inspectionReport);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		InspectionReport inspectionReport = new InspectionReport();
//		List<InspectionReportDetail> inspectionReportDetailList = new ArrayList<>();
//		inspectionReport.setInspectionReportDetailList(inspectionReportDetailList);
		List<ProjectRegister> projectRegisterList = this.projectRegisterService.findAllByRangDeptIdList(this.getDeptIds());
		Map<String,Object> map = new HashMap<>();
		map.put("projectRegisterList",projectRegisterList);
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("partName")));
		return toAddEditExt(inspectionReport,map);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "查看")
	@Ignore
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		Map<String,Object> map  = new HashMap<>();
		InspectionReport inspectionReport = inspectionReportService.getOne(id);
		List<InspectionReportDetail> inspectionReportDetailList = this.inspectionReportDetailRepository.findByInspectionReportIdAndDelFlagOrderBySortOrder(id, Constant.operate.YES);
		inspectionReport.setInspectionReportDetailList(inspectionReportDetailList);
		List<ProjectRegister> projectRegisterList = this.projectRegisterService.findAllByRangDeptIdList(this.getDeptIds());
		map.put("projectRegisterList",projectRegisterList);
		return toShowExt(inspectionReport,map);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		Map<String,Object> map  = new HashMap<>();
		InspectionReport inspectionReport = inspectionReportService.getOne(id);
		List<InspectionReportDetail> inspectionReportDetailList = this.inspectionReportDetailRepository.findByInspectionReportIdAndDelFlagOrderBySortOrder(id, Constant.operate.YES);
		inspectionReport.setInspectionReportDetailList(inspectionReportDetailList);
		List<ProjectRegister> projectRegisterList = this.projectRegisterService.findAllByRangDeptIdList(this.getDeptIds());
		map.put("projectRegisterList",projectRegisterList);
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("partName")));
		return toAddEditExt(inspectionReport,map);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "ids", value = "ids", required = true)
	})
	public RestResult remove(@RequestBody @NotNull List<String> ids)
	{
		inspectionReportService.removeByIds(ids);
		return  toOpSuccess();
	}

	@PostMapping("/export")
	@ApiOperation(value = "导出报告word文件",produces="application/octet-stream")
	public RestResult export(@ApiParam(value="id") String id, HttpServletResponse response) throws Exception
	{
		// 参数校验
		if(Util.blank.isBlank(id))
		{
			return new RestResult(RestCode.INVALID_PARAM.getCode(),"参数id为空");
		}

		// 读取数据源
		Map<String,Object> data = this.inspectionReportService.getDetail(id);
		InspectionReport inspectionReport = inspectionReportService.getOne(id);
		inspectionReport.setStatus("生成中");
		inspectionReportService.saveOrUpdate(inspectionReport);
		// 生成word文件
		String templateFile = pathProperties.getTemplatePath() + "/inspectionReportTemplate.docx";

		String targetDirectory = Util.fileUtil.getFilePath();
		// 文件名=项目简称+模块名称+巡视编号
		String targetFileName = inspectionReport.getName()+".docx";
		String targetFileFullPath = targetDirectory + File.separator + targetFileName;
		HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
		Configure config1 = Configure.newBuilder().bind("bridgeTechnicalConditionRowScaleList", policy).build();
		XWPFTemplate template = XWPFTemplate.compile(templateFile,config1).render(data);
		NiceXWPFDocument document = template.getXWPFDocument();
		// 页脚
		exportService.createFooter(document);
		FileOutputStream out = new FileOutputStream(targetFileFullPath);
		template.write(out);
		out.flush();
		out.close();
		template.close();

		String sessionId = IdUtil.fastSimpleUUID();
		inspectionReport.setSessionId(sessionId);
		inspectionReport.setStatus("已生成");
		inspectionReportService.saveOrUpdate(inspectionReport);
		uploadFile("docx",targetFileFullPath,targetFileName,sessionId,new Date());

		return null;
	}


	/**
	 * 将文件上传到minio服务器
	 * @author leiyunhong
	 * @date 2021-07-05 16:40:30
	 * @param suffixFileName 文件后缀
	 * @param filePath 文件路径
	 * @param fileName 文件名称
	 * @param sessionId 附件关联id
	 * @param uploadTime 上传时间
	 */
	@SuppressWarnings("deprecation")
	private RestResult uploadFile(String suffixFileName, String filePath, String fileName, String sessionId, Date uploadTime)
	{
		List<AttachmentVO> attachmentVOList = new ArrayList<>();
		FileInputStream inputStream = null;
		try
		{
			if (StrUtil.endWith(filePath, suffixFileName) && FileUtil.exist(filePath))
			{
				AttachmentVO attachmentVO = new AttachmentVO();
				// minio上传文件
				File file = new File(filePath);
				inputStream = new FileInputStream(file);
				String bucketName = minioConfig.getBucketName();
				String objectName = "file-" + IdUtil.fastSimpleUUID() + "." + suffixFileName;
				this.minioClient.putObject(bucketName, objectName, inputStream, inputStream.available(), "application/octet-stream");
				// 上传时间
				attachmentVO.setUploadTime(uploadTime);
				// 上传后的文件名
				attachmentVO.setFileName(objectName);
				// 文件大小
				attachmentVO.setFileSize(file.length());
				// 文件类型
				attachmentVO.setFileType(suffixFileName);
				// 原文件名
				attachmentVO.setOriginalFileName(fileName);
				// 文件存储节点
				attachmentVO.setBucketName(bucketName);
				// 相关联sessionId
				attachmentVO.setSessionId(sessionId);
				// 状态status
				attachmentVO.setStatus(Constant.file.FILE_FINISHED);
				// 确认标识
				attachmentVO.setConfirmFlag(Constant.operate.YES);
				attachmentVOList.add(attachmentVO);
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if (inputStream != null)
			{
				try
				{
					inputStream.close();
				}
				catch (IOException e)
				{
					e.printStackTrace();
				}
			}
		}
		// 发送附件信息到upload服务，保存附件信息，排除minioDTO中多余字段
		SimplePropertyPreFilter filter = new SimplePropertyPreFilter(AttachmentVO.class);
		filter.getExcludes().add("url");
		filter.getExcludes().add("name");
		filter.getExcludes().add("bytes");
		String newAttachmentDtoListJson = JSONObject.toJSONString(attachmentVOList, filter);
		return attachmentFeign.saveOrUpdateAttachmentList(newAttachmentDtoListJson);
	}

	

}
