package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.IBridgeTechnicalConditionScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * JGLP05017桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionService extends BackService<BridgeTechnicalCondition> implements IBridgeTechnicalConditionService
{

}
