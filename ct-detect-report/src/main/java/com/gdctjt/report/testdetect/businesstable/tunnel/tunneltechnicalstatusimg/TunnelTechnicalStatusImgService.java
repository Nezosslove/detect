package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:17
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusImgService extends BaseService<TunnelTechnicalStatusImg> implements ITunnelTechnicalStatusImgService
{
    private final TunnelTechnicalStatusImgRepository tunnelTechnicalStatusImgRepository;

    @Override
    public TunnelTechnicalStatusImg findTopById(String id)
    {
        return tunnelTechnicalStatusImgRepository.findTopById(id);
    }
}
