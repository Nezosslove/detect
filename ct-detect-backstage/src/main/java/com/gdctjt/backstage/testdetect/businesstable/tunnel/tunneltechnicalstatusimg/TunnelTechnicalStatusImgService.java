package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:17
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusImgService extends BackService<TunnelTechnicalStatusImg> implements ITunnelTechnicalStatusImgService
{
    private final TunnelTechnicalStatusImgRepository tunnelTechnicalStatusImgRepository;

    @Override
    public TunnelTechnicalStatusImg findTopById(String id)
    {
        return tunnelTechnicalStatusImgRepository.findTopById(id);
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
        // 是否为:构件名称/病害类型/照片编号
        return (Util.str.startWith(fieldName, "componentCode") || Util.str.startWith(fieldName, "diseaseType") ||
                Util.str.startWith(fieldName, "imgCode"));
    }

    @Override
    public List<TunnelTechnicalStatusImg> findByIdIn(List<String> idList)
    {
        return tunnelTechnicalStatusImgRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }
}
