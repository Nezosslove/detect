package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.core.repository.IBaseRepository;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:26
 */
@Repository
public interface TunnelTechnicalStatusRowRepository extends IBaseRepository<TunnelTechnicalStatusRow, String>
{
    List<TunnelTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(String recordReviewId, String rowParentId, Integer pageNo);

    List<TunnelTechnicalStatusRow> findByRowParentIdAndDelFlagOrderBySortOrder(String rowParentId, String delFlag);

    TunnelTechnicalStatusRow findByPhotoSessionIdAndDelFlag(String photoSessionId, String delFlag);

    TunnelTechnicalStatusRow findByImgSessionIdAndDelFlag(String imgSessionId,String delFlag);
}
