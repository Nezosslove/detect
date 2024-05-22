package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JGLP02005c桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Repository
public interface BridgeTechnicalConditionRowRepository extends IBaseRepository<BridgeTechnicalConditionRow, String>
{
    List<BridgeTechnicalConditionRow> findByRecordReviewIdAndRowParentIdOrderBySortOrder(String recordReviewId, String rowParentId);


    List<BridgeTechnicalConditionRow> findByRecordReviewIdInOrderBySortOrder(List<String> recordReviewId);
}
