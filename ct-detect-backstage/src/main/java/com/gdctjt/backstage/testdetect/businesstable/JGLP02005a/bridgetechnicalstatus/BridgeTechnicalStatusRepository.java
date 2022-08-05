package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:24
 */
@Repository
public interface BridgeTechnicalStatusRepository extends IBaseRepository<BridgeTechnicalStatus, String>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    BridgeTechnicalStatus findTopById(String id);
}
