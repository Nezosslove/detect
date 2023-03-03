package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁结构信息-桥梁防撞设施iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeStructureCollisionFacilityService extends BackService<BridgeStructureCollisionFacility> implements IBridgeStructureCollisionFacilityService
{
    @Autowired
    private BridgeStructureCollisionFacilityRepository bridgeStructureCollisionFacilityRepository;

    @Override
    public List<BridgeStructureCollisionFacility> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeStructureCollisionFacilityRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
