package com.gdctjt.report.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * JGLP02005c桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionScheduleService extends BaseService<BridgeTechnicalConditionSchedule> implements IBridgeTechnicalConditionScheduleService
{

    private final BridgeTechnicalConditionScheduleRepository bridgeTechnicalConditionScheduleRepository;
    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1;  i <= 4; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "attachmentId") || Util.str.startWith(fieldName, "componentNo") ||
                Util.str.startWith(fieldName, "diseaseType")|| Util.str.startWith(fieldName, "pictureNumber")||
                Util.str.startWith(fieldName, "diseasePage"));
    }

    @Override
    public BridgeTechnicalConditionSchedule findTopById(String id)
    {
        return bridgeTechnicalConditionScheduleRepository.findTopById(id);
    }
}
