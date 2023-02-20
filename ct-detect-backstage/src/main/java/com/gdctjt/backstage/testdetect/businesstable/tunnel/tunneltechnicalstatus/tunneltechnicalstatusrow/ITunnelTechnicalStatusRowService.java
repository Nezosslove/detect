package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
public interface ITunnelTechnicalStatusRowService extends IBackService<TunnelTechnicalStatusRow>
{

    TunnelTechnicalStatusRow addRow(String recordReviewId, String tableId);

    List<TunnelTechnicalStatusRow> findByRecordReviewIdAndTableId(String recordReviewId, String tableId);
}
