package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * JGLP05017桥梁技术状况试验检测记录表service
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
public interface IBridgeTechnicalConditionRowService extends IBackService<BridgeTechnicalConditionRow>
{

    BridgeTechnicalConditionRow addRow(String recordReviewId, String rowParentId);

    List<BridgeTechnicalConditionRow> findByRecordReviewIdAndRowParentId(String recordReviewId, String rowParentId);
}
