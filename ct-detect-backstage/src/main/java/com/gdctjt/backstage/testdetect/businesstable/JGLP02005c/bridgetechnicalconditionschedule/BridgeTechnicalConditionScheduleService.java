package com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalConditionRepository;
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
 * JGLP02005c桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionScheduleService extends BackService<BridgeTechnicalConditionSchedule> implements IBridgeTechnicalConditionScheduleService
{
    private final BridgeTechnicalConditionScheduleRepository bridgeTechnicalConditionScheduleRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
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
        return (Util.str.startWith(fieldName, "attachmentId") || Util.str.startWith(fieldName, "componentNo") ||
                Util.str.startWith(fieldName, "diseaseType")|| Util.str.startWith(fieldName, "pictureNumber")||
                Util.str.startWith(fieldName, "diseasePage"));
    }

    @Override
    public List<BridgeTechnicalConditionSchedule> findByIdIn(List<String> idList)
    {
        return bridgeTechnicalConditionScheduleRepository.findByIdInAndDelFlagOrderByPageNo(idList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<BridgeTechnicalConditionSchedule> bridgeTechnicalConditionScheduleList = bridgeTechnicalConditionScheduleRepository.findByIdInAndDelFlagOrderByPageNo(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //todo 重新设置记录编号
        for(BridgeTechnicalConditionSchedule bridgeTechnicalConditionSchedule:bridgeTechnicalConditionScheduleList)
        {
            bridgeTechnicalConditionSchedule.setPageNo(pageNo++);
            bridgeTechnicalConditionSchedule.setTotalPage(bridgeTechnicalConditionSchedule.getTotalPage()-1);
        }
        this.bridgeTechnicalConditionScheduleRepository.saveAll(bridgeTechnicalConditionScheduleList);
    }

    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<BridgeTechnicalConditionSchedule> bridgeTechnicalConditionScheduleList = this.bridgeTechnicalConditionScheduleRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(bridgeTechnicalConditionScheduleList))
        {
            BridgeTechnicalConditionSchedule bridgeTechnicalStatus = bridgeTechnicalConditionScheduleList.get(0);
            detectDate = bridgeTechnicalStatus.getDetectDate();
        }
        return detectDate;
    }
}
