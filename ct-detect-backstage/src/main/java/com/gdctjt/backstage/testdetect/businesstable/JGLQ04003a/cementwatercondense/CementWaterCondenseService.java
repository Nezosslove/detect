package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoisture;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CementWaterCondenseService extends BackService<CementWaterCondense> implements ICementWaterCondenseService
{
    private final CementWaterCondenseRepository cementWaterCondenseRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
    @Override
    public CementWaterCondense findTopById(String id)
    {
        return cementWaterCondenseRepository.findTopById(id);
    }

    @Override
    public List<CementWaterCondense> findByIdIn(List<String> idList)
    {
        return cementWaterCondenseRepository.findByIdInAndDelFlagOrderByPageNo(idList,Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<CementWaterCondense> cementWaterCondenseList = cementWaterCondenseRepository.findByIdInAndDelFlagOrderByPageNo(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //todo 重新设置记录编号
        for(CementWaterCondense cementWaterCondense:cementWaterCondenseList)
        {
            cementWaterCondense.setPageNo(pageNo++);
            cementWaterCondense.setTotalPage(cementWaterCondense.getTotalPage()-1);
        }
        this.cementWaterCondenseRepository.saveAll(cementWaterCondenseList);
    }

    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<CementWaterCondense> cementWaterCondenseList = this.cementWaterCondenseRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(cementWaterCondenseList))
        {
            CementWaterCondense cementWaterCondense = cementWaterCondenseList.get(0);
            detectDate = cementWaterCondense.getDetectDate();
        }
        return detectDate;
    }

}
