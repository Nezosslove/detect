package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.core.service.IService;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICulvertTechnicalStatusService extends IService<CulvertTechnicalStatus>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param id	id
     * @return com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus
     */
    CulvertTechnicalStatus findTopById(String id);
}
