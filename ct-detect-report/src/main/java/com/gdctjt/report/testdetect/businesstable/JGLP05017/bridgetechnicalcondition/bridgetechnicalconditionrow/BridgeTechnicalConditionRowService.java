package com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * JGLP05017桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionRowService extends BaseService<BridgeTechnicalConditionRow> implements IBridgeTechnicalConditionRowService
{
    private final BridgeTechnicalConditionRowRepository bridgeTechnicalConditionRowRepository;

    @Override
    public List<BridgeTechnicalConditionRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo)
    {
        return this.bridgeTechnicalConditionRowRepository.findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(recordReviewId, rowParentId, pageNo);
    }
}
