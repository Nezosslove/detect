package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.core.service.IService;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;

import java.util.List;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
public interface ITunnelTechnicalStatusRowService extends IService<TunnelTechnicalStatusRow>
{
    List<TunnelTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo);

    List<TunnelTechnicalStatusRow> findByRowParentId(String rowParentId);

    Map<String,TunnelTechnicalStatusRow> findByAttachmentId(String attachmentId);
}
