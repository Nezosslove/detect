package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-伸缩缝iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureExpansionJointService extends BackService<BridgeStructureExpansionJoint> implements IBridgeStructureExpansionJointService
{
    @Autowired
    private BridgeStructureExpansionJointRepository bridgeStructureExpansionJointRepository;

    @Override
    public List<BridgeStructureExpansionJoint> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureExpansionJointRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
