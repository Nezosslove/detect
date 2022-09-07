package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:17
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalStatusService extends BackService<BridgeTechnicalStatus> implements IBridgeTechnicalStatusService
{
    private final BridgeTechnicalStatusRepository bridgeTechnicalStatusRepository;

    @Override
    public BridgeTechnicalStatus findTopById(String id)
    {
        return bridgeTechnicalStatusRepository.findTopById(id);
    }

    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1; i <= 20; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "partNameRow") || Util.str.startWith(fieldName, "numRow"));
    }

    @Override
    public List<BridgeTechnicalStatus> findByIdIn(List<String> idList)
    {
        return bridgeTechnicalStatusRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }

}
