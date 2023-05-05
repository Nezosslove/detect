package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.ITunnelTechnicalStatusRowService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRowRepository;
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
 * @date 2022/6/20 10:16
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusService extends BackService<TunnelTechnicalStatus> implements ITunnelTechnicalStatusService
{
    private final TunnelTechnicalStatusRepository tunnelTechnicalStatusRepository;
    private final RecordReviewTableRepository recordReviewTableRepository;
    private final TunnelTechnicalStatusRowRepository tunnelTechnicalStatusRowRepository;

    @Override
    public TunnelTechnicalStatus findTopById(String id)
    {
        return tunnelTechnicalStatusRepository.findTopById(id);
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
        // 是否为:部件名称/里程桩号/位置/病害类型/照片编号/图片编号
        return (Util.str.startWith(fieldName, "partNameRow") || Util.str.startWith(fieldName, "mileageRow") || Util.str.startWith(fieldName, "positionRow") ||
                Util.str.startWith(fieldName, "diseaseTypeRow") || Util.str.startWith(fieldName, "photoCodeRow") || Util.str.startWith(fieldName, "imgCodeRow"));
    }

    @Override
    public List<TunnelTechnicalStatus> findByIdIn(List<String> idList)
    {
        return tunnelTechnicalStatusRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }

    @Override
    public void updatePageNum(String id)
    {
        //重新排页码
        RecordReviewTable recordReviewTable = this.recordReviewTableRepository.findByObjId(id);
        List<RecordReviewTable> recordReviewTableList =this.recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewTable.getRecordReviewId(),"正常",Constant.entity.YES);
        List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
        List<TunnelTechnicalStatus> tunnelTechnicalStatusList = tunnelTechnicalStatusRepository.findByIdInAndDelFlag(objIdList, Constant.entity.YES);
        int pageNo = 1;
        for(TunnelTechnicalStatus tunnelTechnicalStatus:tunnelTechnicalStatusList)
        {
            // tunnelTechnicalStatus.setPageNo(pageNo++);
            tunnelTechnicalStatus.setTotalPage(tunnelTechnicalStatus.getTotalPage()-1);
        }
        this.tunnelTechnicalStatusRepository.saveAll(tunnelTechnicalStatusList);
    }

    @Override
    public void updateTotalPage(String recordReviewId,String id)
    {
        //只有第一次进入后调用，其他由前端计算
        List<TunnelTechnicalStatusRow> tunnelTechnicalStatusRowList = this.tunnelTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, id);
        if (Util.blank.isNotBlank(tunnelTechnicalStatusRowList))
        {
            int size = tunnelTechnicalStatusRowList.size();
            int pageNo = size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal() + 1;
            int rowNo = size - (size / BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal()) * BusinessTableEnum.TUNNELTECHNICALSTATUS.getRowTotal();
            // 设置总页数
            TunnelTechnicalStatus tunnelTechnicalStatus = this.getOne(id);
            tunnelTechnicalStatus.setTotalPage(pageNo);
            this.saveOrUpdate(tunnelTechnicalStatus);
        }
    }


    @Override
    public Date findRecordDateByRecordReviewId(String recordReviewId)
    {
        List<TunnelTechnicalStatus> tunnelTechnicalStatusList = this.tunnelTechnicalStatusRepository.findByRecordReviewIdAndDelFlagOrderByDetectDate(recordReviewId,Constant.operate.YES);
        Date detectDate = null;
        if(Util.blank.isNotBlank(tunnelTechnicalStatusList))
        {
            TunnelTechnicalStatus tunnelTechnicalStatus = tunnelTechnicalStatusList.get(0);
            detectDate = tunnelTechnicalStatus.getDetectDate();
        }
        return detectDate;
    }
}
