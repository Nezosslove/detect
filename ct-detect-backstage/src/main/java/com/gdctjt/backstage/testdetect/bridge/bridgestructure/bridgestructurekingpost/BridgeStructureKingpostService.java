package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-主梁iservice
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Service
@Slf4j
public class BridgeStructureKingpostService extends BackService<BridgeStructureKingpost> implements IBridgeStructureKingpostService
{
    @Autowired
    private BridgeStructureKingpostRepository bridgeStructureKingpostRepository;

    @Override
    public List<BridgeStructureKingpost> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureKingpostRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
