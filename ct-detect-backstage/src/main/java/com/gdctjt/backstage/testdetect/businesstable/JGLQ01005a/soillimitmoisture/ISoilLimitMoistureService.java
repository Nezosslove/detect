package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ISoilLimitMoistureService extends IBackService<SoilLimitMoisture>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:06
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.soillimitmoisture.SoilLimitMoisture
     */
    SoilLimitMoisture findTopById(String id);
}
