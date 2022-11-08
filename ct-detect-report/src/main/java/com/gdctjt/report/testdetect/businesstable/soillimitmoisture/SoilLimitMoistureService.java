package com.gdctjt.report.testdetect.businesstable.soillimitmoisture;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class SoilLimitMoistureService extends BaseService<SoilLimitMoisture> implements ISoilLimitMoistureService
{
    private final SoilLimitMoistureRepository soilLimitMoistureRepository;

    @Override
    public SoilLimitMoisture findTopById(String id)
    {
        return soilLimitMoistureRepository.findTopById(id);
    }
}
