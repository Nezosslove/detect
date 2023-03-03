package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-桥台iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureAbutmentService extends BackService<BridgeStructureAbutment> implements IBridgeStructureAbutmentService
{
    @Autowired
    private BridgeStructureAbutmentRepository bridgeStructureAbutmentRepository;

    @Override
    public List<BridgeStructureAbutment> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureAbutmentRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
