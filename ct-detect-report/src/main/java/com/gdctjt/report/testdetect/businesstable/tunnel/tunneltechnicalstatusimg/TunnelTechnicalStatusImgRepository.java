package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:27
 */
@Repository
public interface TunnelTechnicalStatusImgRepository extends IBaseRepository<TunnelTechnicalStatusImg, String>
{
    TunnelTechnicalStatusImg findTopById(String id);
}
