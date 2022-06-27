package com.gdctjt.report.testdetect.businesstable.cementwatercondense;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CementWaterCondenseService extends BaseService<CementWaterCondense> implements ICementWaterCondenseService
{
    private final CementWaterCondenseRepository cementWaterCondenseRepository;

    @Override
    public CementWaterCondense findTopById(String id)
    {
        return cementWaterCondenseRepository.findTopById(id);
    }
}
