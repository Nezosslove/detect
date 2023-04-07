package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUserVO;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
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
 * @author houxiaohui
 * @date 2022/6/20 10:07
 */
@Validated
@RestController
@RequestMapping("/businesstable/tunneltechnicalstatus")
@AllArgsConstructor
@Api(value = "业务-隧道技术状况试验检测记录表", tags = "业务-隧道技术状况试验检测记录表")
public class TunnelTechnicalStatusController extends BackController<TunnelTechnicalStatus>
{
    private final IRecordUserService recordService;
    private final IReviewUserService reviewService;
    private final IRecordReviewTableService recordReviewTableService;
    private final ITunnelTechnicalStatusService tunnelTechnicalStatusService;
    private final IRecordReviewService recordReviewService;
    private final ICompanyInfoService companyInfoService;
    private final CommonService commonService;
    private final IDetectUserService detectUserService;
    private final IUserService userService;
    private final RecordReviewTableRepository recordReviewTableRepository;
    private final ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService;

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
            TunnelTechnicalStatus tunnelTechnicalStatus = getDefaultValueEntity();
            CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
            //初始化检测单位
            if (Util.blank.isNotBlank(companyInfo))
            {
                tunnelTechnicalStatus.setDeptName(companyInfo.getCompanyName());
            }
            //设置表编号
            String tableCodes = commonService.getTableCodes(TunnelTechnicalStatus.class.getSimpleName());
            if (Util.blank.isNotBlank(tableCodes))
            {
                tunnelTechnicalStatus.setTableCodes(tableCodes);
            }
            //设置记录编号、检测人
            RecordReview recordReview = recordReviewService.getOne(recordReviewId);
            if (Util.blank.isNotBlank(recordReview))
            {
                // tunnelTechnicalStatus.setRecordCode(recordReview.getRecordCode());
                tunnelTechnicalStatus.setDetectUserIds(recordReview.getUserIds());
                tunnelTechnicalStatus.setDetectUserNames(recordReview.getUserNames());
                tunnelTechnicalStatus.setRecordReviewId(recordReviewId);
//                tunnelTechnicalStatus.setRecordDate(recordReview.getRecordDate());
            }
            Map<String, Object> extMap = new HashMap<>();
            RecordUserVO recordUserVO = recordService.getDefaultData();
            ReviewUserVO reviewUserVO = reviewService.getDefaultData();
            DetectUserVO detectUserVO = detectUserService.getDefaultData();
            extMap.put("recordUserVO", recordUserVO);
            extMap.put("reviewUserVO", reviewUserVO);
            extMap.put("detectUserVO", detectUserVO);
            tunnelTechnicalStatus.setTotalPage(1);
            this.tunnelTechnicalStatusService.saveOrUpdate(tunnelTechnicalStatus);
            this.tunnelTechnicalStatusService.updateTotalPage(tunnelTechnicalStatus.getRecordReviewId(),tunnelTechnicalStatus.getId());
            // 默认创建一行（设置sortOrder为1）
            TunnelTechnicalStatusRow tunnelTechnicalStatusRow = this.tunnelTechnicalStatusRowService.addRow(recordReviewId, tunnelTechnicalStatus.getId());
            tunnelTechnicalStatus.setRowList(Collections.singletonList(tunnelTechnicalStatusRow));
            //保存中间表数据
            recordReviewTableService.save(recordReviewId, tunnelTechnicalStatus.getId(), TunnelTechnicalStatus.class.getSimpleName());
            return toAddEditExt(tunnelTechnicalStatus, fieldNameAndDictValueMap, extMap);
        }
        else
        {
            TunnelTechnicalStatus tunnelTechnicalStatus = this.tunnelTechnicalStatusService.getOne(recordReviewTableList.get(0).getObjId());
            this.tunnelTechnicalStatusService.updateTotalPage(tunnelTechnicalStatus.getRecordReviewId(),tunnelTechnicalStatus.getId());
            // 查询行数据
            List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = this.tunnelTechnicalStatusRowService.findByRecordReviewIdAndRowParentId(recordReviewTableList.get(0)
                    .getRecordReviewId(), tunnelTechnicalStatus.getId());
            tunnelTechnicalStatus.setRowList(tunnelTechnicalStatusRowList);
            // 获取修订信息
            Map<String, Object> extMap = getEditShowReviseMap(tunnelTechnicalStatus.getId());
            RecordUserVO recordUserVO = recordService.getByBusKey(tunnelTechnicalStatus.getId());
            ReviewUserVO reviewUserVO = reviewService.getByBusKey(tunnelTechnicalStatus.getId());
            DetectUserVO detectUserVO = detectUserService.getByBusKey(tunnelTechnicalStatus.getId());
            extMap.put("recordUserVO", recordUserVO);
            extMap.put("reviewUserVO", reviewUserVO);
            extMap.put("detectUserVO", detectUserVO);
            return toAddEditExt(tunnelTechnicalStatus, fieldNameAndDictValueMap, extMap);
        }
    }

    @PostMapping(value = "save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody TunnelTechnicalStatus tunnelTechnicalStatus)
    {
        revise(tunnelTechnicalStatus);
        //T023485
        if(Util.blank.isNotBlank(tunnelTechnicalStatus.getRecordReviewId()))
        {
            this.tunnelTechnicalStatusService.updateTotalPage(tunnelTechnicalStatus.getRecordReviewId(),tunnelTechnicalStatus.getId());
            RecordReview recordReview = this.recordReviewService.getOne(tunnelTechnicalStatus.getRecordReviewId());
            Date detectDate = this.tunnelTechnicalStatusService.findRecordDateByRecordReviewId(tunnelTechnicalStatus.getRecordReviewId());
            recordReview.setRecordDate(detectDate);
            this.recordReviewService.saveOrUpdate(recordReview);
        }
        revise(tunnelTechnicalStatus);
        //保存中间表数据
        recordReviewTableService.save(tunnelTechnicalStatus.getRecordReviewId(), tunnelTechnicalStatus.getId(), TunnelTechnicalStatus.class.getSimpleName());
        //更新试验检测仪器设备编号
        recordReviewService.updateInstrumentCode(tunnelTechnicalStatus.getRecordReviewId(), tunnelTechnicalStatus.getInstrumentCode());
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(tunnelTechnicalStatus.getId());
        RecordUserVO recordUserVO = recordService.getByBusKey(tunnelTechnicalStatus.getId());
        ReviewUserVO reviewUserVO = reviewService.getByBusKey(tunnelTechnicalStatus.getId());
        DetectUserVO detectUserVO = detectUserService.getByBusKey(tunnelTechnicalStatus.getId());
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        extMap.put("detectUserVO", detectUserVO);
        return toAddEditExt(tunnelTechnicalStatus, extMap);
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
        TunnelTechnicalStatus tunnelTechnicalStatus = tunnelTechnicalStatusService.findTopById(id);
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(id);
        RecordUserVO recordUserVO = recordService.getByBusKey(id);
        ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
        DetectUserVO detectUserVO = detectUserService.getByBusKey(id);
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        extMap.put("detectUserVO", detectUserVO);
        return toAddEditExt(tunnelTechnicalStatus, extMap);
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
        //重新排序
        tunnelTechnicalStatusService.updatePageNum(id);
        return toOpSuccess();
    }
}
