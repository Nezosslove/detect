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
    public CulvertTechnicalStatusRow addRow(String recordReviewId, String tableId)
    {
        List<CulvertTechnicalStatusRow> culvertTechnicalStatusRowList = this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndTableIdOrderBySortOrder(recordReviewId, tableId);
        CulvertTechnicalStatusRow culvertTechnicalStatusRow = new CulvertTechnicalStatusRow();
        culvertTechnicalStatusRow.setRecordReviewId(recordReviewId);
        culvertTechnicalStatusRow.setTableId(tableId);
        if (Util.blank.isNotBlank(culvertTechnicalStatusRowList))
        {
            int size = culvertTechnicalStatusRowList.size();
            int pageNo = size / BusinessTableEnum.CULVERTTECHNICALSTATUS.getRowTotal() + 1;
            culvertTechnicalStatusRow.setPageNo(pageNo);
            int rowNo = size - (size / BusinessTableEnum.CULVERTTECHNICALSTATUS.getRowTotal()) * BusinessTableEnum.CULVERTTECHNICALSTATUS.getRowTotal();
            culvertTechnicalStatusRow.setRowNo(rowNo + 1);
            // 设置总页数
            CulvertTechnicalStatus culvertTechnicalStatus = this.culvertTechnicalStatusService.getOne(tableId);
            culvertTechnicalStatus.setTotalPage(culvertTechnicalStatusRow.getPageNo());
            this.culvertTechnicalStatusService.saveOrUpdate(culvertTechnicalStatus);
        }
        else
        {
            culvertTechnicalStatusRow.setPageNo(1);
            culvertTechnicalStatusRow.setRowNo(1);
        }
        return this.saveOrUpdate(culvertTechnicalStatusRow);
    }

    @Override
    public List<CulvertTechnicalStatusRow> findByRecordReviewIdAndTableId(String recordReviewId, String tableId)
    {
        return this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndTableIdOrderBySortOrder(recordReviewId, tableId);
    }
}
