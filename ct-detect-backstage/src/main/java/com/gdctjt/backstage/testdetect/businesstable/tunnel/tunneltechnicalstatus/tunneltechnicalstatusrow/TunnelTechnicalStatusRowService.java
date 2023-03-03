package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusRowService extends BackService<TunnelTechnicalStatusRow> implements ITunnelTechnicalStatusRowService
{
    private final TunnelTechnicalStatusRowRepository tunnelTechnicalStatusRowRepository;
    private final ITunnelTechnicalStatusService tunnelTechnicalStatusService;

    @Override
    public TunnelTechnicalStatusRow addRow(String recordReviewId, String rowParentId)
    {
        //只有第一次进入后调用，其他由前端计算
        List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = this.tunnelTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, rowParentId);
        TunnelTechnicalStatusRow tunnelTechnicalStatusRow = new TunnelTechnicalStatusRow();
        tunnelTechnicalStatusRow.setRecordReviewId(recordReviewId);
        tunnelTechnicalStatusRow.setRowParentId(rowParentId);
        if (Util.blank.isNotBlank(tunnelTechnicalStatusRowList))
        {
            int size = tunnelTechnicalStatusRowList.size();
            int pageNo = size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal() + 1;
            tunnelTechnicalStatusRow.setPageNo(pageNo);
            int rowNo = size - (size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal()) * BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal();
            tunnelTechnicalStatusRow.setRowNo(rowNo + 1);
            // 设置总页数
            TunnelTechnicalStatus tunnelTechnicalStatus = this.tunnelTechnicalStatusService.getOne(rowParentId);
            tunnelTechnicalStatus.setTotalPage(tunnelTechnicalStatusRow.getPageNo());
            this.tunnelTechnicalStatusService.saveOrUpdate(tunnelTechnicalStatus);
        }
        else
        {
            tunnelTechnicalStatusRow.setPageNo(1);
            tunnelTechnicalStatusRow.setRowNo(1);
        }
        //设置sortOrder为1
        tunnelTechnicalStatusRow.setSortOrder(1L);
        return this.saveOrUpdate(tunnelTechnicalStatusRow);
    }

    @Override
    public List<TunnelTechnicalStatusRow> findByRecordReviewIdAndRowParentId(String recordReviewId, String rowParentId)
    {
        return this.tunnelTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, rowParentId);
    }
}
