package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:07
 */
@Validated
@RestController
@RequestMapping("/businesstable/tunneltechnicalstatusrow")
@AllArgsConstructor
@Api(value = "业务-隧道技术状况试验检测记录表行数据", tags = "业务-隧道技术状况试验检测记录表行数据")
public class TunnelTechnicalStatusRowController extends BackController<TunnelTechnicalStatusRow>
{
    private final ITunnelTechnicalStatusRowService tunnelTechnicalStatusRowService;
    private final ITunnelTechnicalStatusService tunnelTechnicalStatusService;

    @GetMapping(value = "addRow")
    @ApiOperation(value = "新增行")
    public RestResult addRow(@NotBlank @RequestParam("recordReviewId") String recordReviewId, @NotBlank @RequestParam("rowParentId") String rowParentId)
    {
        TunnelTechnicalStatusRow tunnelTechnicalStatusRow = this.tunnelTechnicalStatusRowService.addRow(recordReviewId, rowParentId);
        return toAddEdit(tunnelTechnicalStatusRow);
    }

    @PostMapping(value = "save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody TunnelTechnicalStatusRow tunnelTechnicalStatusRow)
    {
        tunnelTechnicalStatusService.updateTotalPage(tunnelTechnicalStatusRow.getRecordReviewId(),tunnelTechnicalStatusRow.getRowParentId());
        revise(tunnelTechnicalStatusRow);
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(tunnelTechnicalStatusRow.getId());
        return toAddEditExt(tunnelTechnicalStatusRow, extMap);
    }
}
