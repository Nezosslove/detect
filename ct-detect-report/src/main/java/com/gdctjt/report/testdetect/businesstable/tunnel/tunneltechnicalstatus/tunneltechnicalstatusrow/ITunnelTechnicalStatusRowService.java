package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.core.service.IService;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
public interface ITunnelTechnicalStatusRowService extends IService<TunnelTechnicalStatusRow>
{
    List<TunnelTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo);
}
