package com.gdctjt.backstage.testdetect.inspectionreport;

import cn.afterturn.easypoi.entity.ImageEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.deepoove.poi.XWPFTemplate;
import com.deepoove.poi.config.Configure;
import com.deepoove.poi.data.*;
import com.deepoove.poi.data.style.RowStyle;
import com.deepoove.poi.plugin.table.HackLoopTableRenderPolicy;
import com.deepoove.poi.xwpf.NiceXWPFDocument;
import com.gdctjt.backstage.core.minio.MinioConfig;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.service.IExportService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.properties.PathProperties;
import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.BridgeDetectHistory;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.IBridgeInfoService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.BridgeStructureAbutment;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.BridgeStructureBasics;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.BridgeStructureDeckPaving;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.BridgeStructureExpansionJoint;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.BridgeStructureKingpost;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.BridgeStructurePier;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.BridgeStructureSupport;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatusVO;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.IBridgeTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRowRepository;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.inspectionreport.cellrenderdatagroup.CellRenderDataGroupVO;
import com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail.InspectionReportDetail;
import com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail.InspectionReportDetailRepository;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.projectregisterdept.IProjectRegisterDeptService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.attachment.IAttachmentFeign;
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.feign.upload.file.IFileFeign;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 文件管理接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class InspectionReportService extends BackService<InspectionReport> implements IInspectionReportService
{

	private final ITaskRegisterService taskRegisterService;
	private final IBridgeInfoService bridgeInfoService;
	private final IProjectRegisterService projectRegisterService;
	private final IRecordReviewService recordReviewService;
	private final IBridgeTechnicalStatusService bridgeTechnicalStatusService;
	private final IBridgeTechnicalConditionService bridgeTechnicalConditionService;
	private final IProjectRegisterDeptService projectRegisterDeptService;
	private final IDetectUserService detectUserService;
	private final BridgeTechnicalConditionRowRepository bridgeTechnicalConditionRowRepository;
	private final IFileFeign fileFeign;
	private final InspectionReportDetailRepository inspectionReportDetailRepository;
	private final PathProperties pathProperties;
	@Autowired
	private IExportService exportService;
	private final MinioClient minioClient;
	private final MinioConfig minioConfig;
	private final IAttachmentFeign attachmentFeign;
	private final IRecordReviewTableService recordReviewTableService;


	@Override
	public Page<InspectionReport> listJson(String name, String projectName, String status, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		List<String> statusList = StrUtil.split(status, StrUtil.COMMA);
		String search = "";
		//查询条件：报告名称
		if (Util.blank.isNotBlank(name))
		{
			condition.append("name like '%").append(name.trim()).append("%' and ");
		}
		//查询条件：projectName
		if (Util.blank.isNotBlank(projectName))
		{
			condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
		}
		//查询条件：报告生成状态
		if (Util.blank.isNotBlank(status))
		{
			condition.append("status in ('").append(StrUtil.join("','", statusList)).append("') and ");
		}

		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	//集合平铺
	private String listConvertToString(List<String> list)
	{
		//每个字符串前后补”’“
		List<String> tmp = list.stream().map(s-> "'" + s + "'").collect(Collectors.toList());
		//把集合平铺前后补圆括号(如若为空返回空集合)
		String res = Util.blank.isNotBlank(tmp) ? tmp.stream().collect(Collectors.joining(",", "(", ")")) : "('')";
		return res;
	}

	@Override
	@Async
	public Map<String,Object> getDetail(String id) throws IOException,Exception
	{
		Map<String,Object> data = new HashMap<>();
		//报告
		InspectionReport inspectionReport = this.getOne(id);
		try {
			int photoNo = 1;
			data.put("inspectionReport",inspectionReport);
			SimpleDateFormat format = new SimpleDateFormat("yyyy年MM月dd日");
			String patrolTime = format.format(inspectionReport.getCreateDate());
			data.put("patrolTime",patrolTime);
			ProjectRegister project = projectRegisterService.getOne(inspectionReport.getProjectId());
			Map<String,String> map = this.projectRegisterDeptService.getProjcetRegisterDeptInfo(inspectionReport.getProjectId());
			project.setDeptIds(map.getOrDefault("deptIds",""));
			project.setDeptNames(map.getOrDefault("deptNames",""));
			data.put("project",project);
			List<String> taskRegisterIdList = Arrays.asList(inspectionReport.getTaskRegisterId().split(","));
			List<TaskRegister> taskRegisterList = this.taskRegisterService.findByIdIn(taskRegisterIdList);
			data.put("taskRegisterList",taskRegisterList);
			List<RecordReview> recordReviewList =  recordReviewService.findByTaskRegisterIdIn(taskRegisterIdList);
			List<String> recordReviewIdList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
			List<BridgeTechnicalStatus> bridgeTechnicalStatusList = this.bridgeTechnicalStatusService.findByRecordReviewIdIn(recordReviewIdList);
			List<BridgeTechnicalCondition>	bridgeTechnicalConditionList = 	this.bridgeTechnicalConditionService.findByRecordReviewIdIn(recordReviewIdList);
			List<DetectUser> detectUserList = this.detectUserService.getByRecordReviewIdIn(recordReviewIdList);
			List<String> detectUserNameList = detectUserList.stream().map(DetectUser::getUserName).collect(Collectors.toList());
			detectUserNameList=detectUserNameList.stream()
					.distinct()
					.collect(Collectors.toList());
			Set<String> detectDate =  new HashSet<>();
			BridgeTechnicalStatusVO bridgeTechnicalStatusNew = new BridgeTechnicalStatusVO();
			if(Util.blank.isNotBlank(bridgeTechnicalStatusList))
			{
				BeanUtil.copyProperties(bridgeTechnicalStatusList.get(0), bridgeTechnicalStatusNew);
				bridgeTechnicalStatusNew.setNumRow8(0);
				bridgeTechnicalStatusNew.setNumRow9(0);
				bridgeTechnicalStatusNew.setNumRow10(0);
				bridgeTechnicalStatusNew.setNumRow11(0);
				bridgeTechnicalStatusNew.setNumRow12(0);
				bridgeTechnicalStatusNew.setNumRow13(0);
				bridgeTechnicalStatusNew.setNumRow14(0);
				bridgeTechnicalStatusNew.setNumRow15(0);
				bridgeTechnicalStatusNew.setNumRow16(0);
				bridgeTechnicalStatusNew.setNumRow17(0);
				bridgeTechnicalStatusNew.setNumRow18(0);
				bridgeTechnicalStatusNew.setNumRow19(0);
				bridgeTechnicalStatusNew.setNumRow20(0);
			}

			for(BridgeTechnicalStatus bridgeTechnicalStatus:bridgeTechnicalStatusList)
			{
//			bridgeTechnicalStatusNew.setNumRow1(bridgeTechnicalStatusNew.getNumRow1().add(bridgeTechnicalStatus.getNumRow1()));
//			bridgeTechnicalStatusNew.setNumRow2(bridgeTechnicalStatusNew.getNumRow2().add(bridgeTechnicalStatus.getNumRow2()));
//			bridgeTechnicalStatusNew.setNumRow3(bridgeTechnicalStatusNew.getNumRow3().add(bridgeTechnicalStatus.getNumRow3()));
//			bridgeTechnicalStatusNew.setNumRow4(bridgeTechnicalStatusNew.getNumRow4().add(bridgeTechnicalStatus.getNumRow4()));
//			bridgeTechnicalStatusNew.setNumRow5(bridgeTechnicalStatusNew.getNumRow5().add(bridgeTechnicalStatus.getNumRow5()));
//			bridgeTechnicalStatusNew.setNumRow6(bridgeTechnicalStatusNew.getNumRow6().add(bridgeTechnicalStatus.getNumRow6()));
//			bridgeTechnicalStatusNew.setNumRow7(bridgeTechnicalStatusNew.getNumRow7().add(bridgeTechnicalStatus.getNumRow7()));
				bridgeTechnicalStatusNew.setNumRow8(bridgeTechnicalStatusNew.getNumRow8()+bridgeTechnicalStatus.getNumRow8().intValue());
				bridgeTechnicalStatusNew.setNumRow9(bridgeTechnicalStatusNew.getNumRow9()+(bridgeTechnicalStatus.getNumRow9()).intValue());
				bridgeTechnicalStatusNew.setNumRow10(bridgeTechnicalStatusNew.getNumRow10()+(bridgeTechnicalStatus.getNumRow10()).intValue());
				bridgeTechnicalStatusNew.setNumRow11(bridgeTechnicalStatusNew.getNumRow11()+(bridgeTechnicalStatus.getNumRow11()).intValue());
				bridgeTechnicalStatusNew.setNumRow12(bridgeTechnicalStatusNew.getNumRow12()+(bridgeTechnicalStatus.getNumRow12()).intValue());
				bridgeTechnicalStatusNew.setNumRow13(bridgeTechnicalStatusNew.getNumRow13()+(bridgeTechnicalStatus.getNumRow13()).intValue());
				bridgeTechnicalStatusNew.setNumRow14(bridgeTechnicalStatusNew.getNumRow14()+(bridgeTechnicalStatus.getNumRow14()).intValue());
				bridgeTechnicalStatusNew.setNumRow15(bridgeTechnicalStatusNew.getNumRow15()+(bridgeTechnicalStatus.getNumRow15()).intValue());
				bridgeTechnicalStatusNew.setNumRow16(bridgeTechnicalStatusNew.getNumRow16()+(bridgeTechnicalStatus.getNumRow16()).intValue());
				bridgeTechnicalStatusNew.setNumRow17(bridgeTechnicalStatusNew.getNumRow17()+(bridgeTechnicalStatus.getNumRow17()).intValue());
				bridgeTechnicalStatusNew.setNumRow18(bridgeTechnicalStatusNew.getNumRow18()+(bridgeTechnicalStatus.getNumRow18()).intValue());
				bridgeTechnicalStatusNew.setNumRow19(bridgeTechnicalStatusNew.getNumRow19()+(bridgeTechnicalStatus.getNumRow19()).intValue());
				bridgeTechnicalStatusNew.setNumRow20(bridgeTechnicalStatusNew.getNumRow20()+(bridgeTechnicalStatus.getNumRow20()).intValue());
			}
			data.put("bridgeTechnicalStatusNew",bridgeTechnicalStatusNew);
			for(BridgeTechnicalCondition bridgeTechnicalCondition:bridgeTechnicalConditionList)
			{
				if(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectDate()))
				{
					detectDate.add(format.format(bridgeTechnicalCondition.getDetectDate()));
				}
			}
			for(BridgeTechnicalStatus bridgeTechnicalStatus:bridgeTechnicalStatusList)
			{
				if(Util.blank.isNotBlank(bridgeTechnicalStatus.getDetectDate()))
				{
					detectDate.add(format.format(bridgeTechnicalStatus.getDetectDate()));
				}
			}
			List<String> detectDateList = new ArrayList<>(detectDate);
			Collections.sort(detectDateList);
			String detectDateString = String.join(",",detectDateList);
			data.put("detectDateString",detectDateString);
			data.put("detectDateNum",detectDate.size());
			int detectUserNameNum = 0;
			for(String detectUser:detectUserNameList)
			{
				detectUserNameNum++;
				data.put("detectUserName"+detectUserNameNum,detectUser);
			}
			BridgeInfoVO bridgeInfoVO = new BridgeInfoVO();
			if(Util.blank.isNotBlank(inspectionReport.getBridgeInfoId()))
			{
				bridgeInfoVO = this.bridgeInfoService.findById(inspectionReport.getBridgeInfoId());
			}
			data.put("bridgeInfoVO",bridgeInfoVO);

			//桥梁总体照片
			if(Util.blank.isNotBlank(bridgeInfoVO.getBridgeInfo().getBridgeOverallSessionId()))
			{
				List<AttachmentVO> attachmentVOList = fileFeign.findBySessionId(bridgeInfoVO.getBridgeInfo().getBridgeOverallSessionId()).getData();
				double a4Width = 14.63f;
				double a4Height = 24.52f - 2.0f;
				for (int i = 0; i < attachmentVOList.size(); i++)
				{
					AttachmentVO attachmentVO = attachmentVOList.get(i);
					String url = fileFeign.getObjectUrl(attachmentVO.id).getData();
					BufferedImage bufferedImage = ImageIO.read(new URL(url));
					double imageWidth = bufferedImage.getWidth();
					double imageHeight = bufferedImage.getHeight();
					PictureRenderData pictureRenderData1;
					if (imageWidth > imageHeight)
					{
						// 后面减号数据为 图片边距
						double width = a4Width - 1.0f;
						double ratio = width / imageWidth;
						while ((imageHeight * ratio) > (a4Height / 12 * 3))
						{
							width = width - 1.0f;
							ratio = width / imageWidth;
						}

						pictureRenderData1 = Pictures.ofBufferedImage(bufferedImage, PictureType.PNG)
								.sizeInCm( width, imageHeight * ratio).center().create();
					}else {
						double height = (a4Height / 12 * 3);
						double ratio = height / imageHeight;
						// 由于表格中放置图片的空间呈现竖向的矩形，因此还得对照片的宽度进行判断
						while ((imageWidth * ratio) > (a4Width))
						{
							height = height - 1.0f;
							ratio = height / imageHeight;
						}
						pictureRenderData1 = Pictures.ofBufferedImage(bufferedImage, PictureType.PNG)
								.sizeInCm(  imageWidth * ratio, height).center().create();
					}
					data.put("pictureRenderData1",pictureRenderData1);

				}

			}
			//桥梁正面照片
			if(Util.blank.isNotBlank(bridgeInfoVO.getBridgeInfo().getBridgeFrontSessionId()))
			{
				List<AttachmentVO> attachmentVOList = fileFeign.findBySessionId(bridgeInfoVO.getBridgeInfo().getBridgeFrontSessionId()).getData();
				double a4Width = 14.63f;
				double a4Height = 24.52f - 2.0f;
				for (int i = 0; i < attachmentVOList.size(); i++)
				{
					AttachmentVO attachmentVO = attachmentVOList.get(i);
					String url = fileFeign.getObjectUrl(attachmentVO.id).getData();
					BufferedImage bufferedImage = ImageIO.read(new URL(url));
					double imageWidth = bufferedImage.getWidth();
					double imageHeight = bufferedImage.getHeight();
					PictureRenderData pictureRenderData2;
					if (imageWidth > imageHeight)
					{
						// 后面减号数据为 图片边距
						double width = a4Width - 1.0f;
						double ratio = width / imageWidth;
						while ((imageHeight * ratio) > (a4Height / 12 * 3))
						{
							width = width - 1.0f;
							ratio = width / imageWidth;
						}

						pictureRenderData2 = Pictures.ofBufferedImage(bufferedImage, PictureType.PNG)
								.sizeInCm( width, imageHeight * ratio).center().create();
					}else {
						double height = (a4Height / 12 * 3);
						double ratio = height / imageHeight;
						// 由于表格中放置图片的空间呈现竖向的矩形，因此还得对照片的宽度进行判断
						while ((imageWidth * ratio) > (a4Width))
						{
							height = height - 1.0f;
							ratio = height / imageHeight;
						}

						pictureRenderData2 = Pictures.ofBufferedImage(bufferedImage, PictureType.PNG)
								.sizeInCm(  imageWidth * ratio, height).center().create();
					}
					data.put("pictureRenderData2",pictureRenderData2);

				}
			}


			//桥梁结构信息-主梁
			Set<String> bridgeStructureKingpostSet = new HashSet<>();

			for(BridgeStructureKingpost bridgeStructureKingpost:bridgeInfoVO.getBridgeStructureKingpostList())
			{
				bridgeStructureKingpostSet.add(bridgeStructureKingpost.getStructuralForm());
			}
			List<String> bridgeStructureKingpostList = new ArrayList<>(bridgeStructureKingpostSet);
			data.put("bridgeStructureKingpostList",String.join(",",bridgeStructureKingpostList));
			//桥梁结构信息-桥面铺装
			Set<String> bridgeStructureDeckPavingSet = new HashSet<>();
			for(BridgeStructureDeckPaving bridgeStructureDeckPaving:bridgeInfoVO.getBridgeStructureDeckPavingList())
			{
				bridgeStructureDeckPavingSet.add(bridgeStructureDeckPaving.getMaterial());
			}
			List<String> bridgeStructureDeckPavingList = new ArrayList<>(bridgeStructureDeckPavingSet);
			data.put("bridgeStructureDeckPavingList",String.join(",",bridgeStructureDeckPavingList));
			//桥梁结构信息-伸缩缝
			Set<String> bridgeStructureExpansionJointSet = new HashSet<>();
			for(BridgeStructureExpansionJoint bridgeStructureExpansionJoint:bridgeInfoVO.getBridgeStructureExpansionJointList())
			{
				bridgeStructureExpansionJointSet.add(bridgeStructureExpansionJoint.getMaterial());
			}
			List<String> bridgeStructureExpansionJointList = new ArrayList<>(bridgeStructureExpansionJointSet);
			data.put("bridgeStructureExpansionJointList",String.join(",",bridgeStructureExpansionJointList));
			//桥梁结构信息-桥台
			Set<String> bridgeStructureAbutmentSet = new HashSet<>();
			for(BridgeStructureAbutment bridgeStructureAbutment:bridgeInfoVO.getBridgeStructureAbutmentList())
			{
				bridgeStructureAbutmentSet.add(bridgeStructureAbutment.getShape());
			}
			List<String> bridgeStructureAbutmentList = new ArrayList<>(bridgeStructureAbutmentSet);
			data.put("bridgeStructureAbutmentList",String.join(",",bridgeStructureAbutmentList));
			//桥梁结构信息-桥墩
			Set<String> bridgeStructurePierSet = new HashSet<>();
			for(BridgeStructurePier bridgeStructurePier:bridgeInfoVO.getBridgeStructurePierList())
			{
				bridgeStructurePierSet.add(bridgeStructurePier.getShape());
			}
			List<String> bridgeStructurePierList = new ArrayList<>(bridgeStructurePierSet);
			data.put("bridgeStructurePierList",String.join(",",bridgeStructurePierList));
			//桥梁结构信息-基础
			Set<String> bridgeStructureBasicsSet = new HashSet<>();
			for(BridgeStructureBasics bridgeStructureBasics:bridgeInfoVO.getBridgeStructureBasicsList())
			{
				bridgeStructureBasicsSet.add(bridgeStructureBasics.getShape());
			}
			List<String> bridgeStructureBasicsList = new ArrayList<>(bridgeStructureBasicsSet);
			data.put("bridgeStructureBasicsList",String.join(",",bridgeStructureBasicsList));


//
//		@ApiModelProperty(value="桥梁结构信息-锚碇（悬索桥）")
//		List<BridgeStructureAnchorage> bridgeStructureAnchorageList;

			//桥梁结构信息-支座
			Set<String> bridgeStructureSupportSet = new HashSet<>();
			for(BridgeStructureSupport bridgeStructureSupport:bridgeInfoVO.getBridgeStructureSupportList())
			{
				bridgeStructureSupportSet.add(bridgeStructureSupport.getShape());
			}
			List<String> bridgeStructureSupportList = new ArrayList<>(bridgeStructureSupportSet);
			data.put("bridgeStructureSupportList",String.join(",",bridgeStructureSupportList));

			//桥梁检测评定历史
			int bridgeDetectHistoryNum = 0;
			for(BridgeDetectHistory bridgeDetectHistory:bridgeInfoVO.getBridgeDetectHistoryList())
			{
				bridgeDetectHistoryNum++;
				data.put("bridgeEvaluateResult"+bridgeDetectHistoryNum,bridgeDetectHistory.getBridgeEvaluateResult());
				data.put("evaluateDate"+bridgeDetectHistoryNum,bridgeDetectHistory.getEvaluateDate());
			}

			List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdIn(recordReviewIdList);
			List<String> recordReviewTableIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());

			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = this.bridgeTechnicalConditionRowRepository.findByRowParentIdInOrderBySortOrder(recordReviewTableIdList,Constant.operate.YES);
			//上部承重构件
			List<InspectionReportDetail> inspectionReportDetailBearingList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"上部承重构件", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowBearingSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailBearingList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowBearingSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowBearingList = new ArrayList<>(bridgeTechnicalConditionRowBearingSet);
			RowRenderData[] renderDatasBearing = this.setRowRenderData(data,bridgeTechnicalConditionRowBearingList,"Bearing",1,1);
			data.put("tab0", Tables.of(renderDatasBearing).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
			try {
				RowRenderData[] rowRenderDataBearingArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowBearingList,1,1);
				data.put("tab1", Tables.of(rowRenderDataBearingArray).create());
				String str = rowRenderDataBearingArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
				if(Util.blank.isNotBlank(str))
				{
					data.put("photoNoBearing","5.1.1 ~ 5.1."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1));
				}
				else
				{
					data.put("photoNoBearing","【照片编号】~【照片编号】");
				}
			}catch (Exception e)
			{
				e.printStackTrace();
			}



			//上部一般构件
			List<InspectionReportDetail> inspectionReportDetailCommonlyList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"上部一般构件", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowCommonlySet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailCommonlyList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowCommonlySet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			String photoNoCommonly = "5.1."+Integer.parseInt(data.getOrDefault("photoNum",1).toString());
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowCommonlyList = new ArrayList<>(bridgeTechnicalConditionRowCommonlySet);
			RowRenderData[] renderDatasCommonly = this.setRowRenderData(data,bridgeTechnicalConditionRowCommonlyList,"Commonly",Integer.parseInt(data.getOrDefault("photoNum",1).toString()),1);
			data.put("tab2", Tables.of(renderDatasCommonly).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
			try {
				RowRenderData[] rowRenderDataCommonlyArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowCommonlyList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),1);
				data.put("tab3", Tables.of(rowRenderDataCommonlyArray).create());
				String str = rowRenderDataCommonlyArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
				if(Util.blank.isNotBlank(str))
				{
					data.put("photoNoCommonly",photoNoCommonly+" ~ 5.1."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1));
				}
				else
				{
					data.put("photoNoCommonly","【照片编号】~【照片编号】");
				}
			} catch (Exception e)
			{
				e.printStackTrace();
			}

			//翼墙、耳墙
			List<InspectionReportDetail> inspectionReportDetailWingWallList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"翼墙耳墙", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowWingWallSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailWingWallList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowWingWallSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			int titleNum = 6;
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowWingWallList = new ArrayList<>(bridgeTechnicalConditionRowWingWallSet);
			if(bridgeTechnicalStatusNew.getNumRow8()>0)
			{
				data.put("photoNum","1");
				if(Util.blank.isNotBlank(bridgeTechnicalConditionRowWingWallList))
				{
					String wingWallWord = "检查发现，该桥翼墙、耳墙整体技术状况【良好/较好/一般/较差】，现存主要病害为：【病害描述】，与上次检查结果对比，原有病害【未见明显发展/有轻微发展/有明显发展】，新发现【病害】。详细病害情况汇总见表5."+titleNum+"，详细病害照见";
					data.put("wingWallTitle",Texts.of("表5."+titleNum+"  "+bridgeInfoVO.getBridgeInfo().getBridgeName()+"下部结构翼墙、耳墙详细病害汇总表").bold().create());
					titleNum++;
					RowRenderData[] renderDatasWingWall = this.setRowRenderData(data,bridgeTechnicalConditionRowWingWallList,"WingWall",1,2);
					data.put("tab4", Tables.of(renderDatasWingWall).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
					try {
						RowRenderData[] rowRenderDataWingWallArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowWingWallList,1,2);
						data.put("tab5", Tables.of(rowRenderDataWingWallArray).create());
						String str = rowRenderDataWingWallArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
						if(Util.blank.isNotBlank(str))
						{
							wingWallWord = wingWallWord + "5.2.1~5.2."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
						}
						else
						{
							wingWallWord = wingWallWord + "【照片编号】~【照片编号】";
						}
					} catch (Exception e)
					{
						e.printStackTrace();
					}
					data.put("wingWallWord",wingWallWord);
				}
				else
				{
					data.put("wingWallStr","检查发现，该桥翼墙、耳墙整体技术状况良好，未见明显病害。");
				}
			}
			else
			{
				data.put("wingWallStr","检查发现，该桥下部结构无耳墙、翼墙。");
			}




			//锥坡、护坡
			List<InspectionReportDetail> inspectionReportDetailConicalSlopeList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"锥坡护坡", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowConicalSlopeSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailConicalSlopeList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowConicalSlopeSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowConicalSlopeList = new ArrayList<>(bridgeTechnicalConditionRowConicalSlopeSet);
			if(bridgeTechnicalStatusNew.getNumRow9()>0)
			{
				if(Util.blank.isNotBlank(bridgeTechnicalConditionRowConicalSlopeList))
				{
					String conicalSlopeWord = "检查发现，该桥锥坡、护坡整体技术状况【良好/较好/一般/较差】，现存主要病害为：【病害描述】，与上次检查结果对比，原有病害【未见明显发展/有轻微发展/有明显发展】，新发现【病害】。详细病害情况汇总见表5."+titleNum+"，详细病害照见";
					photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
					data.put("conicalSlopeTitle",Texts.of("表5."+titleNum+"  "+bridgeInfoVO.getBridgeInfo().getBridgeName()+"下部结构锥坡、护坡详细病害汇总表").bold().create());
					data.put("conicalSlopeTitleNum","表5."+titleNum);
					titleNum++;
					RowRenderData[] renderDatasConicalSlope = this.setRowRenderData(data,bridgeTechnicalConditionRowConicalSlopeList,"ConicalSlope",Integer.parseInt(data.getOrDefault("photoNum",1).toString()),2);
					data.put("tab6", Tables.of(renderDatasConicalSlope).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
					try {
						RowRenderData[] rowRenderDataConicalSlopeArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowConicalSlopeList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),2);
						data.put("tab7", Tables.of(rowRenderDataConicalSlopeArray).create());
						String str = rowRenderDataConicalSlopeArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
						if(Util.blank.isNotBlank(str))
						{
							conicalSlopeWord = conicalSlopeWord + "5.2."+photoNo+"~5.2."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
						}
						else
						{
							conicalSlopeWord = conicalSlopeWord + "【照片编号】~【照片编号】";
						}
					} catch (Exception e)
					{
						e.printStackTrace();
					}
					data.put("conicalSlopeWord",conicalSlopeWord);
				}
				else
				{
					data.put("conicalSlopeStr","检查发现，该桥锥坡、护坡整体技术状况良好，未见明显病害。");
				}
			}
			else
			{
				data.put("conicalSlopeStr","检查发现，该桥下部结构无锥坡、护坡。");
			}


			//桥墩
			List<InspectionReportDetail> inspectionReportDetailPierList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"桥墩", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowPierSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailPierList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowPierSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowPierList = new ArrayList<>(bridgeTechnicalConditionRowPierSet);
			if(bridgeTechnicalStatusNew.getNumRow10()>0)
			{
				if(Util.blank.isNotBlank(bridgeTechnicalConditionRowPierList))
				{
					String pierWord = "检查发现，该桥桥墩整体状况【良好/较好/一般/较差】，现存主要病害为：【病害描述】，与上次检查结果对比，原有病害【未见明显发展/有轻微发展/有明显发展】，新发现【病害】。桥墩详细病害汇总情况见表5."+titleNum+"，详细病害照见";
					String pierPhoto = "5.2."+Integer.parseInt(data.getOrDefault("photoNum",1).toString());

					data.put("pierTitle",Texts.of("表5."+titleNum+" "+bridgeInfoVO.getBridgeInfo().getBridgeName()+"下部结构桥墩详细病害汇总表").bold().create());
					data.put("pierTitleNum","表5."+titleNum);
					titleNum++;
					RowRenderData[] renderDatasPier = this.setRowRenderData(data,bridgeTechnicalConditionRowPierList,"Pier",Integer.parseInt(data.getOrDefault("photoNum",1).toString()),2);
					data.put("tab8", Tables.of(renderDatasPier).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
					try {
						RowRenderData[] rowRenderDataPierArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowPierList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),2);
						data.put("tab9", Tables.of(rowRenderDataPierArray).create());
						String str = rowRenderDataPierArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
						if(Util.blank.isNotBlank(str))
						{
							data.put("pierWord",pierWord+pierPhoto+"~5.2."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。");
						}
						else
						{
							data.put("pierWord",pierWord+pierPhoto+"【照片编号】~【照片编号】");
						}

					} catch (Exception e)
					{
						e.printStackTrace();
					}

				}
				else
				{
					data.put("pierStr","检查发现，该桥桥墩整体技术状况良好，未见明显病害。");
				}
			}
			else
			{
				data.put("pierStr","检查发现，该桥下部结构未设桥墩。");
			}


			//桥台
			List<InspectionReportDetail> inspectionReportDetailAbutmentList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"桥台", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowAbutmentSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailAbutmentList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowAbutmentSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowAbutmentList = new ArrayList<>(bridgeTechnicalConditionRowAbutmentSet);
			if(bridgeTechnicalStatusNew.getNumRow11()>0)
			{
				if(Util.blank.isNotBlank(bridgeTechnicalConditionRowAbutmentList))
				{

					String abutmentWord = "检查发现，该桥桥台整体状况【良好/较好/一般/较差】，现存主要病害为：【病害描述】，与上次检查结果对比，原有病害【未见明显发展/有轻微发展/有明显发展】，新发现【病害】。桥台详细病害汇总情况见表5."+titleNum+"，详细病害照见";
					photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
					data.put("abutmentTitle",Texts.of("表5."+titleNum+"  "+bridgeInfoVO.getBridgeInfo().getBridgeName()+"下部结构桥台详细病害汇总表").bold().create());
					data.put("abutmentTitleNum","表5."+titleNum);
					titleNum++;
					RowRenderData[] renderDatasAbutment = this.setRowRenderData(data,bridgeTechnicalConditionRowAbutmentList,"Abutment",Integer.parseInt(data.getOrDefault("photoNum",1).toString()),2);
					data.put("tab10", Tables.of(renderDatasAbutment).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
					try {
						RowRenderData[] rowRenderDataAbutmentArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowAbutmentList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),2);
						data.put("tab11", Tables.of(rowRenderDataAbutmentArray).create());
						String str = rowRenderDataAbutmentArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
						if(Util.blank.isNotBlank(str))
						{
							abutmentWord = abutmentWord + "5.2."+photoNo+"~5.2."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
						}
						else
						{
							abutmentWord = abutmentWord + "【照片编号】~【照片编号】";
						}
					} catch (Exception e)
					{
						e.printStackTrace();
					}
					data.put("abutmentWord",abutmentWord);
				}
				else
				{
					data.put("abutmentStr","检查发现，该桥桥台整体技术状况良好，未见明显病害。");
				}
			}
			else
			{
				data.put("abutmentStr","检查发现，该桥下部结构未设桥台。");
			}


			//桥面铺装
			List<InspectionReportDetail> inspectionReportDetailBridgeDeckList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"桥面铺装", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowBridgeDeckSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailBridgeDeckList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowBridgeDeckSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			data.put("bridgeDeckTitle",Texts.of("表5."+titleNum+"  "+bridgeInfoVO.getBridgeInfo().getBridgeName()+"桥面铺装详细病害汇总表").bold().create());
			data.put("bridgeDeckTitleNum","表5."+titleNum);
			titleNum++;
			data.put("photoNum","1");
			String photoNoBridgeDeck = "5.3.1";
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowBridgeDeckList = new ArrayList<>(bridgeTechnicalConditionRowBridgeDeckSet);
			RowRenderData[] renderDatasBridgeDeck = this.setRowRenderData(data,bridgeTechnicalConditionRowBridgeDeckList,"BridgeDeck",1,3);
			data.put("tab12", Tables.of(renderDatasBridgeDeck).width(16.63f, new double[]{16.33/14, 16.33/14, 16.33/14, 16.33*4/14, 16.33/14, 16.33/14, 16.33*3/14, 16.33/14, 16.63/14}).create());
			try {
				RowRenderData[] rowRenderDataBridgeDeckArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowBridgeDeckList,1,3);
				data.put("tab13", Tables.of(rowRenderDataBridgeDeckArray).create());
				String str = rowRenderDataBridgeDeckArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
				if(Util.blank.isNotBlank(str))
				{
					data.put("photoNoBridgeDeck",photoNoBridgeDeck+" ~ 5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1));
				}
				else
				{
					data.put("photoNoBridgeDeck","【照片编号】~【照片编号】");
				}
			} catch (Exception e)
			{
				e.printStackTrace();
			}


			//伸缩缝装置
			List<InspectionReportDetail> inspectionReportDetailExpansionJointList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"伸缩缝装置", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowExpansionJointSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailExpansionJointList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowExpansionJointSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			String photoNoExpansionJoint = "5.3."+Integer.parseInt(data.getOrDefault("photoNum",1).toString());
			data.put("expansionJointTitle",Texts.of("表5."+titleNum+"  "+bridgeInfoVO.getBridgeInfo().getBridgeName()+"伸缩缝详细病害汇总表").bold().create());
			data.put("expansionJointTitleNum","表5."+titleNum);
			titleNum++;
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowExpansionJointList = new ArrayList<>(bridgeTechnicalConditionRowExpansionJointSet);
			RowRenderData[] renderDatasExpansionJoint = this.setRowRenderDataExpansionJoint(data,bridgeTechnicalConditionRowExpansionJointList,"ExpansionJoint",Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
			data.put("tab14", Tables.of(renderDatasExpansionJoint).create());
			try {
				RowRenderData[] rowRenderDataExpansionJointArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowExpansionJointList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
				data.put("tab15", Tables.of(rowRenderDataExpansionJointArray).create());
				String str = rowRenderDataExpansionJointArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
				if(Util.blank.isNotBlank(str))
				{
					data.put("photoNoExpansionJoint",photoNoExpansionJoint+" ~ 5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1));
				}
				else
				{
					data.put("photoNoExpansionJoint","【照片编号】~【照片编号】");
				}
			} catch (Exception e)
			{
				e.printStackTrace();
			}


			//栏杆、护栏
			List<InspectionReportDetail> inspectionReportDetailRailingList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"栏杆护栏", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowRailingSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailRailingList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowRailingSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowRailingList = new ArrayList<>(bridgeTechnicalConditionRowRailingSet);
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRowRailingList))
			{
				String railingWord = "检查发现，该桥栏杆、护栏整体技术状况【良好/较好/一般/较差】。现存的主要病害为【病害描述】，详细病害照见";
				photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
				try {
					RowRenderData[] rowRenderDataRailingArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowRailingList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
					data.put("tab16", Tables.of(rowRenderDataRailingArray).create());
					String str = rowRenderDataRailingArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
					if(Util.blank.isNotBlank(str))
					{
						railingWord = railingWord + "5.3."+photoNo+"~5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
					}
					else
					{
						railingWord = railingWord + "【照片编号】~【照片编号】";
					}
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				data.put("railingWord",railingWord);
			}
			else
			{
				data.put("railingStr","检查发现，该桥栏杆、护栏技术状况良好，未见明显病害。");
			}

			//防排水系统
			List<InspectionReportDetail> inspectionReportDetailWaterproofList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"防排水系统", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowWaterproofSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailWaterproofList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowWaterproofSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowWaterproofList = new ArrayList<>(bridgeTechnicalConditionRowWaterproofSet);
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRowWaterproofList))
			{
				String waterproofWord = "检查发现，该桥防排水系统整体技术状况【良好/较好/一般/较差】。现存的主要病害为【病害描述】，详细病害照见";
				photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
				try {
					RowRenderData[] rowRenderDataWaterproofArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowWaterproofList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
					data.put("tab17", Tables.of(rowRenderDataWaterproofArray).create());
					String str = rowRenderDataWaterproofArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
					if(Util.blank.isNotBlank(str))
					{
						waterproofWord = waterproofWord + "5.3."+photoNo+"~5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
					}
					else
					{
						waterproofWord = waterproofWord + "【照片编号】~【照片编号】";
					}
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				data.put("waterproofWord",waterproofWord);
			}
			else
			{
				data.put("waterproofStr","检查发现，该桥防排水系统技术状况良好，未见明显病害。");
			}

			//照明、标志
			List<InspectionReportDetail> inspectionReportDetailSignList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"照明标志", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowSignSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailSignList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowSignSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowSignList = new ArrayList<>(bridgeTechnicalConditionRowSignSet);
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRowSignList))
			{
				String signWord = "检查发现，该桥【照明/标志】设施存在的主要病害为【病害描述】，详细病害照见";
				photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
				try {
					RowRenderData[] rowRenderDataSignArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowSignList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
					data.put("tab18", Tables.of(rowRenderDataSignArray).create());
					String str = rowRenderDataSignArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
					if(Util.blank.isNotBlank(str))
					{
						signWord = signWord + "5.3."+photoNo+"~5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
					}
					else
					{
						signWord = signWord + "【照片编号】~【照片编号】";
					}
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				data.put("signWord",signWord);
			}
			else
			{
				data.put("signStr","检查发现，该桥桥面标志、标线、照明设施技术状况良好，未见明显病害。");
			}

			//防撞墩
			List<InspectionReportDetail> inspectionReportDetailAnticollisionList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"防撞墩", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowAnticollisionSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailAnticollisionList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowAnticollisionSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowAnticollisionList = new ArrayList<>(bridgeTechnicalConditionRowAnticollisionSet);
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRowAnticollisionList))
			{
				String anticollisionWord = "检查发现，该桥桥下防撞墩存在的主要病害为【病害描述】，详细病害照见照片";
				photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
				try {
					RowRenderData[] rowRenderDataAnticollisionArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowAnticollisionList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
					data.put("tab19", Tables.of(rowRenderDataAnticollisionArray).create());
					String str = rowRenderDataAnticollisionArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
					if(Util.blank.isNotBlank(str))
					{
						anticollisionWord = anticollisionWord + "5.3."+photoNo+"~5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
					}
					else
					{
						anticollisionWord = anticollisionWord + "【照片编号】~【照片编号】";
					}
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				data.put("anticollisionWord",anticollisionWord);
			}
			else
			{
				data.put("anticollisionStr","该桥桥下【未设防撞墩】/【防撞墩设施整体技术状况良好，未见明显病害】。");
			}



			//声屏障
			List<InspectionReportDetail> inspectionReportDetailSoundBarrierList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"防撞墩", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowSoundBarrierSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailSoundBarrierList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowSoundBarrierSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowSoundBarrierList = new ArrayList<>(bridgeTechnicalConditionRowSoundBarrierSet);
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRowSoundBarrierList))
			{
				String soundBarrierWord ="检查发现，该桥声屏障存在的主要病害为【病害描述】，详细病害照见";
				photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
				try {
					RowRenderData[] rowRenderDataSoundBarrierArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowSoundBarrierList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
					data.put("tab20", Tables.of(rowRenderDataSoundBarrierArray).create());
					String str = rowRenderDataSoundBarrierArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
					if(Util.blank.isNotBlank(str))
					{
						soundBarrierWord = soundBarrierWord + "5.3."+photoNo+"~5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
					}
					else
					{
						soundBarrierWord = soundBarrierWord + "【照片编号】~【照片编号】";
					}
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				data.put("soundBarrierWord",soundBarrierWord);
			}
			else
			{
				data.put("soundBarrierStr","该桥【未设声屏障】/【屏障设施整体技术状况良好，未见明显病害】。");
			}




			//防抛网
			List<InspectionReportDetail> inspectionReportDetailAntiThrowList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"防抛网", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowAntiThrowSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailAntiThrowList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowAntiThrowSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowAntiThrowList = new ArrayList<>(bridgeTechnicalConditionRowAntiThrowSet);
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRowAntiThrowList))
			{
				String antiThrowWord = "检查发现，该桥桥面防抛网存在的主要病害为【病害描述】，详细病害照见";
				photoNo = Integer.parseInt(data.getOrDefault("photoNum",1).toString());
				try {
					RowRenderData[] rowRenderDataAntiThrowArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowAntiThrowList,Integer.parseInt(data.getOrDefault("photoNum",1).toString()),3);
					data.put("tab21", Tables.of(rowRenderDataAntiThrowArray).create());
					String str = rowRenderDataAntiThrowArray[0].getCells().get(0).getParagraphs().get(0).getContents().get(0).toString();
					if(Util.blank.isNotBlank(str))
					{
						antiThrowWord = antiThrowWord + "5.3."+photoNo+"~5.3."+(Integer.parseInt(data.getOrDefault("photoNum",1).toString())-1)+"。";
					}
					else
					{
						antiThrowWord = antiThrowWord + "【照片编号】~【照片编号】";
					}
				} catch (Exception e)
				{
					e.printStackTrace();
				}
				data.put("antiThrowWord",antiThrowWord);
			}
			else
			{
				data.put("antiThrowStr","该桥桥面【未设防抛网】/【防抛网整体技术状况良好，未见明显病害】。");
			}

			//所有标度>=3的检测记录
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowScaleList = new ArrayList<>();
			for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
			{
				//标度数据字典为0-4，大于3的只有3,4,写死这两种情况
				if("3".equals(bridgeTechnicalConditionRow.getScale())||"4".equals(bridgeTechnicalConditionRow.getScale()))
				{
					bridgeTechnicalConditionRowScaleList.add(bridgeTechnicalConditionRow);
				}
			}
			bridgeTechnicalConditionRowScaleList  = bridgeTechnicalConditionRowScaleList.stream().distinct().collect(Collectors.toList());
			List<BridgeTechnicalConditionRow> uniqueBridgeTechnicalConditionRow = bridgeTechnicalConditionRowScaleList.stream()
					.filter(distinctByKey1(p -> Arrays.asList(p.getComponentName(), p.getComponentNo())))
					.collect(Collectors.toList());
			data.put("bridgeTechnicalConditionRowScaleList",uniqueBridgeTechnicalConditionRow);

			//支座
			List<InspectionReportDetail> inspectionReportDetailSupportList = this.inspectionReportDetailRepository.findByInspectionReportIdAndPartNameAndDelFlag(id,"支座", Constant.operate.YES);
			Set<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowSupportSet = new HashSet<>();
			for(InspectionReportDetail inspectionReportDetail:inspectionReportDetailSupportList)
			{
				for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow:bridgeTechnicalConditionRowList)
				{
					if(bridgeTechnicalConditionRow.getComponentName().contains(inspectionReportDetail.getComponentName()))
					{
						bridgeTechnicalConditionRowSupportSet.add(bridgeTechnicalConditionRow);
					}
				}
			}
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowSupportList = new ArrayList<>(bridgeTechnicalConditionRowSupportSet);
			RowRenderData[] renderDatasSupport = this.setRowRenderDataSupport(data,bridgeTechnicalConditionRowSupportList,"Support",1,4);
			data.put("tab22", Tables.of(renderDatasSupport).width(16.63f, new double[]{16.33/13, 16.33*2/13, 16.33*2/13, 16.33*3/13, 16.33*3/13, 16.33*2/13}).create());
			try {
				RowRenderData[] rowRenderDataSupportArray = this.setPictrueRowRenderData(data,bridgeTechnicalConditionRowSupportList,1,4);
				data.put("tab23", Tables.of(rowRenderDataSupportArray).create());
			} catch (Exception e)
			{
				e.printStackTrace();
			}



			//上部结构各部件技术状况检测汇总及评分表

			List<CellRenderDataGroupVO> cellRenderDataGroupVOListBearing  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowBearingList,"Bearing");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListCommonly  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowCommonlyList,"Commonly");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListSupport  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowSupportList,"Support");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListUpper  = new ArrayList<>();
			cellRenderDataGroupVOListUpper.addAll(cellRenderDataGroupVOListBearing);
			cellRenderDataGroupVOListUpper.addAll(cellRenderDataGroupVOListCommonly);
			cellRenderDataGroupVOListUpper.addAll(cellRenderDataGroupVOListSupport);

			RowRenderData[] renderDatasUpperStructure = this.setRowRenderDataStructure(cellRenderDataGroupVOListUpper,"上部结构");
			data.put("tab24", Tables.of(renderDatasUpperStructure).create());


			//下部结构各部件技术状况检测汇总及评分表
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListWingWall  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowBearingList,"WingWall");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListConicalSlope  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowCommonlyList,"ConicalSlope");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListPier  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowSupportList,"Pier");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListAbutment  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowSupportList,"Abutment");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListDown  = new ArrayList<>();
			cellRenderDataGroupVOListDown.addAll(cellRenderDataGroupVOListWingWall);
			cellRenderDataGroupVOListDown.addAll(cellRenderDataGroupVOListConicalSlope);
			cellRenderDataGroupVOListDown.addAll(cellRenderDataGroupVOListPier);
			cellRenderDataGroupVOListDown.addAll(cellRenderDataGroupVOListAbutment);

			RowRenderData[] renderDatasDownStructure = this.setRowRenderDataStructure(cellRenderDataGroupVOListDown,"下部结构");
			data.put("tab25", Tables.of(renderDatasDownStructure).create());


			//桥面系各部件技术状况检测汇总及评分表
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListBridgeDeck  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowBridgeDeckList,"BridgeDeck");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListExpansionJoint  = this.getCellRenderDataGroupVO(bridgeTechnicalConditionRowExpansionJointList,"ExpansionJoint");
			List<CellRenderDataGroupVO> cellRenderDataGroupVOListBridgeDeckAll  = new ArrayList<>();
			cellRenderDataGroupVOListBridgeDeckAll.addAll(cellRenderDataGroupVOListBridgeDeck);
			cellRenderDataGroupVOListBridgeDeckAll.addAll(cellRenderDataGroupVOListExpansionJoint);

			RowRenderData[] renderDatasBridgeDeckStructure = this.setRowRenderDataStructure(cellRenderDataGroupVOListBridgeDeckAll,"桥面系");
			data.put("tab26", Tables.of(renderDatasBridgeDeckStructure).create());

			String targetDirectory = Util.fileUtil.getFilePath();
			// 文件名=项目简称+模块名称+巡视编号
			String targetFileName = inspectionReport.getName()+".docx";
			String targetFileFullPath = targetDirectory + File.separator + targetFileName;

			String templateFile = pathProperties.getTemplatePath() + "/inspectionReportTemplate.docx";
			HackLoopTableRenderPolicy policy = new HackLoopTableRenderPolicy();
			Configure config1 = Configure.newBuilder().bind("bridgeTechnicalConditionRowScaleList", policy).bind("bridgeInfoVO.bridgeDetectHistoryList", policy).build();
			XWPFTemplate template = XWPFTemplate.compile(templateFile,config1).render(data);
			NiceXWPFDocument document = template.getXWPFDocument();

			exportService.createFooter(document);
			FileOutputStream out = new FileOutputStream(targetFileFullPath);
			template.write(out);
			out.flush();
			out.close();
			template.close();

			String sessionId = IdUtil.fastSimpleUUID();
			inspectionReport.setSessionId(sessionId);
			inspectionReport.setStatus("已生成");
			this.saveOrUpdate(inspectionReport);
			uploadFile("docx",targetFileFullPath,targetFileName,sessionId,new Date());


		}catch (Exception e)
		{
			e.printStackTrace();
			inspectionReport.setStatus("生成失败");
			this.saveOrUpdate(inspectionReport);
		}
		return data;
	}

	public RowRenderData[] setPictrueRowRenderData(Map<String,Object> data,List<BridgeTechnicalConditionRow> list,int photoNum,int num) throws Exception
	{
		list = list.stream().distinct().collect(Collectors.toList());
		list = list.stream().sorted(Comparator.comparing(BridgeTechnicalConditionRow::getSortOrder)).collect(Collectors.toList());
		List<AttachmentVO> attachmentVOAllList = new ArrayList<>();
		RowRenderData[] rowRenderDataArray ;
		double a4Width = 14.63f;
		double a4Height = 24.52f - 2.0f;
		// 附图表格图片数量
		int photoQuantity = 0;
		for (BridgeTechnicalConditionRow bridgeTechnicalConditionRow : list)
		{
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPhotoSessionId()))
			{
				List<AttachmentVO> attachmentVOList = fileFeign.findBySessionId(bridgeTechnicalConditionRow.getPhotoSessionId()).getData();
				attachmentVOAllList.addAll(attachmentVOList);
				attachmentVOList = BaseUtils.blank.isNotBlank(attachmentVOList) ? attachmentVOList : new ArrayList<>();
				photoQuantity = photoQuantity + attachmentVOList.size();
			}
		}
		if(photoQuantity == 0)
		{
			rowRenderDataArray = new RowRenderData[2];
			CellRenderData cellRenderData = Cells.of("").create();
			CellRenderData cellRenderData2 = Cells.of("【照片编号】 【病害描述】").create();

			RowRenderData rowRenderData = Rows.of().rowAtleastHeight(a4Height / 12 * 3 ).center().create();
			RowRenderData rowRenderData2 = Rows.of().rowAtleastHeight(a4Height / 24).center().create();

			rowRenderData.addCell(cellRenderData).addCell(cellRenderData);
			rowRenderData2.addCell(cellRenderData2).addCell(cellRenderData2);
			rowRenderDataArray[0] = rowRenderData;
			rowRenderDataArray[1] = rowRenderData2;
			return rowRenderDataArray;
		}
		data.put("photoNum",photoNum);

		// 设计附图表格
		if(attachmentVOAllList.size() % 2 == 0)
		{
			rowRenderDataArray = new RowRenderData[photoQuantity];
		}
		else
		{
			rowRenderDataArray = new RowRenderData[photoQuantity+1];
		}

		int rowNumber = 0;
		// 表格宽度(单位cm)，表格的最大宽度 = 页面宽度 - 页边距宽度 * 2，
		// 页面宽度为A4【20.99 * 29.6，页边距为3.18 * 2.54】的文档最大表格宽度14.63cm。
		// a4Width 为在a4纸表格可以取的最大宽度度，【20.99 - 3.18*2 = 14.63】
		// a4Height 为在a4纸表格可以取的最大高度，【29.6 - 2.54*2 = 24.52】

		for (int i = 0; i < attachmentVOAllList.size() * 2; i++)
		{
			if(i % 4 == 2||i % 4 == 3)
			{
				continue;
			}
			// 表格这一行为图片
			if (i % 4 == 0)
			{
				AttachmentVO attachmentVO = attachmentVOAllList.get(i / 2);
				String url = fileFeign.getObjectUrl(attachmentVO.id).getData();
				BufferedImage bufferedImage = ImageIO.read(new URL(url));
				double imageWidth = bufferedImage.getWidth();
				double imageHeight = bufferedImage.getHeight();
				PictureRenderData pictureRenderData;
				if (imageWidth > imageHeight)
				{
					// 后面减号数据为 图片边距
					double width = a4Width - 1.0f;
					double ratio = width / imageWidth;
					while ((imageHeight * ratio) > (a4Height / 12 * 3))
					{
						width = width - 1.0f;
						ratio = width / imageWidth;
					}

					pictureRenderData = Pictures.ofBufferedImage(bufferedImage, PictureType.PNG)
							.sizeInCm( width, imageHeight * ratio).center().create();
				}else {
					double height = (a4Height / 12 * 3);
					double ratio = height / imageHeight;
					// 由于表格中放置图片的空间呈现竖向的矩形，因此还得对照片的宽度进行判断
					while ((imageWidth * ratio) > (a4Width))
					{
						height = height - 1.0f;
						ratio = height / imageHeight;
					}

					pictureRenderData = Pictures.ofBufferedImage(bufferedImage, PictureType.PNG)
							.sizeInCm(  imageWidth * ratio, height).center().create();
				}
				CellRenderData cellRenderData = Cells.of(pictureRenderData).create();
				RowRenderData rowRenderData = Rows.of().rowAtleastHeight(a4Height / 12 * 3 ).center().create();
				rowRenderData.addCell(cellRenderData);
				int j = i/2;
				if(j<attachmentVOAllList.size()-1)
				{
					AttachmentVO attachmentVO2 = attachmentVOAllList.get(j+1);
					String url2 = fileFeign.getObjectUrl(attachmentVO2.id).getData();
					BufferedImage bufferedImage2 = ImageIO.read(new URL(url2));
					double imageWidth2 = bufferedImage2.getWidth();
					double imageHeight2 = bufferedImage2.getHeight();
					PictureRenderData pictureRenderData2;
					if (imageWidth2 > imageHeight2)
					{
						// 后面减号数据为 图片边距
						double width = a4Width - 1.0f;
						double ratio = width / imageWidth2;
						while ((imageHeight2 * ratio) > (a4Height / 12 * 3))
						{
							width = width - 1.0f;
							ratio = width / imageWidth2;
						}

						pictureRenderData2 = Pictures.ofBufferedImage(bufferedImage2, PictureType.PNG)
								.sizeInCm( width, imageHeight2 * ratio).center().create();
					}else {
						double height = (a4Height / 12 * 3);
						double ratio = height / imageHeight2;
						// 由于表格中放置图片的空间呈现竖向的矩形，因此还得对照片的宽度进行判断
						while ((imageWidth2 * ratio) > (a4Width))
						{
							height = height - 1.0f;
							ratio = height / imageHeight2;
						}

						pictureRenderData2 = Pictures.ofBufferedImage(bufferedImage2, PictureType.PNG)
								.sizeInCm(  imageWidth2 * ratio, height).center().create();
					}
					CellRenderData cellRenderData2 = Cells.of(pictureRenderData2).create();
//					RowRenderData rowRenderData2 = Rows.of().rowAtleastHeight(a4Height / 12 * 3 ).center().create();
					rowRenderData.addCell(cellRenderData2);
				}
				else
				{
					CellRenderData cellRenderData2 = Cells.of().create();
					rowRenderData.addCell(cellRenderData2);
				}

				rowRenderDataArray[rowNumber] = rowRenderData;
			}
			// 表格这一行为图片描述
			else {
				String description = "" ;
				if(num == 4)
				{
					description = "附照片3."+photoNum;
				}
				else
				{
					description = "照片5."+num+"."+photoNum ;
				}
				photoNum++;
				data.put("photoNum",photoNum);
				CellRenderData cellRenderData = Cells.of(description).create();
				RowRenderData rowRenderData = Rows.of().rowAtleastHeight(a4Height / 12).center().create();
				rowRenderData.addCell(cellRenderData);
				int j = i/2;
				if(j<attachmentVOAllList.size()-1)
				{
					String description2 = "" ;
					if(num == 4)
					{
						description2 = "附照片3."+photoNum;
					}
					else
					{
						description2 = "照片5."+num+"."+photoNum ;
					}
					photoNum++;
					data.put("photoNum",photoNum);
					CellRenderData cellRenderData2 = Cells.of(description2).create();
//					RowRenderData rowRenderData = Rows.of().rowAtleastHeight(a4Height / 12).center().create();
					rowRenderData.addCell(cellRenderData2);
				}
				else
				{
					CellRenderData cellRenderData2 = Cells.of().create();
					rowRenderData.addCell(cellRenderData2);
				}
				rowRenderDataArray[rowNumber] = rowRenderData;
			}
			rowNumber++;
		}

		return rowRenderDataArray;
	}

	public RowRenderData[] setRowRenderData(Map<String,Object> data,List<BridgeTechnicalConditionRow> list,String type,int photoNum,int numNo)
	{
		list = list.stream().distinct().collect(Collectors.toList());
		list = list.stream().sorted(Comparator.comparing(BridgeTechnicalConditionRow::getSortOrder)).collect(Collectors.toList());
		RowRenderData[] renderDatas ;
		RowRenderData rowRenderData;
		if(Util.blank.isNotBlank(list))
		{
			renderDatas = new RowRenderData [list.size()+1];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("序号").center().create()).addCell(Cells.of("桥跨").center().create())
					.addCell(Cells.of("构件编号").center().create()).addCell(Cells.of("病害描述").center().create())
					.addCell(Cells.of("病害类型").center().create()).addCell(Cells.of("病害数量").center().create())
					.addCell(Cells.of("病害程度").center().create()).addCell(Cells.of("照片编号").center().create())
					.addCell(Cells.of("备注").center().create());
			renderDatas[0] = rowRenderData;
		}

		else
		{
			renderDatas = new RowRenderData [list.size()+2];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("序号").center().create()).addCell(Cells.of("桥跨").center().create())
					.addCell(Cells.of("构件编号").center().create()).addCell(Cells.of("病害描述").center().create())
					.addCell(Cells.of("病害类型").center().create()).addCell(Cells.of("病害数量").center().create())
					.addCell(Cells.of("病害程度").center().create()).addCell(Cells.of("照片编号").center().create())
					.addCell(Cells.of("备注").center().create());
			renderDatas[0] = rowRenderData;

			RowRenderData rowRenderData2 = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData2.addCell(Cells.of("1").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create());
			renderDatas[1] = rowRenderData2;
		}
		int i = 0;
		int num = 0;
		for (BridgeTechnicalConditionRow bridgeTechnicalConditionRow:list)
		{
			i++;
			//序号
			CellRenderData number = Cells.of(String.valueOf(i)).center().create();
			//桥跨
			String bridgeSpanStr = "";
			int size = 0;
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getComponentNo()))
			{
				if(bridgeTechnicalConditionRow.getComponentNo().contains("#"))
				{
					bridgeSpanStr = bridgeTechnicalConditionRow.getComponentNo().substring(0,bridgeTechnicalConditionRow.getComponentNo().indexOf('#'));
					Pattern pattern = Pattern.compile("\\d+");
					Matcher matcher = pattern.matcher(bridgeSpanStr);
					if(matcher.find())
					{
						bridgeSpanStr = matcher.group();
					}
					if("0".equals(bridgeSpanStr))
					{
						bridgeSpanStr = "1";
					}
				}
				if(bridgeTechnicalConditionRow.getComponentNo().contains("-"))
				{
					bridgeSpanStr = bridgeTechnicalConditionRow.getComponentNo().substring(0,bridgeTechnicalConditionRow.getComponentNo().indexOf('-'));
					Pattern pattern = Pattern.compile("\\d+");
					Matcher matcher = pattern.matcher(bridgeSpanStr);
					if(matcher.find())
					{
						bridgeSpanStr = matcher.group();
					}
					if("0".equals(bridgeSpanStr))
					{
						bridgeSpanStr = "1";
					}
				}
				if(!(bridgeTechnicalConditionRow.getComponentNo().contains("-")||bridgeTechnicalConditionRow.getComponentNo().contains("#")))
				{
					bridgeSpanStr = "【桥跨编号】";
				}
			}
			else
			{
				bridgeSpanStr = "【桥跨编号】";
			}
			CellRenderData bridgeSpan = Cells.of(bridgeSpanStr).center().create();
			//构件编号
			CellRenderData componentNo = Cells.of(bridgeTechnicalConditionRow.getComponentNo()).center().create();
			//病害描述
			CellRenderData position = Cells.of(bridgeTechnicalConditionRow.getPosition()).center().create();
			//病害类型
			CellRenderData diseaseType = Cells.of(bridgeTechnicalConditionRow.getDiseaseType()).center().create();
			//病害数量
			CellRenderData diseaseNum = Cells.of("【数字】处").center().create();
			//病害程度
			CellRenderData diseaseDegree = new CellRenderData();
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureTwo()))
			{
				diseaseDegree = Cells.of(bridgeTechnicalConditionRow.getFeatureOne()+"="+bridgeTechnicalConditionRow.getValueOne()+","+bridgeTechnicalConditionRow.getFeatureTwo()+"="+bridgeTechnicalConditionRow.getValueTwo()).center().create();
			}
			else if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureOne()))
			{
				diseaseDegree = Cells.of(bridgeTechnicalConditionRow.getFeatureOne()+"="+bridgeTechnicalConditionRow.getValueOne()).center().create();
			}
			else {
				diseaseDegree = Cells.of("").center().create();
			}
			List<AttachmentVO> attachmentVOList = this.fileFeign.findBySessionId(bridgeTechnicalConditionRow.getPhotoSessionId()).getData();
			//照片编号
			String photoNoStr = "";
			for(AttachmentVO attachmentVO:attachmentVOList)
			{

				photoNoStr = photoNoStr+"照片 5"+"."+numNo+"."+photoNum;
				photoNum++;
			}
			CellRenderData photoNo = Cells.of(photoNoStr).center().create();
			//备注
			String isAdd = "";
			if(bridgeTechnicalConditionRow.getIsAdd().equals("是"))
			{
				num++;
				isAdd = "新发现";
			}
			else
			{
				isAdd = "原有";
			}
			CellRenderData memo = Cells.of(isAdd).center().create();
			rowRenderData = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData.addCell(number).addCell(bridgeSpan).addCell(componentNo).addCell(position).addCell(diseaseType).addCell(diseaseNum).addCell(diseaseDegree).addCell(photoNo).addCell(memo);
			renderDatas[i] = rowRenderData;
		}
		data.put("num"+type,num);
		return renderDatas;
	}



	public RowRenderData[] setRowRenderDataExpansionJoint(Map<String,Object> data,List<BridgeTechnicalConditionRow> list,String type,int photoNum,int numNo)
	{
		list = list.stream().distinct().collect(Collectors.toList());
		list = list.stream().sorted(Comparator.comparing(BridgeTechnicalConditionRow::getSortOrder)).collect(Collectors.toList());
		RowRenderData[] renderDatas;
		RowRenderData rowRenderData;
		if(Util.blank.isNotBlank(list))
		{
			renderDatas = new RowRenderData [list.size()+1];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("序号").center().create()).addCell(Cells.of("构件编号").center().create())
					.addCell(Cells.of("墩顶位置").center().create()).addCell(Cells.of("型钢间距").center().create())
					.addCell(Cells.of("病害描述").center().create()).addCell(Cells.of("病害类型").center().create())
					.addCell(Cells.of("病害程度").center().create()).addCell(Cells.of("照片编号").center().create())
					.addCell(Cells.of("备注").center().create());
			renderDatas[0] = rowRenderData;
		}
		else
		{
			renderDatas = new RowRenderData [list.size()+2];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("序号").center().create()).addCell(Cells.of("构件编号").center().create())
					.addCell(Cells.of("墩顶位置").center().create()).addCell(Cells.of("型钢间距").center().create())
					.addCell(Cells.of("病害描述").center().create()).addCell(Cells.of("病害类型").center().create())
					.addCell(Cells.of("病害程度").center().create()).addCell(Cells.of("照片编号").center().create())
					.addCell(Cells.of("备注").center().create());
			renderDatas[0] = rowRenderData;

			RowRenderData rowRenderData2 = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData2.addCell(Cells.of("1").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create());
			renderDatas[1] = rowRenderData2;
		}
		int i = 0;
		int num = 0;
		for (BridgeTechnicalConditionRow bridgeTechnicalConditionRow:list)
		{
			i++;
			//序号
			CellRenderData number = Cells.of(String.valueOf(i)).center().create();
			//构件编号
			CellRenderData componentNo = Cells.of(bridgeTechnicalConditionRow.getComponentNo()).center().create();
			//墩顶位置
			CellRenderData pierTop = Cells.of("【数字】#").center().create();
			//型钢间距
			CellRenderData sectionSteel = Cells.of("【数字】mm").center().create();
			//病害描述
			CellRenderData position = Cells.of(bridgeTechnicalConditionRow.getPosition()).center().create();
			//病害类型
			CellRenderData diseaseType = Cells.of(bridgeTechnicalConditionRow.getDiseaseType()).center().create();
			//病害程度
			CellRenderData diseaseDegree = new CellRenderData();
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureTwo()))
			{
				diseaseDegree = Cells.of(bridgeTechnicalConditionRow.getFeatureOne()+"="+bridgeTechnicalConditionRow.getValueOne()+","+bridgeTechnicalConditionRow.getFeatureTwo()+"="+bridgeTechnicalConditionRow.getValueTwo()).center().create();
			}
			else if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureOne()))
			{
				diseaseDegree = Cells.of(bridgeTechnicalConditionRow.getFeatureOne()+"="+bridgeTechnicalConditionRow.getValueOne()).center().create();
			}
			else {
				diseaseDegree = Cells.of("").center().create();
			}
			List<AttachmentVO> attachmentVOList = this.fileFeign.findBySessionId(bridgeTechnicalConditionRow.getPhotoSessionId()).getData();
			//照片编号
			String photoNoStr = "";
			for(AttachmentVO attachmentVO:attachmentVOList)
			{
				photoNoStr = photoNoStr+"照片 5"+"."+numNo+"."+photoNum;
				photoNum++;
			}
			CellRenderData photoNo = Cells.of(photoNoStr).center().create();
			//备注
			String isAdd = "";
			if(bridgeTechnicalConditionRow.getIsAdd().equals("是"))
			{
				num++;
				isAdd = "新发现";
			}
			else
			{
				isAdd = "原有";
			}
			CellRenderData memo = Cells.of(isAdd).center().create();
			rowRenderData = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData.addCell(number).addCell(componentNo).addCell(pierTop).addCell(sectionSteel).addCell(position).addCell(diseaseType).addCell(diseaseDegree).addCell(photoNo).addCell(memo);
			renderDatas[i] = rowRenderData;
		}
		data.put("num"+type,num);
		return renderDatas;
	}




	public RowRenderData[] setRowRenderDataSupport(Map<String,Object> data,List<BridgeTechnicalConditionRow> list,String type,int photoNum,int numNo)
	{
		list = list.stream().distinct().collect(Collectors.toList());
		list = list.stream().sorted(Comparator.comparing(BridgeTechnicalConditionRow::getSortOrder)).collect(Collectors.toList());
		RowRenderData[] renderDatas;
		RowRenderData rowRenderData;
		if(Util.blank.isNotBlank(list))
		{
			renderDatas = new RowRenderData [list.size()+1];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("序号").center().create()).addCell(Cells.of("构件编号").center().create())
					.addCell(Cells.of("病害类型").center().create()).addCell(Cells.of("定性描述").center().create())
					.addCell(Cells.of("定量描述").center().create())
					.addCell(Cells.of("照片编号").center().create());
			renderDatas[0] = rowRenderData;
		}
		else
		{
			renderDatas = new RowRenderData [list.size()+2];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("序号").center().create()).addCell(Cells.of("构件编号").center().create())
					.addCell(Cells.of("病害类型").center().create()).addCell(Cells.of("定性描述").center().create())
					.addCell(Cells.of("定量描述").center().create())
					.addCell(Cells.of("照片编号").center().create());
			renderDatas[0] = rowRenderData;

			RowRenderData rowRenderData2 = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData2.addCell(Cells.of("1").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create());
			renderDatas[1] = rowRenderData2;
		}
		int i = 0;
		int num = 0;
		for (BridgeTechnicalConditionRow bridgeTechnicalConditionRow:list)
		{
			i++;
			//序号
			CellRenderData number = Cells.of(String.valueOf(i)).center().create();
			//构件编号
			CellRenderData componentNo = Cells.of(bridgeTechnicalConditionRow.getComponentNo()).center().create();
			//病害类型
			CellRenderData pierTop = Cells.of("【数字】#").center().create();
			//定性描述
			CellRenderData diseaseType = Cells.of(bridgeTechnicalConditionRow.getDiseaseType()).center().create();
			//定量描述
			CellRenderData diseaseDegree = new CellRenderData();
			if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureTwo()))
			{
				diseaseDegree = Cells.of(bridgeTechnicalConditionRow.getFeatureOne()+"="+bridgeTechnicalConditionRow.getValueOne()+","+bridgeTechnicalConditionRow.getFeatureTwo()+"="+bridgeTechnicalConditionRow.getValueTwo()).center().create();
			}
			else if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getFeatureOne()))
			{
				diseaseDegree = Cells.of(bridgeTechnicalConditionRow.getFeatureOne()+"="+bridgeTechnicalConditionRow.getValueOne()).center().create();
			}
			else {
				diseaseDegree = Cells.of("").center().create();
			}
			List<AttachmentVO> attachmentVOList = this.fileFeign.findBySessionId(bridgeTechnicalConditionRow.getPhotoSessionId()).getData();
			//照片编号
			String photoNoStr = "";
			for(AttachmentVO attachmentVO:attachmentVOList)
			{

				photoNoStr = photoNoStr+"附照片3"+"."+photoNum;
				photoNum++;
			}
			CellRenderData photoNo = Cells.of(photoNoStr).center().create();
			rowRenderData = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData.addCell(number).addCell(componentNo).addCell(pierTop).addCell(diseaseType).addCell(diseaseDegree).addCell(photoNo);
			renderDatas[i] = rowRenderData;
		}
		data.put("num"+type,num);
		return renderDatas;
	}




	public List<CellRenderDataGroupVO> getCellRenderDataGroupVO(List<BridgeTechnicalConditionRow> list,String type) {
		String partName = "";
		if (type.equals("Bearing")) {
			partName = "上部承重构件";
		} else if (type.equals("Commonly")) {
			partName = "上部一般构件";
		} else if (type.equals("Support")) {
			partName = "支座";
		} else if (type.equals("WingWall")) {
			partName = "翼墙耳墙";
		} else if (type.equals("ConicalSlope")) {
			partName = "锥坡护坡";
		} else if (type.equals("Pier")) {
			partName = "桥墩";
		} else if (type.equals("Abutment")) {
			partName = "桥台";
		} else if (type.equals("BridgeDeck")) {
			partName = "桥面铺装";
		} else if (type.equals("ExpansionJoint")) {
			partName = "伸缩缝";
		}

		List<CellRenderDataGroupVO> cellRenderDataGroupVOList = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		//设置分组
		for (BridgeTechnicalConditionRow bridgeTechnicalConditionRow : list) {
			CellRenderDataGroupVO cellRenderDataGroupVO = new CellRenderDataGroupVO();
			cellRenderDataGroupVO.setPartName(partName);
			cellRenderDataGroupVO.setComponentNo(bridgeTechnicalConditionRow.getComponentNo());
//			String componentNo = map.getOrDefault(bridgeTechnicalConditionRow.getDiseaseType() + bridgeTechnicalConditionRow.getScale(), "");
//			if (Util.blank.isNotBlank(componentNo)) {
//				cellRenderDataGroupVO.setComponentNo(bridgeTechnicalConditionRow.getComponentNo());
//			} else {
//				cellRenderDataGroupVO.setComponentNo(componentNo + "、" + bridgeTechnicalConditionRow.getComponentNo());
//			}

			cellRenderDataGroupVO.setDiseaseType(bridgeTechnicalConditionRow.getDiseaseType());
			cellRenderDataGroupVO.setScale(bridgeTechnicalConditionRow.getScale());
			cellRenderDataGroupVO.setComponentScore("【数字与标度对应】");
			cellRenderDataGroupVO.setPartScore("【数字构件评分平均值");
			cellRenderDataGroupVOList.add(cellRenderDataGroupVO);
			map.put(bridgeTechnicalConditionRow.getDiseaseType() + bridgeTechnicalConditionRow.getScale(), cellRenderDataGroupVO.getComponentNo());
		}
		//分组去重
		List<CellRenderDataGroupVO> cellRenderDataGroupVORemoveList = new ArrayList<>();
		for (CellRenderDataGroupVO cellRenderDataGroupVO : cellRenderDataGroupVOList) {
			String componentNo = map.getOrDefault(cellRenderDataGroupVO.getDiseaseType() + cellRenderDataGroupVO.getScale(), "");
			if (!componentNo.equals(cellRenderDataGroupVO.getComponentNo())) {
				cellRenderDataGroupVORemoveList.add(cellRenderDataGroupVO);
			}
		}
		cellRenderDataGroupVOList.removeAll(cellRenderDataGroupVORemoveList);

		return cellRenderDataGroupVOList;
	}
	public RowRenderData[] setRowRenderDataStructure(List<CellRenderDataGroupVO> list,String type)
	{
		RowRenderData[] renderDatas;
		RowRenderData rowRenderData;
		if(Util.blank.isNotBlank(list))
		{
			renderDatas = new RowRenderData [list.size()+1];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("部件名称").center().create()).addCell(Cells.of("构件编号").center().create())
					.addCell(Cells.of("缺损类型").center().create()).addCell(Cells.of("标度").center().create())
					.addCell(Cells.of("构件评分").center().create())
					.addCell(Cells.of("部件评分").center().create());
			renderDatas[0] = rowRenderData;
		}
		else
		{
			renderDatas = new RowRenderData [list.size()+2];
			rowRenderData = Rows.of().textBold().bgColor("EDEDED").rowAtleastHeight(1).center().create();
			rowRenderData.addCell(Cells.of("部件名称").center().create()).addCell(Cells.of("构件编号").center().create())
					.addCell(Cells.of("缺损类型").center().create()).addCell(Cells.of("标度").center().create())
					.addCell(Cells.of("构件评分").center().create())
					.addCell(Cells.of("部件评分").center().create());
			renderDatas[0] = rowRenderData;

			RowRenderData rowRenderData2 = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData2.addCell(Cells.of(type).center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("/").center().create()).addCell(Cells.of("/").center().create())
					.addCell(Cells.of("【数字与标度对应】").center().create())
					.addCell(Cells.of("【数字构件评分平均值】").center().create());
			renderDatas[1] = rowRenderData2;
		}
		int i = 0;
		for (CellRenderDataGroupVO cellRenderDataGroupVO:list)
		{
			i++;
			//部件名称
			CellRenderData partNameData = Cells.of(cellRenderDataGroupVO.getPartName()).center().create();
			//构件编号
			CellRenderData componentNoData = Cells.of(cellRenderDataGroupVO.getComponentNo()).center().create();
			//缺损类型
			CellRenderData diseaseTypeData = Cells.of(cellRenderDataGroupVO.getDiseaseType()).center().create();
			//标度
			CellRenderData scaleData = Cells.of(cellRenderDataGroupVO.getScale()).center().create();
			//构件评分
			CellRenderData componentScoreData = Cells.of(cellRenderDataGroupVO.getComponentScore()).center().create();
			//部件评分
			CellRenderData partScoreData = Cells.of(cellRenderDataGroupVO.getPartScore()).center().create();
			rowRenderData = Rows.of().rowAtleastHeight(1).center().create();
			rowRenderData.addCell(partNameData).addCell(componentNoData).addCell(diseaseTypeData).addCell(scaleData).addCell(componentScoreData).addCell(partScoreData);
			renderDatas[i] = rowRenderData;
		}
		return renderDatas;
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

	// 次方法
	private <T> Predicate<T> distinctByKey1(Function<? super T, ?> keyExtractor) {
		Map<Object, Boolean> seen = new ConcurrentHashMap<>();
		return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
	}


}
