package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CulvertTechnicalStatusRepository extends IBaseRepository<CulvertTechnicalStatus, String>
{
    CulvertTechnicalStatus findTopById(String id);
}
