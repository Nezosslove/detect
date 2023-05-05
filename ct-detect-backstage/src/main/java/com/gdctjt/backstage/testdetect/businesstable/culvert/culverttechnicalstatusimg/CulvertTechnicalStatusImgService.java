package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *涵洞技术状况试验检测记录表(附图）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusImgService extends BackService<CulvertTechnicalStatusImg> implements ICulvertTechnicalStatusImgService
{
    private final CulvertTechnicalStatusImgRepository culvertTechnicalStatusImgRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;

    @Override
    public CulvertTechnicalStatusImg findTopById(String id)
    {
        return culvertTechnicalStatusImgRepository.findTopById(id);
    }

    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1; i <= 4; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "componentCode") || Util.str.startWith(fieldName, "diseaseType") ||
                Util.str.startWith(fieldName, "imgCode"));
    }

    @Override
    public List<CulvertTechnicalStatusImg> findByIdIn(List<String> idList)
    {
        return culvertTechnicalStatusImgRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<CulvertTechnicalStatusImg> culvertTechnicalStatusImgList = culvertTechnicalStatusImgRepository.findByIdInAndDelFlagOrderByPageNo(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //重新设置记录编号
        for(CulvertTechnicalStatusImg culvertTechnicalStatusImg:culvertTechnicalStatusImgList)
        {
            culvertTechnicalStatusImg.setPageNo(pageNo++);
            culvertTechnicalStatusImg.setTotalPage(culvertTechnicalStatusImg.getTotalPage()-1);
        }
        this.culvertTechnicalStatusImgRepository.saveAll(culvertTechnicalStatusImgList);
    }
}
