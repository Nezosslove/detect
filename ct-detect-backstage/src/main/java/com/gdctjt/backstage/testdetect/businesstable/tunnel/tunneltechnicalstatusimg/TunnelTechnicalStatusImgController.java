package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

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
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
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
 * @author houxiaohui
 * @date 2022/6/20 10:07
 */
@Validated
@RestController
@RequestMapping("/businesstable/tunneltechnicalstatusimg")
@AllArgsConstructor
@Api(value = "业务-隧道技术状况试验检测记录表（附图）", tags = "业务-隧道技术状况试验检测记录表（附图）")
public class TunnelTechnicalStatusImgController extends BackController<TunnelTechnicalStatusImg>
{
    private final IRecordUserService recordService;
    private final IReviewUserService reviewService;
    private final IRecordReviewTableService recordReviewTableService;
    private final ITunnelTechnicalStatusImgService tunnelTechnicalStatusImgService;
    private final ICompanyInfoService companyInfoService;
    private final CommonService commonService;
    private final IRecordReviewService recordReviewService;
    private final IDetectUserService detectUserService;
    private final IUserService userService;
    private final RecordReviewTableRepository recordReviewTableRepository;

    @GetMapping(value = "add")
    @ApiOperation(value = "新增")
    public RestResult add(@NotBlank @RequestParam("recordReviewId") String recordReviewId)
    {
        // 处理默认值信息
        TunnelTechnicalStatusImg tunnelTechnicalStatusImg = getDefaultValueEntity();
        CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
        //初始化检测单位
        if(Util.blank.isNotBlank(companyInfo))
        {
            tunnelTechnicalStatusImg.setDeptName(companyInfo.getCompanyName());
        }
        //设置表编号
        String tableCodes = commonService.getTableCodes(TunnelTechnicalStatusImg.class.getSimpleName());
        if(Util.blank.isNotBlank(tableCodes))
        {
            tunnelTechnicalStatusImg.setTableCodes(tableCodes);
        }
        //设置记录编号
        RecordReview recordReview = recordReviewService.getOne(recordReviewId);
        if(Util.blank.isNotBlank(recordReview))
        {
            tunnelTechnicalStatusImg.setRecordCode(recordReview.getRecordCode());
            tunnelTechnicalStatusImg.setDetectUserIds(recordReview.getUserIds());
            tunnelTechnicalStatusImg.setDetectUserNames(recordReview.getUserNames());
            tunnelTechnicalStatusImg.setRecordReviewId(recordReviewId);
            tunnelTechnicalStatusImg.setRecordDate(recordReview.getRecordDate());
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
        List<TunnelTechnicalStatusImg> tunnelTechnicalStatusImgList = this.tunnelTechnicalStatusImgService.findByIdIn(objIdList);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        Format formatCount = new DecimalFormat("000");
        User user = this.userService.getOne(getUserId());
        if(Util.blank.isNotBlank(tunnelTechnicalStatusImgList))
        {
            TunnelTechnicalStatusImg entity = tunnelTechnicalStatusImgList.get(0);
            int num = entity.getTotalPage()+1;
            tunnelTechnicalStatusImg.setTotalPage(num);
            tunnelTechnicalStatusImg.setPageNo(num);
            for(TunnelTechnicalStatusImg bean:tunnelTechnicalStatusImgList)
            {
                bean.setTotalPage(num);
                this.tunnelTechnicalStatusImgService.saveOrUpdate(bean);
            }
            if(Util.blank.isNotBlank(recordReview)) {
                tunnelTechnicalStatusImg.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(num));
            }
        }
        else
        {
            if(Util.blank.isNotBlank(recordReview)) {
                tunnelTechnicalStatusImg.setRecordCode(recordReview.getRecordCode() +"-"+ simpleDateFormat.format(new Date())+"-"+user.getEmployeeNumber()+formatCount.format(1));
            }
            tunnelTechnicalStatusImg.setTotalPage(1);
            tunnelTechnicalStatusImg.setPageNo(1);
        }
        this.tunnelTechnicalStatusImgService.saveOrUpdate(tunnelTechnicalStatusImg);
        return toAddEditExt(tunnelTechnicalStatusImg, extMap);
    }

    @PostMapping(value = "save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody TunnelTechnicalStatusImg tunnelTechnicalStatusImg)
    {
        revise(tunnelTechnicalStatusImg);
        //保存中间表数据
        recordReviewTableService.save(tunnelTechnicalStatusImg.getRecordReviewId(), tunnelTechnicalStatusImg.getId(), TunnelTechnicalStatusImg.class.getSimpleName());
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(tunnelTechnicalStatusImg.getId());
        RecordUserVO recordUserVO = recordService.getByBusKey(tunnelTechnicalStatusImg.getId());
        ReviewUserVO reviewUserVO = reviewService.getByBusKey(tunnelTechnicalStatusImg.getId());
        DetectUserVO detectUserVO = detectUserService.getByBusKey(tunnelTechnicalStatusImg.getId());
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        extMap.put("detectUserVO", detectUserVO);
        return toAddEditExt(tunnelTechnicalStatusImg, extMap);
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
        TunnelTechnicalStatusImg tunnelTechnicalStatusImg = tunnelTechnicalStatusImgService.findTopById(id);
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(id);
        RecordUserVO recordUserVO = recordService.getByBusKey(id);
        ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
        DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        extMap.put("detectUserVO", detectUserVO);
        return toAddEditExt(tunnelTechnicalStatusImg, extMap);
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
        tunnelTechnicalStatusImgService.updatePageNum(id);
        return toOpSuccess();
    }
}
