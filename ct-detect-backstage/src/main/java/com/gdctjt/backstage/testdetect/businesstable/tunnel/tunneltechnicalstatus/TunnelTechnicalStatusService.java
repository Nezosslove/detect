package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusService extends BackService<TunnelTechnicalStatus> implements ITunnelTechnicalStatusService
{
    private final TunnelTechnicalStatusRepository tunnelTechnicalStatusRepository;

    @Override
    public TunnelTechnicalStatus findTopById(String id)
    {
        return tunnelTechnicalStatusRepository.findTopById(id);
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
        // 是否为:部件名称/里程桩号/位置/病害类型/照片编号/图片编号
        return (Util.str.startWith(fieldName, "partNameRow") || Util.str.startWith(fieldName, "mileageRow") || Util.str.startWith(fieldName, "positionRow") ||
                Util.str.startWith(fieldName, "diseaseTypeRow") || Util.str.startWith(fieldName, "photoCodeRow") || Util.str.startWith(fieldName, "imgCodeRow"));
    }

    @Override
    public List<TunnelTechnicalStatus> findByIdIn(List<String> idList)
    {
        return tunnelTechnicalStatusRepository.findByIdInAndDelFlag(idList, Constant.entity.YES);
    }
}
