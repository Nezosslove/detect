package com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文件管理
 * @author qianxinghui
 * @date 2022/4/1 14:26
 */
@Repository
public interface InspectionReportDetailRepository extends IBaseRepository<InspectionReportDetail, String>
{
    List<InspectionReportDetail> findByInspectionReportIdAndDelFlagOrderBySortOrder(String inspectionReportId,String delFlag);

    List<InspectionReportDetail> findByInspectionReportIdAndPartNameAndDelFlag(String inspectionReportId,String partName,String delFlag);
}
