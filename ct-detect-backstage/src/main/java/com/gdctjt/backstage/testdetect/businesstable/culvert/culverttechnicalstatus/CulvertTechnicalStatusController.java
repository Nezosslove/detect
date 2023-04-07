package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.ICulvertTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUserVO;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.backstage.testdetect.common.CommonService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.*;

/**
 * 涵洞技术状况试验检测记录表 Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/culverttechnicalstatus")
@AllArgsConstructor
@Api(value = "业务-涵洞技术状况试验检测记录表", tags = "业务-涵洞技术状况试验检测记录表")
public class CulvertTechnicalStatusController extends BackController<CulvertTechnicalStatus> {
	private final ICulvertTechnicalStatusService culvertTechnicalStatusService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IDetectUserService detectUserService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;
	private final ICompanyInfoService companyInfoService;
	private final CommonService commonService;
	private final RecordReviewTableRepository recordReviewTableRepository;
	private final ICulvertTechnicalStatusRowService culvertTechnicalStatusRowService;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add(@NotBlank @RequestParam("recordReviewId") String recordReviewId)
	{
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewId(recordReviewId);
		// 数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("isAdd", "isAdd");
		fieldNameAndDictValueMap.put("trend", "trend");
		fieldNameAndDictValueMap.put("scale", "scale");
		fieldNameAndDictValueMap.put("importance", "importance");
		fieldNameAndDictValueMap.put("featureUnit", "featureUnit");
		fieldNameAndDictValueMap.put("detectBasis", "JCYJ");
		// 第一次进入初始化
		if (Util.blank.isBlank(recordReviewTableList))
		{
			// 处理默认值信息
			CulvertTechnicalStatus culvertTechnicalStatus = getDefaultValueEntity();
			CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
			//初始化检测单位
			if(Util.blank.isNotBlank(companyInfo))
			{
				culvertTechnicalStatus.setDeptName(companyInfo.getCompanyName());
			}
			//设置表编号
			String tableCodes = commonService.getTableCodes(CulvertTechnicalStatus.class.getSimpleName());
			if(Util.blank.isNotBlank(tableCodes))
			{
				culvertTechnicalStatus.setTableCodes(tableCodes);
			}
			//设置记录编号、检测人
			RecordReview recordReview = recordReviewService.getOne(recordReviewId);
			if(Util.blank.isNotBlank(recordReview))
			{
				// culvertTechnicalStatus.setRecordCode(recordReview.getRecordCode());
				culvertTechnicalStatus.setDetectUserIds(recordReview.getUserIds());
				culvertTechnicalStatus.setDetectUserNames(recordReview.getUserNames());
				culvertTechnicalStatus.setRecordReviewId(recordReviewId);
//				culvertTechnicalStatus.setRecordDate(recordReview.getRecordDate());
			}
			Map<String, Object> extMap = new HashMap<>();
			RecordUserVO recordUserVO = recordService.getDefaultData();
			ReviewUserVO reviewUserVO = reviewService.getDefaultData();
			DetectUserVO detectUserVO = detectUserService.getDefaultData();
			extMap.put("recordUserVO", recordUserVO);
			extMap.put("reviewUserVO", reviewUserVO);
			extMap.put("detectUserVO", detectUserVO);
			culvertTechnicalStatus.setTotalPage(1);
			this.culvertTechnicalStatusService.saveOrUpdate(culvertTechnicalStatus);
			// 默认创建一行（设置sortOrder为1）
			CulvertTechnicalStatusRow culvertTechnicalStatusRow = this.culvertTechnicalStatusRowService.addRow(recordReviewId, culvertTechnicalStatus.getId());
			culvertTechnicalStatus.setRowList(Collections.singletonList(culvertTechnicalStatusRow));
			//保存中间表数据
			recordReviewTableService.save(recordReviewId, culvertTechnicalStatus.getId(), CulvertTechnicalStatus.class.getSimpleName());
			return toAddEditExt(culvertTechnicalStatus, fieldNameAndDictValueMap, extMap);
		}
		// 后续进入查询
		else
		{
			CulvertTechnicalStatus culvertTechnicalStatus = this.culvertTechnicalStatusService.getOne(recordReviewTableList.get(0).getObjId());
			// 查询行数据
			List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = this.culvertTechnicalStatusRowService.findByRecordReviewIdAndRowParentId(recordReviewTableList.get(0)
					.getRecordReviewId(), culvertTechnicalStatus.getId());
			culvertTechnicalStatus.setRowList(culvertTechnicalStatusRowList);
			this.culvertTechnicalStatusService.updateTotalPage(culvertTechnicalStatus.getRecordReviewId(),culvertTechnicalStatus.getId());
			// 获取修订信息
			Map<String, Object> extMap = getEditShowReviseMap(culvertTechnicalStatus.getId());
			RecordUserVO recordUserVO = recordService.getByBusKey(culvertTechnicalStatus.getId());
			ReviewUserVO reviewUserVO = reviewService.getByBusKey(culvertTechnicalStatus.getId());
			DetectUserVO detectUserVO = detectUserService.getByBusKey(culvertTechnicalStatus.getId());
			extMap.put("recordUserVO", recordUserVO);
			extMap.put("reviewUserVO", reviewUserVO);
			extMap.put("detectUserVO", detectUserVO);
			return toAddEditExt(culvertTechnicalStatus, fieldNameAndDictValueMap, extMap);
		}
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody CulvertTechnicalStatus culvertTechnicalStatus)
	{
		revise(culvertTechnicalStatus);
		if(Util.blank.isNotBlank(culvertTechnicalStatus.getRecordReviewId()))
		{
			this.culvertTechnicalStatusService.updateTotalPage(culvertTechnicalStatus.getRecordReviewId(),culvertTechnicalStatus.getId());
			RecordReview recordReview = this.recordReviewService.getOne(culvertTechnicalStatus.getRecordReviewId());
			Date detectDate = this.culvertTechnicalStatusService.findRecordDateByRecordReviewId(culvertTechnicalStatus.getRecordReviewId());
			recordReview.setRecordDate(detectDate);
			this.recordReviewService.saveOrUpdate(recordReview);
		}
		//保存中间表数据
		recordReviewTableService.save(culvertTechnicalStatus.getRecordReviewId(), culvertTechnicalStatus.getId(), CulvertTechnicalStatus.class.getSimpleName());
		//更新试验检测仪器设备编号
		recordReviewService.updateInstrumentCode(culvertTechnicalStatus.getRecordReviewId(), culvertTechnicalStatus.getInstrumentCode());
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(culvertTechnicalStatus.getId());
		RecordUserVO recordUserVO = recordService.getByBusKey(culvertTechnicalStatus.getId());
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(culvertTechnicalStatus.getId());
		DetectUserVO detectUserVO = detectUserService.getByBusKey(culvertTechnicalStatus.getId());
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(culvertTechnicalStatus, extMap);
	}

	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		return edit(id);
	}

	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		CulvertTechnicalStatus culvertTechnicalStatus = culvertTechnicalStatusService.findTopById(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUserVO recordUserVO = recordService.getByBusKey(id);
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
		DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(culvertTechnicalStatus, extMap);
	}

	@GetMapping(value = "/cancel")
	@ApiOperation(value = "作废表")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "表Id", required = true)})
	public RestResult cancel(@NotBlank @RequestParam(value = "id") String id)
	{
		RecordReviewTable recordReviewTable = recordReviewTableRepository.findByObjId(id);
		if(Util.blank.isBlank(recordReviewTable))
		{
			return RestResult.ok("该表未进行编辑过，不会保存到服务器，仅作删除处理。");
		}
		//设置状态为已作废
		recordReviewTableService.updateStatus(id, DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
		//作废重新排序
		culvertTechnicalStatusService.updatePageNum(id);
		return toOpSuccess();
	}
}
