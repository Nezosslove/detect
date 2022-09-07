package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 *涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusService extends BackService<CulvertTechnicalStatus> implements ICulvertTechnicalStatusService
{
    private final CulvertTechnicalStatusRepository culvertTechnicalStatusRepository;

    public CulvertTechnicalStatus findTopById(String id)
    {
        return culvertTechnicalStatusRepository.findTopById(id);
    }

    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1; i <= 17; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "componentCodeRow") || Util.str.startWith(fieldName, "componentNameRow") || Util.str.startWith(fieldName, "positionRow") ||
                Util.str.startWith(fieldName, "diseaseTypeRow") || Util.str.startWith(fieldName, "photoCodeRow") || Util.str.startWith(fieldName, "imgCodeRow"));
    }

    @Override
    public List<CulvertTechnicalStatus> findByIdIn(List<String> idList)
    {
        return culvertTechnicalStatusRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }

}
