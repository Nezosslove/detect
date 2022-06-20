package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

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

    @GetMapping(value = "add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        // 处理默认值信息
        TunnelTechnicalStatus tunnelTechnicalStatus = getDefaultValueEntity();
        Map<String, Object> extMap = new HashMap<>();
        RecordUserVO recordUserVO = recordService.getDefaultData();
        ReviewUserVO reviewUserVO = reviewService.getDefaultData();
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        return toAddEditExt(tunnelTechnicalStatus, extMap);
    }
}
