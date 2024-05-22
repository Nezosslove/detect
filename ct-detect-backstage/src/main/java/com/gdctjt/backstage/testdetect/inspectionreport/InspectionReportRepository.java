package com.gdctjt.backstage.testdetect.inspectionreport;

import com.gdctjt.backstage.testdetect.document.Document;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * 文件管理
 * @author qianxinghui
 * @date 2022/4/1 14:26
 */
@Repository
public interface InspectionReportRepository extends IBaseRepository<InspectionReport, String>
{

}
