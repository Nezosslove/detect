package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-基础iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureBasicsService extends BackService<BridgeStructureBasics> implements IBridgeStructureBasicsService
{
    @Autowired
    private BridgeStructureBasicsRepository bridgeStructureBasicsRepository;

    @Override
    public List<BridgeStructureBasics> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureBasicsRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
