package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.core.repository.IBaseRepository;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CulvertTechnicalStatusRowRepository extends IBaseRepository<CulvertTechnicalStatusRow, String>
{
    List<CulvertTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(String recordReviewId, String rowParentId, Integer pageNo);


    List<CulvertTechnicalStatusRow> findByRowParentIdAndDelFlagOrderBySortOrder(String rowParentId, String delFlag);

    CulvertTechnicalStatusRow findByPhotoSessionIdAndDelFlag(String photoSessionId, String delFlag);

    CulvertTechnicalStatusRow findByImgSessionIdAndDelFlag(String imgSessionId,String delFlag);
}
