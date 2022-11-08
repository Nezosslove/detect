package com.gdctjt.report.testdetect.businesstable.soillimitmoisture;

import com.gdctjt.core.service.IService;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ISoilLimitMoistureService extends IService<SoilLimitMoisture>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:06
     * @param id	id
     * @return com.gdctjt.report.testdetect.businesstable.soillimitmoisture.SoilLimitMoisture
     */
    SoilLimitMoisture findTopById(String id);
}
