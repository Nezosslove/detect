package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.core.service.IService;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:18
 */
public interface ITunnelTechnicalStatusImgService extends IService<TunnelTechnicalStatusImg>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:05
     * @param id	id
     * @return com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.TunnelTechnicalStatusImg
     */
    TunnelTechnicalStatusImg findTopById(String id);
}
