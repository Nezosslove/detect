package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-支座iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureSupportService extends BackService<BridgeStructureSupport> implements IBridgeStructureSupportService
{
    @Autowired
    private BridgeStructureSupportRepository bridgeStructureSupportRepository;

    @Override
    public List<BridgeStructureSupport> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureSupportRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
