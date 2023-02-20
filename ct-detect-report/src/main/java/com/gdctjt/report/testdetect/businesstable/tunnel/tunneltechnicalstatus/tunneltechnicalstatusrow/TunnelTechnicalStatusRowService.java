package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusRowService extends BaseService<TunnelTechnicalStatusRow> implements ITunnelTechnicalStatusRowService
{
    private final TunnelTechnicalStatusRowRepository tunnelTechnicalStatusRowRepository;

    @Override
    public List<TunnelTechnicalStatusRow> findByRecordReviewIdAndTableIdAndPageNo(String recordReviewId, String tableId, Integer pageNo)
    {
        return this.tunnelTechnicalStatusRowRepository.findByRecordReviewIdAndTableIdAndPageNoOrderBySortOrder(recordReviewId, tableId, pageNo);
    }
}
