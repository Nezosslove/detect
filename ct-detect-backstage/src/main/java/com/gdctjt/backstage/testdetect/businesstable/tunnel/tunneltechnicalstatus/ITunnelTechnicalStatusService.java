package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
public interface ITunnelTechnicalStatusService extends IBackService<TunnelTechnicalStatus>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:05
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus
     */
    TunnelTechnicalStatus findTopById(String id);
}
