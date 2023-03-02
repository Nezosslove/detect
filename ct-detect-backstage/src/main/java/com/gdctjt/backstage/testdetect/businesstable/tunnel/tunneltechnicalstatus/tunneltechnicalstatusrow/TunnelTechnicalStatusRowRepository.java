package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:26
 */
@Repository
public interface TunnelTechnicalStatusRowRepository extends IBaseRepository<TunnelTechnicalStatusRow, String>
{
    List<TunnelTechnicalStatusRow> findByRecordReviewIdAndRowParentIdOrderBySortOrder(String recordReviewId, String rowParentId);
}
