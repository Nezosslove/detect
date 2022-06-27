package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:26
 */
@Repository
public interface TunnelTechnicalStatusRepository extends IBaseRepository<TunnelTechnicalStatus, String>
{
    TunnelTechnicalStatus findTopById(String id);
}
