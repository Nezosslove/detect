package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:27
 */
@Repository
public interface TunnelTechnicalStatusImgRepository extends IBaseRepository<TunnelTechnicalStatusImg, String>
{
    /**
     * 根据Id查找实体
     * @author houxiaohui
     * @date 2022/7/26 9:24
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.TunnelTechnicalStatusImg
     */
    TunnelTechnicalStatusImg findTopById(String id);
}
