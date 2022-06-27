package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusService extends BaseService<CulvertTechnicalStatus> implements ICulvertTechnicalStatusService
{
    private final CulvertTechnicalStatusRepository culvertTechnicalStatusRepository;

    public CulvertTechnicalStatus findTopById(String id)
    {
        return culvertTechnicalStatusRepository.findTopById(id);
    }
}
