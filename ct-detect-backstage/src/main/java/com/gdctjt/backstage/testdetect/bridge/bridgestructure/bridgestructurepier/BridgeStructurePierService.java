package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-桥墩iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructurePierService extends BackService<BridgeStructurePier> implements IBridgeStructurePierService
{
    @Autowired
    private BridgeStructurePierRepository bridgeStructurePierRepository;

    @Override
    public List<BridgeStructurePier> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructurePierRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
