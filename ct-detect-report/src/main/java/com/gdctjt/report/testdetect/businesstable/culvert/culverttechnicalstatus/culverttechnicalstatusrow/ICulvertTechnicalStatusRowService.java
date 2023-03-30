package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.core.service.IService;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;

import java.util.List;
import java.util.Map;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICulvertTechnicalStatusRowService extends IService<CulvertTechnicalStatusRow>
{

    /**
     * 查询行数据
     * @author leiyunhong
     * @date 2023-02-17 10:36:40
     * @param recordReviewId
     * @param rowParentId
     */
    List<CulvertTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo);

    List<CulvertTechnicalStatusRow> findByRowParentId(String rowParentId);

    Map<String,CulvertTechnicalStatusRow> findByAttachmentId(String attachmentId);
}
