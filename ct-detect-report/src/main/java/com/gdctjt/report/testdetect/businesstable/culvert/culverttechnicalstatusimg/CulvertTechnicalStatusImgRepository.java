package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatusimg;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * 涵洞技术状况试验检测记录表(附图）
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CulvertTechnicalStatusImgRepository extends IBaseRepository<CulvertTechnicalStatusImg, String>
{
    CulvertTechnicalStatusImg findTopById(String id);
}
