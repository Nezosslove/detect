package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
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
 * @author houxiaohui
 * @date 2022/6/21 14:17
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalStatusService extends BackService<BridgeTechnicalStatus> implements IBridgeTechnicalStatusService
{
    private final BridgeTechnicalStatusRepository bridgeTechnicalStatusRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
    @Override
    public BridgeTechnicalStatus findTopById(String id)
    {
        return bridgeTechnicalStatusRepository.findTopById(id);
    }

    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1; i <= 20; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "partNameRow") || Util.str.startWith(fieldName, "numRow"));
    }

    @Override
    public List<BridgeTechnicalStatus> findByIdIn(List<String> idList)
    {
        return bridgeTechnicalStatusRepository.findByIdInAndDelFlagOrderByPageNo(idList, Constant.entity.YES);
    }

    @Override
    public List<BridgeTechnicalStatus> findByRecordReviewIdIn(List<String> recordReviewIdIdList)
    {
        return bridgeTechnicalStatusRepository.findByRecordReviewIdInAndDelFlagOrderByPageNo(recordReviewIdIdList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<BridgeTechnicalStatus> bridgeTechnicalStatusList = bridgeTechnicalStatusRepository.findByIdInAndDelFlagOrderByPageNo(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //todo 重新设置记录编号
        for(BridgeTechnicalStatus bridgeTechnicalStatus:bridgeTechnicalStatusList)
        {
            bridgeTechnicalStatus.setPageNo(pageNo++);
            bridgeTechnicalStatus.setTotalPage(bridgeTechnicalStatus.getTotalPage()-1);
        }
        this.bridgeTechnicalStatusRepository.saveAll(bridgeTechnicalStatusList);
    }

    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<BridgeTechnicalStatus> bridgeTechnicalStatusList = this.bridgeTechnicalStatusRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(bridgeTechnicalStatusList))
        {
            BridgeTechnicalStatus bridgeTechnicalStatus = bridgeTechnicalStatusList.get(0);
            detectDate = bridgeTechnicalStatus.getDetectDate();
        }
        return detectDate;
    }

}
