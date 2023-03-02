package com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.core.service.IService;

import java.util.List;

/**
 * JGLP05017桥梁技术状况试验检测记录表service
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
public interface IBridgeTechnicalConditionRowService extends IService<BridgeTechnicalConditionRow>
{
    List<BridgeTechnicalConditionRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo);
}
