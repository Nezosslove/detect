package com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.core.service.IService;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:17
 */
public interface IBridgeTechnicalStatusService extends IService<BridgeTechnicalStatus>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param id	id
     * @return com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    BridgeTechnicalStatus findTopById(String id);
}
