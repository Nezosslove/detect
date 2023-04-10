package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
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
 * JGLP05017桥梁技术状况试验检测记录表Controller
 * @author qianxinghui
 * @date 2022/06/17 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/bridgetechnicalcondition")
@AllArgsConstructor
@Api(value = "业务-桥梁技术状况试验检测记录表",tags = "业务-桥梁技术状况试验检测记录表")
public class BridgeTechnicalConditionController extends BackController<BridgeTechnicalCondition>
{
	private final IBridgeTechnicalConditionService bridgeTechnicalConditionService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IDetectUserService detectUserService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;
	private final CommonService commonService;
	private final ICompanyInfoService companyInfoService;
	private final RecordReviewTableRepository recordReviewTableRepository;
	private final IBridgeTechnicalConditionRowService bridgeTechnicalConditionRowService;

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
			BridgeTechnicalCondition bridgeTechnicalCondition = getDefaultValueEntity();
			CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
			//初始化检测单位
			if(Util.blank.isNotBlank(companyInfo))
			{
				bridgeTechnicalCondition.setDeptName(companyInfo.getCompanyName());
			}
			//设置表编号
			String tableCodes = commonService.getTableCodes(BridgeTechnicalCondition.class.getSimpleName());
			if(Util.blank.isNotBlank(tableCodes))
			{
				bridgeTechnicalCondition.setTableCodes(tableCodes);
			}
			//设置记录编号
			RecordReview recordReview = recordReviewService.getOne(recordReviewId);
			if(Util.blank.isNotBlank(recordReview))
			{
				// bridgeTechnicalCondition.setRecordCode(recordReview.getRecordCode());
				bridgeTechnicalCondition.setDetectUserIds(recordReview.getUserIds());
				bridgeTechnicalCondition.setDetectUserNames(recordReview.getUserNames());
				bridgeTechnicalCondition.setRecordReviewId(recordReviewId);
//				bridgeTechnicalCondition.setRecordDate(recordReview.getRecordDate());
			}
			Map<String, Object> extMap = new HashMap<>();
			RecordUserVO recordUserVO = recordService.getDefaultData();
			ReviewUserVO reviewUserVO = reviewService.getDefaultData();
			DetectUserVO detectUserVO = detectUserService.getDefaultData();
			extMap.put("recordUserVO", recordUserVO);
			extMap.put("reviewUserVO", reviewUserVO);
			extMap.put("detectUserVO", detectUserVO);
			bridgeTechnicalCondition.setTotalPage(1);
			this.bridgeTechnicalConditionService.saveOrUpdate(bridgeTechnicalCondition);
			// 默认创建一行（设置sortOrder为1）
			BridgeTechnicalConditionRow bridgeTechnicalConditionRow = this.bridgeTechnicalConditionRowService.addRow(recordReviewId, bridgeTechnicalCondition.getId());
			bridgeTechnicalCondition.setRowList(Collections.singletonList(bridgeTechnicalConditionRow));
			//保存中间表数据
			recordReviewTableService.save(recordReviewId, bridgeTechnicalCondition.getId(), BridgeTechnicalCondition.class.getSimpleName());
			return toAddEditExt(bridgeTechnicalCondition, fieldNameAndDictValueMap, extMap);
		}
		// 后续进入查询
		else
		{
			BridgeTechnicalCondition bridgeTechnicalCondition = this.bridgeTechnicalConditionService.getOne(recordReviewTableList.get(0).getObjId());
			// 查询行数据
			List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = this.bridgeTechnicalConditionRowService.findByRecordReviewIdAndRowParentId(recordReviewTableList.get(0)
					.getRecordReviewId(), bridgeTechnicalCondition.getId());
			bridgeTechnicalCondition.setRowList(bridgeTechnicalConditionRowList);
			this.bridgeTechnicalConditionService.updateTotalPage(bridgeTechnicalCondition.getRecordReviewId(),bridgeTechnicalCondition.getId());
			// 获取修订信息
			Map<String, Object> extMap = getEditShowReviseMap(bridgeTechnicalCondition.getId());
			RecordUserVO recordUserVO = recordService.getByBusKey(bridgeTechnicalCondition.getId());
			ReviewUserVO reviewUserVO = reviewService.getByBusKey(bridgeTechnicalCondition.getId());
			DetectUserVO detectUserVO = detectUserService.getByBusKey(bridgeTechnicalCondition.getId());
			extMap.put("recordUserVO", recordUserVO);
			extMap.put("reviewUserVO", reviewUserVO);
			extMap.put("detectUserVO", detectUserVO);
			return toAddEditExt(bridgeTechnicalCondition, fieldNameAndDictValueMap, extMap);
		}
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody BridgeTechnicalCondition bridgeTechnicalCondition)
	{
		revise(bridgeTechnicalCondition);
		if(Util.blank.isNotBlank(bridgeTechnicalCondition.getRecordReviewId()))
		{
			this.bridgeTechnicalConditionService.updateTotalPage(bridgeTechnicalCondition.getRecordReviewId(),bridgeTechnicalCondition.getId());
			RecordReview recordReview = this.recordReviewService.getOne(bridgeTechnicalCondition.getRecordReviewId());
			Date detectDate = this.bridgeTechnicalConditionService.findRecordDateByRecordReviewId(bridgeTechnicalCondition.getRecordReviewId());
			recordReview.setRecordDate(detectDate);
			this.recordReviewService.saveOrUpdate(recordReview);
			//保存试验检测实体数据
			recordReview.setInstrumentCode(bridgeTechnicalCondition.getInstrumentName());//主要仪器
			recordReviewService.saveOrUpdate(recordReview);
		}
		//保存中间表数据
		recordReviewTableService.save(bridgeTechnicalCondition.getRecordReviewId(), bridgeTechnicalCondition.getId(), BridgeTechnicalCondition.class.getSimpleName());


		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(bridgeTechnicalCondition.getId());
		RecordUserVO recordUserVO = recordService.getByBusKey(bridgeTechnicalCondition.getId());
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(bridgeTechnicalCondition.getId());
		DetectUserVO detectUserVO = detectUserService.getByBusKey(bridgeTechnicalCondition.getId());
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(bridgeTechnicalCondition, extMap);
	}

	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true, paramType = "query")})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		return edit(id);
	}

	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true, paramType = "query")})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		BridgeTechnicalCondition bridgeTechnicalCondition = bridgeTechnicalConditionService.findTopById(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUserVO recordUserVO = recordService.getByBusKey(id);
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
		DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(bridgeTechnicalCondition, extMap);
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
		bridgeTechnicalConditionService.updatePageNum(id);
		return toOpSuccess();
	}
}
