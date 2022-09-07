package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 *涵洞技术状况试验检测记录表(附图）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusImgService extends BackService<CulvertTechnicalStatusImg> implements ICulvertTechnicalStatusImgService
{
    private final CulvertTechnicalStatusImgRepository culvertTechnicalStatusImgRepository;

    @Override
    public CulvertTechnicalStatusImg findTopById(String id)
    {
        return culvertTechnicalStatusImgRepository.findTopById(id);
    }

    //获取前缀相同所有字段名称
    @Override
    public List<String> generateFieldNameList(String fieldName)
    {
        List<String> fieldNameList = new ArrayList<>();
        String filed = fieldName.replaceAll("[\\d]+", "");
        for (int i = 1; i <= 4; i++)
        {
            fieldNameList.add(filed + i);
        }
        return fieldNameList;
    }

    @Override
    public boolean checkFieldName(String fieldName)
    {
        return (Util.str.startWith(fieldName, "componentCode") || Util.str.startWith(fieldName, "diseaseType") ||
                Util.str.startWith(fieldName, "imgCode"));
    }

    @Override
    public List<CulvertTechnicalStatusImg> findByIdIn(List<String> idList)
    {
        return culvertTechnicalStatusImgRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }
}
