package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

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
    /**
     * 根据Id获取对象
     * @author houxiaohui
     * @date 2022/8/5 8:40
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus
     */
    CulvertTechnicalStatus findTopById(String id);
}
