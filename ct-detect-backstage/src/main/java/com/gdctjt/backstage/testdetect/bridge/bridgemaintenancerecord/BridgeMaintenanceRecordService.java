package com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord;

import com.gdctjt.backstage.core.service.BackService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁养护处治记录iservice
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Service
@Slf4j
public class BridgeMaintenanceRecordService extends BackService<BridgeMaintenanceRecord> implements IBridgeMaintenanceRecordService
{
    @Autowired
    private BridgeMaintenanceRecordRepository bridgeMaintenanceRecordRepository;

    @Override
    public List<BridgeMaintenanceRecord> findByBridgeInfoId(String bridgeInfoId)
    {
        return this.bridgeMaintenanceRecordRepository.findByBridgeInfoId(bridgeInfoId);
    }
}
