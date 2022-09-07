package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoisture;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoistureRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * JGLP05017桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionService extends BackService<BridgeTechnicalCondition> implements IBridgeTechnicalConditionService
{
    private final BridgeTechnicalConditionRepository bridgeTechnicalConditionRepository;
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
        return (Util.str.startWith(fieldName, "componentName") || Util.str.startWith(fieldName, "componentNo") ||
                Util.str.startWith(fieldName, "diseaseType")|| Util.str.startWith(fieldName, "position")||
                Util.str.startWith(fieldName, "area")|| Util.str.startWith(fieldName, "length")||
                Util.str.startWith(fieldName, "width")|| Util.str.startWith(fieldName, "photoNo")||
                Util.str.startWith(fieldName, "pictureNo"));
    }

    @Override
    public List<BridgeTechnicalCondition> findByIdIn(List<String> idList)
    {
        return bridgeTechnicalConditionRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }
}
