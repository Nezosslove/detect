package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICulvertTechnicalStatusRowService extends IBackService<CulvertTechnicalStatusRow>
{
    /**
     * 新增一行
     * @author leiyunhong
     * @date 2023-02-17 10:02:07
     * @param recordReviewId 试验检测实体id
     * @param rowParentId 表头实体id
     */
    CulvertTechnicalStatusRow addRow(String recordReviewId, String rowParentId);

    /**
     * 查询行数据
     * @author leiyunhong
     * @date 2023-02-17 10:36:40
     * @param recordReviewId
     * @param rowParentId
     */
    List<CulvertTechnicalStatusRow> findByRecordReviewIdAndRowParentId(String recordReviewId, String rowParentId);
}
