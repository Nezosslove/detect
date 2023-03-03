package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-桥面铺装iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureDeckPavingService extends BackService<BridgeStructureDeckPaving> implements IBridgeStructureDeckPavingService
{
    @Autowired
    private BridgeStructureDeckPavingRepository bridgeStructureDeckPavingRepository;

    @Override
    public List<BridgeStructureDeckPaving> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureDeckPavingRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
