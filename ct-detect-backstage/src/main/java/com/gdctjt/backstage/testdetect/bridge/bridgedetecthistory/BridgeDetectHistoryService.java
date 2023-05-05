package com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁检测评定历史iservice
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Service
@Slf4j
public class BridgeDetectHistoryService extends BackService<BridgeDetectHistory> implements IBridgeDetectHistoryService
{
    @Autowired
    private BridgeDetectHistoryRepository bridgeDetectHistoryRepository;

    @Override
    public List<BridgeDetectHistory> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeDetectHistoryRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
