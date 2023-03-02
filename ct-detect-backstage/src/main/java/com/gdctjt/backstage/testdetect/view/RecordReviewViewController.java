package com.gdctjt.backstage.testdetect.view;

import cn.hutool.core.bean.BeanUtil;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.controller.SimpleController;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.core.util.ZipUtils;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRowExcelVO;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.ICulvertTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRowExcelVO;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.ICulvertTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRowExcelVO;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.feign.upload.file.IFileFeign;
import io.minio.MinioClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.io.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 试验检测Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/recordreviewview")
@AllArgsConstructor
@Api(value = "app试验检测视图模块",tags = "app试验检测视图模块")
public class RecordReviewViewController extends SimpleController
{
	private final IRecordReviewViewService recordReviewViewService;
	private final IRecordReviewService recordReviewService;
	private final IRecordReviewTableService recordReviewTableService;
	private final RecordReviewTableRepository recordReviewTableRepository;
	private final IProjectRegisterService projectRegisterService;
	private final ICulvertTechnicalStatusService culvertTechnicalStatusService;
	private final ITunnelTechnicalStatusService tunnelTechnicalStatusService;
	private final ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService;
	private final MinioClient minioClient;
	private final IFileFeign fileFeign;
	private final ICulvertTechnicalStatusRowService culvertTechnicalStatusRowService;
	private final IBridgeTechnicalConditionService bridgeTechnicalConditionService;
	private final IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService;
	private final RecordReviewViewRepository recordReviewViewRepository;
	private final IUserService userService;

	@GetMapping(value = "/listJsonTable")
	@ApiOperation(value = "原始记录查重列表")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "equipmentNo", value = "主要仪器"),
			@ApiImplicitParam(name = "userNames", value = "检测人"),
			@ApiImplicitParam(name = "record", value = "记录人"),
			@ApiImplicitParam(name = "review", value = "复核人"),
			@ApiImplicitParam(name = "recordDateStart", value = "记录日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "记录日期-止")})
	public RestPageResult listJsonTable(String equipmentNo, String userNames, String record, String review,
										String recordDateStart, String recordDateEnd, GridPageInfo gridPageInfo)
	{
		// 排序的方向
		String direction = gridPageInfo.getDirection();
		Sort.Direction sortDirection = Sort.Direction.DESC;
		if (Util.blank.isNotBlank(direction) && direction.equals(Constant.operate.ASC))
		{
			sortDirection = Sort.Direction.ASC;
		}
		Sort sort = Sort.by(sortDirection, "record_date");

		Page<RecordReviewView> page = recordReviewViewService.listJsonTable(getDeptIds(),equipmentNo, userNames, record, review, recordDateStart, recordDateEnd,PageRequest.of(gridPageInfo.getPageNum() - 1, gridPageInfo.getPageSize(), sort));
		//试验检测数据状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("detectStatus", "detectStatus");
		return RestPageResult.ok(page);
	}

	@GetMapping(value = "/recordReviewListJsonTable")
	@ApiOperation(value = "记录表查询模块列表")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "projectName", value = "项目名称"),
			@ApiImplicitParam(name = "deptName", value = "所属机构"),
			@ApiImplicitParam(name = "taskRegisterName", value = "任务名称"),
			@ApiImplicitParam(name = "tableName", value = "表名称"),
			@ApiImplicitParam(name = "recordCode", value = "使用的表编号"),
			@ApiImplicitParam(name = "recordDateStart", value = "试验检测日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "试验检测日期-止"),
			@ApiImplicitParam(name = "equipmentNo", value = "仪器设备"),
			@ApiImplicitParam(name = "userNames", value = "检测人")})
	public RestPageResult recordReviewListJsonTable(String projectName, String deptName, String taskRegisterName, String tableName,
										String recordCode, String recordDateStart, String recordDateEnd, String equipmentNo, String userNames, GridPageInfo gridPageInfo)
	{
		// 排序的方向
		String direction = gridPageInfo.getDirection();
		Sort.Direction sortDirection = Sort.Direction.DESC;
		if (Util.blank.isNotBlank(direction) && direction.equals(Constant.operate.ASC))
		{
			sortDirection = Sort.Direction.ASC;
		}
		Sort sort = Sort.by(sortDirection, "create_date");

		Page<RecordReviewView> page = recordReviewViewService.listRecordReviewTable(projectName, deptName, taskRegisterName, tableName,
				recordCode, recordDateStart, recordDateEnd, equipmentNo, userNames,PageRequest.of(gridPageInfo.getPageNum() - 1, gridPageInfo.getPageSize(), sort));
		return RestPageResult.ok(page);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "记录表查询模块查看记录表")
	@ApiImplicitParams({@ApiImplicitParam(name = "recordReviewId", value = "recordReviewId", required = true)})
	public RestResult<?> show(@NotBlank String recordReviewId)
	{
		RecordReview recordReview = recordReviewService.getOne(recordReviewId);
		List<String> recordReviewIds = new ArrayList<>();
		recordReviewIds.add(recordReview.getId());
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdIn(recordReviewIds);
		List<Map<String, Object>> mapList = new ArrayList<>();
		String employeeNumber = userService.getOne(getUserId()).getEmployeeNumber();
		if(!recordReviewTableList.isEmpty())
		{
			RecordReviewTable firstRecordReviewTable = recordReviewTableList.get(0);
			String type = firstRecordReviewTable.getType();
			if(BusinessTableEnum.BRIDGETECHNICALCONDITION.getEntityName().equals(type) || BusinessTableEnum.TUNNELTECHNICALSTATUS.getEntityName().equals(type) || BusinessTableEnum.CULVERTTECHNICALSTATUS.getEntityName().equals(type))
			{
				Object firstObject = recordReviewService.findByClassNameAndId(firstRecordReviewTable.getType(),firstRecordReviewTable.getObjId());
				if(Util.blank.isNotBlank(firstObject))
				{
					Map<String, Object> objMap = BeanUtil.beanToMap(firstObject);
					Object value = objMap.get("totalPage");
					int totalPage = Integer.parseInt(String.valueOf(value));
					if(1==totalPage)
					{
						Map<String, Object> map = new HashMap<>();
						map.put("object", firstObject);
						String description = BusinessTableEnum.getDescription(type);
						map.put("description", description);
						map.put("pageNo", 1);
						map.put("name", description);
						map.put("employeeNumber", employeeNumber);
						mapList.add(map);
					}
					else
					{
						for (int i = 1; i <= totalPage; i++)
						{
							Map<String, Object> map = new HashMap<>();
							map.put("object", firstObject);
							String description = BusinessTableEnum.getDescription(type);
							map.put("description", description);
							map.put("pageNo", i);
							map.put("name", description+"(第" + i + "页)");
							map.put("employeeNumber", employeeNumber);
							mapList.add(map);
						}
					}

				}
				/*for(RecordReviewTable bean:recordReviewTableList)
				{
					Map<String, Object> map = new HashMap<>();
					Object object = recordReviewService.findByClassNameAndId(bean.getType(),bean.getObjId());
					if(Util.blank.isNotBlank(object))
					{
						map.put("object", object);
						String description = BusinessTableEnum.getDescription(bean.getType());
						map.put("description", description);
						mapList.add(map);
					}
				}*/
			}
			else
			{
				for(RecordReviewTable bean:recordReviewTableList)
				{
					Map<String, Object> map = new HashMap<>();
					Object object = recordReviewService.findByClassNameAndId(bean.getType(),bean.getObjId());
					if(Util.blank.isNotBlank(object))
					{
						Map<String, Object> objMap = BeanUtil.beanToMap(object);
						Object value = objMap.get("pageNo");
						int pageNo = Integer.parseInt(String.valueOf(value));
						map.put("object", object);
						String description = BusinessTableEnum.getDescription(bean.getType());
						map.put("description", description);
						map.put("pageNo", pageNo);
						map.put("name", description+"(第" + pageNo + "页)");
						map.put("employeeNumber", employeeNumber);
						mapList.add(map);
					}
				}
			}


		}

		//修改痕迹
		Map<String, Object> mapReviseRecord = new HashMap<>();
		mapReviseRecord.put("object", recordReview);
		mapReviseRecord.put("description", "修改痕迹");
		mapReviseRecord.put("name", "修改痕迹");
		mapReviseRecord.put("employeeNumber", employeeNumber);
		mapList.add(mapReviseRecord);

		return RestResult.ok(mapList);
	}

	@GetMapping(value = "/check")
	@ApiOperation(value = "记录表查询模块查看和导出操作校验")
	@ApiImplicitParams({@ApiImplicitParam(name = "objId", value = "objId", required = true),
			@ApiImplicitParam(name = "projectId", value = "项目id", required = true),
			@ApiImplicitParam(name = "type", value = "操作类型，查看:show，导出:export", required = true)})
	public RestResult check(@NotBlank String objId,@NotBlank String projectId,@NotBlank String type) {

		List<ProjectRegister> projectRegisterList = this.projectRegisterService.findAllByRangDeptIdList(this.getDeptIds());
		Set<String> projectIdSet = new HashSet<>();
		for(ProjectRegister projectRegister : projectRegisterList)
		{
			projectIdSet.add(projectRegister.getId());
		}

		// 查看操作校验
		if("show".equals(type))
		{
			if(!projectIdSet.contains(projectId))
			{
				return RestResult.failure("无此项目权限");
			}
			return RestResult.ok();
		}
		// 导出操作校验
		else if("export".equals(type))
		{
			if(!projectIdSet.contains(projectId))
			{
				return RestResult.failure("无此项目权限");
			}
			RecordReviewTable recordReviewTable = recordReviewTableRepository.findByObjId(objId);
			if(BusinessTableEnum.BRIDGETECHNICALCONDITION.getEntityName().equals(recordReviewTable.getType()) || BusinessTableEnum.TUNNELTECHNICALSTATUS.getEntityName().equals(recordReviewTable.getType()) || BusinessTableEnum.CULVERTTECHNICALSTATUS.getEntityName().equals(recordReviewTable.getType()))
			{
				return RestResult.ok();
			}
			else
			{
				return RestResult.failure("该表不支持导出");
			}
		}
		else
		{
			return RestResult.failure("参数type超出指定范围（查看:show，导出:export）");
		}
	}

	@PostMapping("/export")
	@ApiOperation(value = "记录表查看导出数据")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "objId", value = "objId", required = true, paramType = "query")
	})
	public ResponseEntity<byte[]> export(String objId) throws Exception
	{
        RecordReviewView recordReviewView = recordReviewViewRepository.findByObjId(objId);
		Map<String, Object> map = new HashMap<>();
		String templateFileName = "";
		String exprotFileName = recordReviewView.getProjectName() + "-" + recordReviewView.getTaskRegisterName() + "-" + recordReviewView.getTableName() + "-" + recordReviewView.getRecordCode();
		RecordReviewTable recordReviewTable = recordReviewTableRepository.findByObjId(objId);
		Map<String,String> imgSessionIdNameMap = new HashMap<>();
		if(BusinessTableEnum.BRIDGETECHNICALCONDITION.getEntityName().equals(recordReviewTable.getType()))
		{
			// JGLP05017桥梁技术状况试验检测记录表
			templateFileName = "recordreview_export_BridgeTechnicalCondition.xlsx";
			BridgeTechnicalCondition bean = bridgeTechnicalConditionService.findTopById(objId);
			BridgeTechnicalCondition bridgeTechnicalCondition = new BridgeTechnicalCondition();
			BeanUtil.copyProperties(bean,bridgeTechnicalCondition);
			dealObjectStringField(bridgeTechnicalCondition);
			map = BeanUtil.beanToMap(bridgeTechnicalCondition);

			// 项目名称
			String projectName = recordReviewView.getProjectName();
			map.put("projectName",projectName);
			//格式化检测日期
			if(Util.blank.isNotBlank(bridgeTechnicalCondition.getDetectDate()))
			{
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd");
				String detectDate = simpleDateFormat.format(bridgeTechnicalCondition.getDetectDate());
				map.put("detectDate",detectDate);
			}
			else
			{
				map.put("detectDate","/");
			}


			// 封装行数据
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = bridgeTechnicalConditionRowService.findByRecordReviewIdAndRowParentId(bridgeTechnicalCondition.getRecordReviewId(),bridgeTechnicalCondition.getId());
			List<BridgeTechnicalConditionRowExcelVO> bridgeTechnicalConditionRowExcelVOList = new ArrayList<>();
			int i = 1;
			for(BridgeTechnicalConditionRow bridgeTechnicalConditionRow : bridgeTechnicalConditionRowList)
			{
				BridgeTechnicalConditionRowExcelVO bridgeTechnicalConditionRowExcelVO = new BridgeTechnicalConditionRowExcelVO();
				BeanUtil.copyProperties(bridgeTechnicalConditionRow,bridgeTechnicalConditionRowExcelVO);
				bridgeTechnicalConditionRowExcelVO.setIndex(i);
				i++;
				bridgeTechnicalConditionRowExcelVO.setColValue();
				dealObjectStringField(bridgeTechnicalConditionRowExcelVO);
				bridgeTechnicalConditionRowExcelVOList.add(bridgeTechnicalConditionRowExcelVO);

				if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPictureNo()) && Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPictureSessionId()))
				{
					imgSessionIdNameMap.put(bridgeTechnicalConditionRow.getPictureSessionId(),bridgeTechnicalConditionRow.getPictureNo());
				}
				if(Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPhotoNo()) && Util.blank.isNotBlank(bridgeTechnicalConditionRow.getPhotoSessionId()))
				{
					imgSessionIdNameMap.put(bridgeTechnicalConditionRow.getPhotoSessionId(),bridgeTechnicalConditionRow.getPhotoNo());
				}
			}
			map.put("bridgeTechnicalConditionRowExcelVOList",bridgeTechnicalConditionRowExcelVOList);
		}
		else if(BusinessTableEnum.TUNNELTECHNICALSTATUS.getEntityName().equals(recordReviewTable.getType()))
		{
			// 隧道技术状况试验检测记录表
			templateFileName = "recordreview_export_TunnelTechnicalStatus.xlsx";
			TunnelTechnicalStatus bean = tunnelTechnicalStatusService.findTopById(objId);
			TunnelTechnicalStatus tunnelTechnicalStatus = new TunnelTechnicalStatus();
			BeanUtil.copyProperties(bean,tunnelTechnicalStatus);
			dealObjectStringField(tunnelTechnicalStatus);
			map = BeanUtil.beanToMap(tunnelTechnicalStatus);

			// 项目名称
            String projectName = recordReviewView.getProjectName();
            map.put("projectName",projectName);
			//格式化检测日期
			if(Util.blank.isNotBlank(tunnelTechnicalStatus.getDetectDate()))
			{
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd");
				String detectDate = simpleDateFormat.format(tunnelTechnicalStatus.getDetectDate());
				map.put("detectDate",detectDate);
			}
			else
			{
				map.put("detectDate","/");
			}


			// 封装行数据
			List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = tunnelTechnicalStatusRowService.findByRecordReviewIdAndRowParentId(tunnelTechnicalStatus.getRecordReviewId(),tunnelTechnicalStatus.getId());
			List<TunnelTechnicalStatusRowExcelVO> tunnelTechnicalStatusRowExcelVoList = new ArrayList<>();
			int i = 1;
			for(TunnelTechnicalStatusRow tunnelTechnicalStatusRow : tunnelTechnicalStatusRowList)
			{
				TunnelTechnicalStatusRowExcelVO tunnelTechnicalStatusRowExcelVO = new TunnelTechnicalStatusRowExcelVO();
				BeanUtil.copyProperties(tunnelTechnicalStatusRow,tunnelTechnicalStatusRowExcelVO);
				tunnelTechnicalStatusRowExcelVO.setIndex(i);
				i++;
				tunnelTechnicalStatusRowExcelVO.setColValue();
				dealObjectStringField(tunnelTechnicalStatusRowExcelVO);
				tunnelTechnicalStatusRowExcelVoList.add(tunnelTechnicalStatusRowExcelVO);

				if(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getImgCode()) && Util.blank.isNotBlank(tunnelTechnicalStatusRow.getImgSessionId()))
				{
					imgSessionIdNameMap.put(tunnelTechnicalStatusRow.getImgSessionId(),tunnelTechnicalStatusRow.getImgCode());
				}
				if(Util.blank.isNotBlank(tunnelTechnicalStatusRow.getPhotoCode()) && Util.blank.isNotBlank(tunnelTechnicalStatusRow.getPhotoSessionId()))
				{
					imgSessionIdNameMap.put(tunnelTechnicalStatusRow.getPhotoSessionId(),tunnelTechnicalStatusRow.getPhotoCode());
				}
			}
			map.put("tunnelTechnicalStatusRowExcelVoList",tunnelTechnicalStatusRowExcelVoList);

		}
		else if(BusinessTableEnum.CULVERTTECHNICALSTATUS.getEntityName().equals(recordReviewTable.getType()))
		{
			// 涵洞技术状况试验检测记录表
			templateFileName = "recordreview_export_CulvertTechnicalStatus.xlsx";
			CulvertTechnicalStatus bean = culvertTechnicalStatusService.findTopById(objId);
			CulvertTechnicalStatus culvertTechnicalStatus = new CulvertTechnicalStatus();
			BeanUtil.copyProperties(bean,culvertTechnicalStatus);
			dealObjectStringField(culvertTechnicalStatus);
			map = BeanUtil.beanToMap(culvertTechnicalStatus);

			// 项目名称
            String projectName = recordReviewView.getProjectName();
            map.put("projectName",projectName);
			//格式化检测日期
			if(Util.blank.isNotBlank(culvertTechnicalStatus.getDetectDate()))
			{
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy.MM.dd");
				String detectDate = simpleDateFormat.format(culvertTechnicalStatus.getDetectDate());
				map.put("detectDate",detectDate);
			}
			else
			{
				map.put("detectDate","/");
			}


			// 封装行数据
			List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = culvertTechnicalStatusRowService.findByRecordReviewIdAndRowParentId(culvertTechnicalStatus.getRecordReviewId(),culvertTechnicalStatus.getId());
			List<CulvertTechnicalStatusRowExcelVO> culvertTechnicalStatusRowExcelVOList = new ArrayList<>();
			int i = 1;
			for(CulvertTechnicalStatusRow culvertTechnicalStatusRow : culvertTechnicalStatusRowList)
			{
				CulvertTechnicalStatusRowExcelVO culvertTechnicalStatusRowExcelVO = new CulvertTechnicalStatusRowExcelVO();
				BeanUtil.copyProperties(culvertTechnicalStatusRow,culvertTechnicalStatusRowExcelVO);
				culvertTechnicalStatusRowExcelVO.setIndex(i);
				i++;
				culvertTechnicalStatusRowExcelVO.setColValue();
				dealObjectStringField(culvertTechnicalStatusRowExcelVO);
				culvertTechnicalStatusRowExcelVOList.add(culvertTechnicalStatusRowExcelVO);

				if(Util.blank.isNotBlank(culvertTechnicalStatusRow.getImgCode()) && Util.blank.isNotBlank(culvertTechnicalStatusRow.getImgSessionId()))
				{
					imgSessionIdNameMap.put(culvertTechnicalStatusRow.getImgSessionId(),culvertTechnicalStatusRow.getImgCode());
				}
				if(Util.blank.isNotBlank(culvertTechnicalStatusRow.getPhotoCode()) && Util.blank.isNotBlank(culvertTechnicalStatusRow.getPhotoSessionId()))
				{
					imgSessionIdNameMap.put(culvertTechnicalStatusRow.getPhotoSessionId(),culvertTechnicalStatusRow.getPhotoCode());
				}
			}
			map.put("culvertTechnicalStatusRowExcelVOList",culvertTechnicalStatusRowExcelVOList);
		}

		// 导出Excel
		String parentPath = Util.fileUtil.getFilePath() + File.separator + Util.uuid.get32UUID() + File.separator;
		System.out.println("RecordReviewViewController.expert导出目标路径：" + parentPath);
		String path = "";
		try {
			if(System.getProperties().getProperty("os.name").toUpperCase().contains("WINDOWS"))
			{
				URL url = this.getClass().getClassLoader().getResource("template/" + templateFileName);
				path = url.getPath().substring(1);
			}
			else
			{
				path = "/data/template/" + templateFileName;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		String excelFilePath = parentPath + exprotFileName + ".xlsx";
		ExcelUtils.getExcelFileByTemplate(map, path,excelFilePath);

		// 导出图片
		List<String> imgPathList = downloadImg(imgSessionIdNameMap,parentPath);

		// 生成压缩包
		String zipFileFullPath = parentPath + exprotFileName + ".zip";
		ZipUtils zc = new ZipUtils(zipFileFullPath);
		List<String> filePathList = new ArrayList<>();
		filePathList.add(excelFilePath);
		filePathList.addAll(imgPathList);

		String[] filePathArr = filePathList.toArray(new String[filePathList.size()]);
		zc.compress(
				filePathArr
		);

		// 获取文件byte字节数组
		byte[] fileByte;
		FileInputStream fis = new FileInputStream(new File(zipFileFullPath));
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		int len;
		byte[] buffer = new byte[1024];
		while ((len = fis.read(buffer)) != -1)
		{
			baos.write(buffer,0,len);
		}
		fileByte = baos.toByteArray();
		fis.close();
		baos.close();

		// 下载
		HttpHeaders headers = new HttpHeaders();
		headers.add("Content-Disposition", "attachment;filename=" + URLEncoder.encode(exprotFileName + ".zip", "UTF-8"));
		headers.add("filename", URLEncoder.encode(exprotFileName + ".zip", "UTF-8"));
		List<String> exposeHeaders = new ArrayList<>();
		exposeHeaders.add("filename");
		headers.setAccessControlExposeHeaders(exposeHeaders);
		return new ResponseEntity<>(fileByte, headers, HttpStatus.OK);
	}

	/**
	 * 处理对象中的String类型属性的空值，设置成/
	 * @author yeguanhong
	 * @date 2020-04-29 21:04:07
	 * @param object 目标对象
	 */
	private void dealObjectStringField(Object object)
	{
		Field[] fields = object.getClass().getDeclaredFields();
		for(Field filed : fields)
		{
			String name = "";
			try{
				// 获取属性名称
				name = filed.getName();

				// 将属性名称首字母大写，方便构造get，set方法
				name = name.substring(0,1).toUpperCase() + name.substring(1);

				// 判断是否String类型
				String type = filed.getGenericType().toString();
				if("class java.lang.String".equals(type))
				{
					Method getMethod = object.getClass().getMethod("get" + name);
					String value = (String)getMethod.invoke(object);
					if(Util.blank.isBlank(value))
					{
						Method setMethod = object.getClass().getMethod("set" + name, String.class);
						setMethod.invoke(object, "/");
					}
				}
			}catch (NoSuchMethodException e)
			{
				//System.out.println("No such method get" + name);
			}catch (IllegalAccessException | InvocationTargetException e)
			{
				e.printStackTrace();
			}
		}
	}

	private List<String> downloadImg(Map<String,String> map,String parentPath) throws Exception {

		List<String> imgFilePathList = new ArrayList<>();
		if(map.isEmpty())
		{
			return imgFilePathList;
		}
		StringBuilder sessionIds = new StringBuilder();
		for(Map.Entry<String,String> entry : map.entrySet())
		{
			if(sessionIds.length() > 0)
			{
				sessionIds.append(",");
				sessionIds.append(entry.getKey());
			}
			else
			{
				sessionIds.append(entry.getKey());
			}
		}

		RestResult<List<AttachmentVO>> result = fileFeign.findBySessionIds(sessionIds.toString());
		List<AttachmentVO> attachmentVOList = new ArrayList<>();
		if(RestCode.FAILURE.getCode()!=result.getCode())
		{
			attachmentVOList = result.getData();
		}

		for(AttachmentVO attachmentVO : attachmentVOList)
		{

			InputStream inputStream = null;
			FileOutputStream downloadFile = null;
			try {
				inputStream = minioClient.getObject(attachmentVO.getBucketName(),attachmentVO.getFileName());
				int index;
				byte[] bytes = new byte[1024];

				String targetFilePath = parentPath + File.separator + map.get(attachmentVO.getSessionId()) + "." + attachmentVO.getFileType();
				downloadFile = new FileOutputStream(targetFilePath);

				while ((index = inputStream.read(bytes)) != -1)
				{
					downloadFile.write(bytes, 0, index);
					downloadFile.flush();
				}
				imgFilePathList.add(targetFilePath);

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				if(inputStream != null)
				{
					inputStream.close();
				}
				if(downloadFile != null)
				{
					downloadFile.close();
				}

			}

		}

		return imgFilePathList;
	}
}
