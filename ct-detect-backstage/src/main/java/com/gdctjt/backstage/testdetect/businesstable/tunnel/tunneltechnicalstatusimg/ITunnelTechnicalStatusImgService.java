package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:18
 */
public interface ITunnelTechnicalStatusImgService extends IBackService<TunnelTechnicalStatusImg>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:05
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg.TunnelTechnicalStatusImg
     */
    TunnelTechnicalStatusImg findTopById(String id);
}
