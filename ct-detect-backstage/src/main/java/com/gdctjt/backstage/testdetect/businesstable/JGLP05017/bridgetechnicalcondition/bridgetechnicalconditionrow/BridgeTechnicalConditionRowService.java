package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.IBridgeTechnicalConditionService;
import com.gdctjt.core.utils.Util;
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
public class BridgeTechnicalConditionRowService extends BackService<BridgeTechnicalConditionRow> implements IBridgeTechnicalConditionRowService
{
    private final BridgeTechnicalConditionRowRepository bridgeTechnicalConditionRowRepository;
    private final IBridgeTechnicalConditionService bridgeTechnicalConditionService;

    @Override
    public BridgeTechnicalConditionRow addRow(String recordReviewId, String rowParentId)
    {
        //只有第一次进入后调用，其他由前端计算
        List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = this.bridgeTechnicalConditionRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, rowParentId);
        BridgeTechnicalConditionRow bridgeTechnicalConditionRow = new BridgeTechnicalConditionRow();
        bridgeTechnicalConditionRow.setRecordReviewId(recordReviewId);
        bridgeTechnicalConditionRow.setRowParentId(rowParentId);
        if (Util.blank.isNotBlank(bridgeTechnicalConditionRowList))
        {
            int size = bridgeTechnicalConditionRowList.size();
            int pageNo = size / BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal() + 1;
            bridgeTechnicalConditionRow.setPageNo(pageNo);
            int rowNo = size - (size / BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal()) * BusinessTableEnum.BRIDGETECHNICALCONDITION.getRowTotal();
            bridgeTechnicalConditionRow.setRowNo(rowNo + 1);
            // 设置总页数
            BridgeTechnicalCondition bridgeTechnicalCondition = this.bridgeTechnicalConditionService.getOne(rowParentId);
            bridgeTechnicalCondition.setTotalPage(bridgeTechnicalConditionRow.getPageNo());
            this.bridgeTechnicalConditionService.saveOrUpdate(bridgeTechnicalCondition);
        }
        else
        {
            bridgeTechnicalConditionRow.setPageNo(1);
            bridgeTechnicalConditionRow.setRowNo(1);
        }
        //设置sortOrder为1
        bridgeTechnicalConditionRow.setSortOrder(1L);
        return this.saveOrUpdate(bridgeTechnicalConditionRow);
    }

    @Override
    public List<BridgeTechnicalConditionRow> findByRecordReviewIdAndRowParentId(String recordReviewId, String rowParentId)
    {
        return this.bridgeTechnicalConditionRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, rowParentId);
    }
}
