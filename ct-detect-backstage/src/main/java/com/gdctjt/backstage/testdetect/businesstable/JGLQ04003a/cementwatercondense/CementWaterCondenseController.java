package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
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
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表 Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/cementwatercondense")
@AllArgsConstructor
@Api(value = "业务-水泥标准稠度用水量、凝结时间试验检测记录表", tags = "业务-水泥标准稠度用水量、凝结时间试验检测记录表")
public class CementWaterCondenseController extends BackController<CementWaterCondense> {
	private final ICementWaterCondenseService cementWaterCondenseService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;
	private final ICompanyInfoService companyInfoService;
	private final CommonService commonService;
	private final IDetectUserService detectUserService;
	private final IUserService userService;
	private final RecordReviewTableRepository recordReviewTableRepository;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add(@NotBlank @RequestParam("recordReviewId") String recordReviewId)
	{
		// 处理默认值信息
		CementWaterCondense cementWaterCondense = getDefaultValueEntity();
		CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
		//初始化检测单位
		if(Util.blank.isNotBlank(companyInfo))
		{
			cementWaterCondense.setDeptName(companyInfo.getCompanyName());
		}
		//设置表编号
		String tableCodes = commonService.getTableCodes(CementWaterCondense.class.getSimpleName());
		if(Util.blank.isNotBlank(tableCodes))
		{
			cementWaterCondense.setTableCodes(tableCodes);
		}
		//设置记录编号、项目名称、检测人
		RecordReview recordReview = recordReviewService.getOne(recordReviewId);
		if(Util.blank.isNotBlank(recordReview))
		{
			cementWaterCondense.setRecordCode(recordReview.getRecordCode());
			cementWaterCondense.setProjectName(recordReview.getProjectName());
			cementWaterCondense.setDetectUserIds(recordReview.getUserIds());
			cementWaterCondense.setDetectUserNames(recordReview.getUserNames());
		}
		Map<String, Object> extMap = new HashMap<>();
		RecordUserVO recordUserVO = recordService.getDefaultData();
		ReviewUserVO reviewUserVO = reviewService.getDefaultData();
		DetectUserVO detectUserVO = detectUserService.getDefaultData();
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		//修改第几页共几页
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdAndStatus(recordReviewId,"正常");
		List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
		List<CementWaterCondense> cementWaterCondenseList = this.cementWaterCondenseService.findByIdIn(objIdList);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
		Format formatCount = new DecimalFormat("000");
		User user = this.userService.getOne(getUserId());
		if(Util.blank.isNotBlank(cementWaterCondenseList))
		{
			CementWaterCondense entity = cementWaterCondenseList.get(0);
			int num = entity.getTotalPage()+1;
			cementWaterCondense.setTotalPage(num);
			cementWaterCondense.setPageNo(num);
			for(CementWaterCondense bean:cementWaterCondenseList)
			{
				bean.setTotalPage(num);
				this.cementWaterCondenseService.saveOrUpdate(bean);
			}
			if(Util.blank.isNotBlank(recordReview)) {
				cementWaterCondense.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(num));
			}
		}
		else
		{
			if(Util.blank.isNotBlank(recordReview)) {
				cementWaterCondense.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(1));
			}
			cementWaterCondense.setTotalPage(1);
			cementWaterCondense.setPageNo(1);
		}
		this.cementWaterCondenseService.saveOrUpdate(cementWaterCondense);
		//保存中间表数据
		recordReviewTableService.save(cementWaterCondense.getRecordReviewId(), cementWaterCondense.getId(), CementWaterCondense.class.getSimpleName());
		return toAddEditExt(cementWaterCondense, extMap);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody CementWaterCondense cementWaterCondense)
	{
		revise(cementWaterCondense);
		//保存中间表数据
		recordReviewTableService.save(cementWaterCondense.getRecordReviewId(), cementWaterCondense.getId(), CementWaterCondense.class.getSimpleName());
		//更新试验检测仪器设备编号
		recordReviewService.updateInstrumentCode(cementWaterCondense.getRecordReviewId(), cementWaterCondense.getEquipmentNo());
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(cementWaterCondense.getId());
		RecordUserVO recordUserVO = recordService.getByBusKey(cementWaterCondense.getId());
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(cementWaterCondense.getId());
		DetectUserVO detectUserVO = detectUserService.getByBusKey(cementWaterCondense.getId());
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(cementWaterCondense, extMap);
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
		CementWaterCondense cementWaterCondense = cementWaterCondenseService.findTopById(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUserVO recordUserVO = recordService.getByBusKey(id);
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
		DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(cementWaterCondense, extMap);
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
		cementWaterCondenseService.updatePageNum(id);
		return toOpSuccess();
	}

//	@GetMapping(value = "updateOrder")
//	@ApiOperation(value = "编辑")
//	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
//	public RestResult updateOrder(@NotBlank @RequestParam("recordReviewId") String recordReviewId)
//	{
//		//修改第几页共几页
//		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdAndStatus(recordReviewId,"正常");
//		List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
//		List<CementWaterCondense> cementWaterCondenseList = this.cementWaterCondenseService.findByIdIn(objIdList);
//		if(Util.blank.isNotBlank(cementWaterCondenseList))
//		{
//			int num = cementWaterCondenseList.size();
//			for(CementWaterCondense bean:cementWaterCondenseList)
//			{
//				bean.setTotalPage(num);
//				this.cementWaterCondenseService.saveOrUpdate(bean);
//			}
//		}
//		return RestResult.ok();
//	}
}
