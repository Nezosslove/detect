package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.ICulvertTechnicalStatusService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusRowService extends BackService<CulvertTechnicalStatusRow> implements ICulvertTechnicalStatusRowService
{
    private final CulvertTechnicalStatusRowRepository culvertTechnicalStatusRowRepository;
    private final ICulvertTechnicalStatusService culvertTechnicalStatusService;

    @Override
    public CulvertTechnicalStatusRow addRow(String recordReviewId, String rowParentId)
    {
        //只有第一次进入后调用，其他由前端计算
        List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, rowParentId);
        CulvertTechnicalStatusRow culvertTechnicalStatusRow = new CulvertTechnicalStatusRow();
        culvertTechnicalStatusRow.setRecordReviewId(recordReviewId);
        culvertTechnicalStatusRow.setRowParentId(rowParentId);
        if (Util.blank.isNotBlank(culvertTechnicalStatusRowList))
        {
            int size = culvertTechnicalStatusRowList.size();
            int pageNo = size / BusinessTableEnum.CULVERTTECHNICALSTATUS.getRowTotal() + 1;
            culvertTechnicalStatusRow.setPageNo(pageNo);
            int rowNo = size - (size / BusinessTableEnum.CULVERTTECHNICALSTATUS.getRowTotal()) * BusinessTableEnum.CULVERTTECHNICALSTATUS.getRowTotal();
            culvertTechnicalStatusRow.setRowNo(rowNo + 1);
            // 设置总页数
            CulvertTechnicalStatus culvertTechnicalStatus = this.culvertTechnicalStatusService.getOne(rowParentId);
            culvertTechnicalStatus.setTotalPage(culvertTechnicalStatusRow.getPageNo());
            this.culvertTechnicalStatusService.saveOrUpdate(culvertTechnicalStatus);
        }
        else
        {
            culvertTechnicalStatusRow.setPageNo(1);
            culvertTechnicalStatusRow.setRowNo(1);
        }
        //设置sortOrder为1
        culvertTechnicalStatusRow.setSortOrder(1L);
        return this.saveOrUpdate(culvertTechnicalStatusRow);
    }

    @Override
    public List<CulvertTechnicalStatusRow> findByRecordReviewIdAndRowParentId(String recordReviewId, String rowParentId)
    {
        return this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdOrderBySortOrder(recordReviewId, rowParentId);
    }
}
