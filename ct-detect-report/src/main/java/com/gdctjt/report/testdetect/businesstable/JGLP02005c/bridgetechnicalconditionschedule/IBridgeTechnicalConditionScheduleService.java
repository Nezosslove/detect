package com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.core.service.IService;
import com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;

/**
 * JGLP02005c桥梁技术状况试验检测记录表service
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
public interface IBridgeTechnicalConditionScheduleService extends IService<BridgeTechnicalConditionSchedule>
{
    /**
     * 获取指定id的实体数据
     * @author qianxinghui
     * @date 2022/7/12 9:01
     * @param id	id
     */
    BridgeTechnicalConditionSchedule findTopById(String id);
}
