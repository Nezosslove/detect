package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:26
 */
@Repository
public interface TunnelTechnicalStatusRepository extends IBaseRepository<TunnelTechnicalStatus, String>
{
    /**
     * 根据Id查找实体
     * @author houxiaohui
     * @date 2022/7/26 9:23
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus
     */
    TunnelTechnicalStatus findTopById(String id);
}
