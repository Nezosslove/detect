package com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.core.repository.IBaseRepository;
import com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import org.springframework.stereotype.Repository;

/**
 * JGLP02005c桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Repository
public interface BridgeTechnicalConditionScheduleRepository extends IBaseRepository<BridgeTechnicalConditionSchedule, String>
{

    BridgeTechnicalConditionSchedule findTopById(String id);
}
