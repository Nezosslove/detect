package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-锚碇（悬索桥）iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureAnchorageService extends BackService<BridgeStructureAnchorage> implements IBridgeStructureAnchorageService
{
    @Autowired
    private BridgeStructureAnchorageRepository bridgeStructureAnchorageRepository;

    @Override
    public List<BridgeStructureAnchorage> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureAnchorageRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
