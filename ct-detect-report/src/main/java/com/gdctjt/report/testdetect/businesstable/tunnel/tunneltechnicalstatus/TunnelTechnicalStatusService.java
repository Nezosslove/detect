package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusService extends BaseService<TunnelTechnicalStatus> implements ITunnelTechnicalStatusService
{
    private final TunnelTechnicalStatusRepository tunnelTechnicalStatusRepository;

    @Override
    public TunnelTechnicalStatus findTopById(String id)
    {
        return tunnelTechnicalStatusRepository.findTopById(id);
    }
}
