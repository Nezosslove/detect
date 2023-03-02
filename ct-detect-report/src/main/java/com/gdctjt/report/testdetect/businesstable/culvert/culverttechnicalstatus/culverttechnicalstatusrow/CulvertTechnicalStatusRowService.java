package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusRowService extends BaseService<CulvertTechnicalStatusRow> implements ICulvertTechnicalStatusRowService
{
    private final CulvertTechnicalStatusRowRepository culvertTechnicalStatusRowRepository;

    @Override
    public List<CulvertTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo)
    {
        return this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(recordReviewId, rowParentId, pageNo);
    }
}
