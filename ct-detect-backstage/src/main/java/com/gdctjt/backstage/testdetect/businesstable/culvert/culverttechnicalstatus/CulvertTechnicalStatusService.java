package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow.CulvertTechnicalStatusRowRepository;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 *涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusService extends BackService<CulvertTechnicalStatus> implements ICulvertTechnicalStatusService
{
    private final CulvertTechnicalStatusRepository culvertTechnicalStatusRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
    private final CulvertTechnicalStatusRowRepository culvertTechnicalStatusRowRepository;

    public CulvertTechnicalStatus findTopById(String id)
    {
        return culvertTechnicalStatusRepository.findTopById(id);
    }

    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1; i <= 17; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "componentCodeRow") || Util.str.startWith(fieldName, "componentNameRow") || Util.str.startWith(fieldName, "positionRow") ||
                Util.str.startWith(fieldName, "diseaseTypeRow") || Util.str.startWith(fieldName, "photoCodeRow") || Util.str.startWith(fieldName, "imgCodeRow"));
    }

    @Override
    public List<CulvertTechnicalStatus> findByIdIn(List<String> idList)
    {
        return culvertTechnicalStatusRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<CulvertTechnicalStatus> culvertTechnicalStatusList = culvertTechnicalStatusRepository.findByIdInAndDelFlag(objIdList, Constant.entity.YES);
        int pageNo = 1;
        //重新设置记录编号
        for(CulvertTechnicalStatus culvertTechnicalStatus:culvertTechnicalStatusList)
        {
            // culvertTechnicalStatus.setPageNo(pageNo++);
            culvertTechnicalStatus.setTotalPage(culvertTechnicalStatus.getTotalPage()-1);
        }
        this.culvertTechnicalStatusRepository.saveAll(culvertTechnicalStatusList);
    }

    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<CulvertTechnicalStatus> culvertTechnicalStatusList = this.culvertTechnicalStatusRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(culvertTechnicalStatusList))
        {
            CulvertTechnicalStatus culvertTechnicalStatus = culvertTechnicalStatusList.get(0);
            detectDate = culvertTechnicalStatus.getDetectDate();
        }
        return detectDate;
    }

    @Override
    public void updateTotalPage(String recordReviewId,String id)
    {
        //只有第一次进入后调用，其他由前端计算
        List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, id);
        if (Util.blank.isNotBlank(culvertTechnicalStatusRowList))
        {
            int size = culvertTechnicalStatusRowList.size();
            int pageNo = size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal() + 1;
            int rowNo = size - (size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal()) * BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal();
            // 设置总页数
            CulvertTechnicalStatus culvertTechnicalStatus = this.getOne(id);
            culvertTechnicalStatus.setTotalPage(pageNo);
            this.saveOrUpdate(culvertTechnicalStatus);
        }
    }

}
