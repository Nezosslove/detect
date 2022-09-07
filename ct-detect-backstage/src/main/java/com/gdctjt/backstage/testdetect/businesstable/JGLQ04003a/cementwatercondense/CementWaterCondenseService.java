package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CementWaterCondenseService extends BackService<CementWaterCondense> implements ICementWaterCondenseService
{
    private final CementWaterCondenseRepository cementWaterCondenseRepository;

    @Override
    public CementWaterCondense findTopById(String id)
    {
        return cementWaterCondenseRepository.findTopById(id);
    }

    @Override
    public List<CementWaterCondense> findByIdIn(List<String> idList)
    {
        return cementWaterCondenseRepository.findByIdInAndDelFlag(idList,Constant.entity.YES);
    }

}
