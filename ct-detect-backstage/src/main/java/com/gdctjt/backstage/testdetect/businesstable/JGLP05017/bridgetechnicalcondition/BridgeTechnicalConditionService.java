package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRowRepository;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.IBridgeTechnicalConditionRowService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoisture;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoistureRepository;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * JGLP05017桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionService extends BackService<BridgeTechnicalCondition> implements IBridgeTechnicalConditionService
{
    private final BridgeTechnicalConditionRepository bridgeTechnicalConditionRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
    private final BridgeTechnicalConditionRowRepository bridgeTechnicalConditionRowRepository;
    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1;  i <= 4; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "componentName") || Util.str.startWith(fieldName, "componentNo") ||
                Util.str.startWith(fieldName, "diseaseType")|| Util.str.startWith(fieldName, "position")||
                Util.str.startWith(fieldName, "area")|| Util.str.startWith(fieldName, "length")||
                Util.str.startWith(fieldName, "width")|| Util.str.startWith(fieldName, "photoNo")||
                Util.str.startWith(fieldName, "pictureNo"));
    }

    @Override
    public List<BridgeTechnicalCondition> findByIdIn(List<String> idList)
    {
        return bridgeTechnicalConditionRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }

    @Override
    public List<BridgeTechnicalCondition> findByRecordReviewIdIn(List<String> recordReviewIdList)
    {
        return bridgeTechnicalConditionRepository.findByRecordReviewIdInAndDelFlag(recordReviewIdList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<BridgeTechnicalCondition> bridgeTechnicalConditionList = bridgeTechnicalConditionRepository.findByIdInAndDelFlag(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //todo 重新设置记录编号
        for(BridgeTechnicalCondition bridgeTechnicalCondition:bridgeTechnicalConditionList)
        {
            // bridgeTechnicalCondition.setPageNo(pageNo++);
            bridgeTechnicalCondition.setTotalPage(bridgeTechnicalCondition.getTotalPage()-1);
        }
        this.bridgeTechnicalConditionRepository.saveAll(bridgeTechnicalConditionList);
    }

    @Override
    public BridgeTechnicalCondition findTopById(String id)
    {
        return bridgeTechnicalConditionRepository.findTopById(id);
    }

    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<BridgeTechnicalCondition> bridgeTechnicalConditionList = this.bridgeTechnicalConditionRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(bridgeTechnicalConditionList))
        {
            BridgeTechnicalCondition bridgeTechnicalCondition = bridgeTechnicalConditionList.get(0);
            detectDate = bridgeTechnicalCondition.getDetectDate();
        }
        return detectDate;
    }

    @Override
    public void updateTotalPage(String recordReviewId,String id)
    {
        //只有第一次进入后调用，其他由前端计算
        List<BridgeTechnicalConditionRow> bridgeTechnicalConditionRowList = this.bridgeTechnicalConditionRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, id);
        if (Util.blank.isNotBlank(bridgeTechnicalConditionRowList))
        {
            int size = bridgeTechnicalConditionRowList.size();
            int pageNo = size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal() + 1;
            int rowNo = size - (size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal()) * BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal();
            // 设置总页数
            BridgeTechnicalCondition bridgeTechnicalCondition = this.getOne(id);
            bridgeTechnicalCondition.setTotalPage(pageNo);
            this.saveOrUpdate(bridgeTechnicalCondition);
        }
    }
}
