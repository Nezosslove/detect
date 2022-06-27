package com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:17
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalStatusService extends BaseService<BridgeTechnicalStatus> implements IBridgeTechnicalStatusService
{
    private final BridgeTechnicalStatusRepository bridgeTechnicalStatusRepository;

    @Override
    public BridgeTechnicalStatus findTopById(String id)
    {
        return bridgeTechnicalStatusRepository.findTopById(id);
    }
}
