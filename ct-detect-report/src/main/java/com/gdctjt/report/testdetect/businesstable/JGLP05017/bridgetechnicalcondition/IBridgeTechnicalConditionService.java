package com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;


import com.gdctjt.core.service.IService;

/**
 * JGLP05017桥梁技术状况试验检测记录表service
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
public interface IBridgeTechnicalConditionService extends IService<BridgeTechnicalCondition>
{
    /**
     * 获取指定id的实体数据
     * @author qianxinghui
     * @date 2022/7/12 9:01
     * @param id	id
     */
    BridgeTechnicalCondition findTopById(String id);
}
