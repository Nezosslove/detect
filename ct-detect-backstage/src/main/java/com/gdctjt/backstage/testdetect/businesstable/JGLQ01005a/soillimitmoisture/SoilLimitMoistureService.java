package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class SoilLimitMoistureService extends BackService<SoilLimitMoisture> implements ISoilLimitMoistureService
{
    private final SoilLimitMoistureRepository soilLimitMoistureRepository;

    @Override
    public SoilLimitMoisture findTopById(String id)
    {
        return soilLimitMoistureRepository.findTopById(id);
    }

    //获取盒号所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed1 = "boxNumberFirst";
        String filed2 = "boxNumberSecond";
        for (int i = 1; i <= 6; i++)
        {
            fieldNameList.add(filed1 + i);
            fieldNameList.add(filed2 + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return Util.str.startWith(fieldName, "boxNumber");
    }

    @Override
    public List<SoilLimitMoisture> findByIdIn(List<String> idList)
    {
        return soilLimitMoistureRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }
}
