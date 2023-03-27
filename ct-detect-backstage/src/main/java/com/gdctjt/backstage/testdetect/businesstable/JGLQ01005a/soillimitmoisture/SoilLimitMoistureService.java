package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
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
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class SoilLimitMoistureService extends BackService<SoilLimitMoisture> implements ISoilLimitMoistureService
{
    private final SoilLimitMoistureRepository soilLimitMoistureRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
    @Override
    public SoilLimitMoisture findTopById(String id)
    {
        return soilLimitMoistureRepository.findTopById(id);
    }

    //获取盒号所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed1 = "boxNumberFirst";
        String filed2 = "boxNumberSecond";
        for (int i = 1; i <= 6; i++)
        {
            fieldNameList.add(filed1 + i);
            fieldNameList.add(filed2 + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return Util.str.startWith(fieldName, "boxNumber");
    }

    @Override
    public List<SoilLimitMoisture> findByIdIn(List<String> idList)
    {
        return soilLimitMoistureRepository.findByIdInAndDelFlagOrderByPageNo(idList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<SoilLimitMoisture> soilLimitMoistureList = soilLimitMoistureRepository.findByIdInAndDelFlagOrderByPageNo(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //todo 重新设置记录编号
        for(SoilLimitMoisture soilLimitMoisture:soilLimitMoistureList)
        {
            soilLimitMoisture.setPageNo(pageNo++);
            soilLimitMoisture.setTotalPage(soilLimitMoisture.getTotalPage()-1);
        }
        this.soilLimitMoistureRepository.saveAll(soilLimitMoistureList);
    }

    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<SoilLimitMoisture> soilLimitMoistureList = this.soilLimitMoistureRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(soilLimitMoistureList))
        {
            SoilLimitMoisture soilLimitMoisture = soilLimitMoistureList.get(0);
            detectDate = soilLimitMoisture.getDetectDate();
        }
        return detectDate;
    }
}
