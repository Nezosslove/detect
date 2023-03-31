package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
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
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/businesstable/soillimitmoisture")
@AllArgsConstructor
@Api(value = "业务-土的界限含水率试验检测表",tags = "业务-土的界限含水率试验检测表")
public class SoilLimitMoistureController extends BackController<SoilLimitMoisture>
{
	private final ISoilLimitMoistureService soilLimitMoistureService;
	private final IRecordUserService recordService;
	private final IReviewUserService reviewService;
	private final IDetectUserService detectUserService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IRecordReviewService recordReviewService;
	private final ICompanyInfoService companyInfoService;
	private final CommonService commonService;
	private final IUserService userService;
	private final RecordReviewTableRepository recordReviewTableRepository;

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add(@NotBlank @RequestParam("recordReviewId") String recordReviewId)
	{
		// 处理默认值信息
		SoilLimitMoisture soilLimitMoisture = getDefaultValueEntity();
		CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
		//初始化检测单位
		if(Util.blank.isNotBlank(companyInfo))
		{
			soilLimitMoisture.setDeptName(companyInfo.getCompanyName());
		}
		//设置表编号
		String tableCodes = commonService.getTableCodes(SoilLimitMoisture.class.getSimpleName());
		if(Util.blank.isNotBlank(tableCodes))
		{
			soilLimitMoisture.setTableCodes(tableCodes);
		}
		//设置记录编号、项目名称、检测人
		RecordReview recordReview = recordReviewService.getOne(recordReviewId);
		if(Util.blank.isNotBlank(recordReview))
		{
//			soilLimitMoisture.setRecordCode(recordReview.getRecordCode());
			soilLimitMoisture.setProjectName(recordReview.getProjectName());
			soilLimitMoisture.setDetectUserIds(recordReview.getUserIds());
			soilLimitMoisture.setDetectUserNames(recordReview.getUserNames());
			soilLimitMoisture.setRecordReviewId(recordReviewId);
//			soilLimitMoisture.setRecordDate(recordReview.getRecordDate());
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
		List<SoilLimitMoisture> soilLimitMoistureList = this.soilLimitMoistureService.findByIdIn(objIdList);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
		Format formatCount = new DecimalFormat("000");
		User user = this.userService.getOne(getUserId());
		if(Util.blank.isNotBlank(soilLimitMoistureList))
		{
			SoilLimitMoisture entity = soilLimitMoistureList.get(0);
			int num = entity.getTotalPage()+1;
			soilLimitMoisture.setTotalPage(num);
			soilLimitMoisture.setPageNo(num);
			for(SoilLimitMoisture bean:soilLimitMoistureList)
			{
				bean.setTotalPage(num);
				this.soilLimitMoistureService.saveOrUpdate(bean);
			}
//			if(Util.blank.isNotBlank(recordReview)) {
//				soilLimitMoisture.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(num));
//			}
		}
		else
		{
//			if(Util.blank.isNotBlank(recordReview)) {
//				soilLimitMoisture.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(1));
//			}
			soilLimitMoisture.setTotalPage(1);
			soilLimitMoisture.setPageNo(1);
		}
		this.soilLimitMoistureService.saveOrUpdate(soilLimitMoisture);
		//保存中间表数据
		recordReviewTableService.save(recordReviewId, soilLimitMoisture.getId(), SoilLimitMoisture.class.getSimpleName());
		return toAddEditExt(soilLimitMoisture, extMap);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody SoilLimitMoisture soilLimitMoisture)
	{
		//T023485
		if(Util.blank.isNotBlank(soilLimitMoisture.getRecordReviewId()))
		{
			RecordReview recordReview = this.recordReviewService.getOne(soilLimitMoisture.getRecordReviewId());
			Date detectDate = this.soilLimitMoistureService.findRecordDateByRecordReviewId(soilLimitMoisture.getRecordReviewId());
			recordReview.setRecordDate(detectDate);
			this.recordReviewService.saveOrUpdate(recordReview);
		}
		revise(soilLimitMoisture);
		//保存中间表数据
		recordReviewTableService.save(soilLimitMoisture.getRecordReviewId(), soilLimitMoisture.getId(), SoilLimitMoisture.class.getSimpleName());
		//更新试验检测仪器设备编号
		recordReviewService.updateInstrumentCode(soilLimitMoisture.getRecordReviewId(), soilLimitMoisture.getEquipmentNo());
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(soilLimitMoisture.getId());
		RecordUserVO recordUserVO = recordService.getByBusKey(soilLimitMoisture.getId());
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(soilLimitMoisture.getId());
		DetectUserVO detectUserVO = detectUserService.getByBusKey(soilLimitMoisture.getId());
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(soilLimitMoisture, extMap);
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
		SoilLimitMoisture soilLimitMoisture = soilLimitMoistureService.findTopById(id);
		// 获取修订信息
		Map<String, Object> extMap = getEditShowReviseMap(id);
		RecordUserVO recordUserVO = recordService.getByBusKey(id);
		ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
		DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
		extMap.put("recordUserVO", recordUserVO);
		extMap.put("reviewUserVO", reviewUserVO);
		extMap.put("detectUserVO", detectUserVO);
		return toAddEditExt(soilLimitMoisture, extMap);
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
		soilLimitMoistureService.updatePageNum(id);
		return toOpSuccess();
	}
}
