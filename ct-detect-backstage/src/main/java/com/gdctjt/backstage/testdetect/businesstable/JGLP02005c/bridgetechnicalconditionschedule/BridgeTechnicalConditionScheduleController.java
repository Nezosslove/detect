package com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg.CulvertTechnicalStatusImg;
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
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * JGLP02005c桥梁技术状况试验检测记录表Controller
 * @author qianxinghui
 * @date 2022/06/17 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/bridgetechnicalconditionschedule")
@AllArgsConstructor
@Api(value = "业务-桥梁技术状况试验检测记录表",tags = "业务-桥梁技术状况试验检测记录表")
public class BridgeTechnicalConditionScheduleController extends BackController<BridgeTechnicalConditionSchedule>
{
	private final IBridgeTechnicalConditionScheduleService bridgeTechnicalConditionScheduleService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IDetectUserService detectUserService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;
	private final CommonService commonService;
	private final ICompanyInfoService companyInfoService;
	private final IUserService userService;
	private final RecordReviewTableRepository recordReviewTableRepository;
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add(@NotBlank @RequestParam("recordReviewId") String recordReviewId)
	{
		// 处理默认值信息
		BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule = getDefaultValueEntity();
		CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
		//初始化检测单位
		if(Util.blank.isNotBlank(companyInfo))
		{
			bridgeTechnicalConditionSchedule.setDeptName(companyInfo.getCompanyName());
		}
		//设置表编号
		String tableCodes = commonService.getTableCodes(CulvertTechnicalStatus.class.getSimpleName());
		if(Util.blank.isNotBlank(tableCodes))
		{
			bridgeTechnicalConditionSchedule.setTableCodes(tableCodes);
		}
		//设置记录编号、检测人
		RecordReview recordReview = recordReviewService.getOne(recordReviewId);
		if(Util.blank.isNotBlank(recordReview))
		{
			bridgeTechnicalConditionSchedule.setDetectUserIds(recordReview.getUserIds());
			bridgeTechnicalConditionSchedule.setDetectUserNames(recordReview.getUserNames());
			bridgeTechnicalConditionSchedule.setRecordReviewId(recordReviewId);
//			bridgeTechnicalConditionSchedule.setRecordDate(recordReview.getRecordDate());
		}
		RecordUserVO recordUserVO = recordService.getDefaultData();
		ReviewUserVO reviewUserVO = reviewService.getDefaultData();
		DetectUserVO detectUserVO = detectUserService.getDefaultData();
		Map<String, Object> extMap = new HashMap<>();
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		//修改第几页共几页
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdAndStatus(recordReviewId,"正常");
		List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
		List<BridgeTechnicalConditionSchedule> bridgeTechnicalConditionScheduleList = this.bridgeTechnicalConditionScheduleService.findByIdIn(objIdList);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
		Format formatCount = new DecimalFormat("000");
		User user = this.userService.getOne(getUserId());
		if(Util.blank.isNotBlank(bridgeTechnicalConditionScheduleList))
		{
			BridgeTechnicalConditionSchedule entity = bridgeTechnicalConditionScheduleList.get(0);
			int num = entity.getTotalPage()+1;
			bridgeTechnicalConditionSchedule.setTotalPage(num);
			bridgeTechnicalConditionSchedule.setPageNo(num);
			for(BridgeTechnicalConditionSchedule bean:bridgeTechnicalConditionScheduleList)
			{
				bean.setTotalPage(num);
				this.bridgeTechnicalConditionScheduleService.saveOrUpdate(bean);
			}

//			if(Util.blank.isNotBlank(recordReview)) {
//				bridgeTechnicalConditionSchedule.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(num));
//			}
		}
		else
		{
//			if(Util.blank.isNotBlank(recordReview)) {
//				bridgeTechnicalConditionSchedule.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(1));
//			}
			bridgeTechnicalConditionSchedule.setTotalPage(1);
			bridgeTechnicalConditionSchedule.setPageNo(1);
		}
		this.bridgeTechnicalConditionScheduleService.saveOrUpdate(bridgeTechnicalConditionSchedule);
		//保存中间表数据
		recordReviewTableService.save(recordReviewId, bridgeTechnicalConditionSchedule.getId(), BridgeTechnicalConditionSchedule.class.getSimpleName());
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule)
	{
		revise(bridgeTechnicalConditionSchedule);
		if(Util.blank.isNotBlank(bridgeTechnicalConditionSchedule.getRecordReviewId()))
		{
			RecordReview recordReview = this.recordReviewService.getOne(bridgeTechnicalConditionSchedule.getRecordReviewId());
			Date detectDate = this.bridgeTechnicalConditionScheduleService.findRecordDateByRecordReviewId(bridgeTechnicalConditionSchedule.getRecordReviewId());
			recordReview.setRecordDate(detectDate);
			this.recordReviewService.saveOrUpdate(recordReview);
		}
		//保存中间表数据
		recordReviewTableService.save(bridgeTechnicalConditionSchedule.getRecordReviewId(), bridgeTechnicalConditionSchedule.getId(), BridgeTechnicalConditionSchedule.class.getSimpleName());
		// 获取修订信息
		RecordUserVO recordUserVO = recordService.getByBusKey(bridgeTechnicalConditionSchedule.getId());
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(bridgeTechnicalConditionSchedule.getId());
		DetectUserVO detectUserVO = detectUserService.getByBusKey(bridgeTechnicalConditionSchedule.getId());
		Map<String, Object> extMap = getEditShowReviseMap(bridgeTechnicalConditionSchedule.getId());
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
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
		BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule = bridgeTechnicalConditionScheduleService.getOne(id);
		RecordUserVO recordUserVO = recordService.getByBusKey(id);
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
		DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(bridgeTechnicalConditionSchedule, extMap);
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
		bridgeTechnicalConditionScheduleService.updatePageNum(id);
		return toOpSuccess();
	}
}
