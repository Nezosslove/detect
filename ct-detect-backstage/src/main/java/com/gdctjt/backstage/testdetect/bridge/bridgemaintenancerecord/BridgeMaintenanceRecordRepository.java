package com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁养护处治记录repository
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Repository
public interface BridgeMaintenanceRecordRepository extends IBaseRepository<BridgeMaintenanceRecord, String>
{
    /**
      * 根据桥梁基本信息id获取桥梁检测评定历史
      * @author: yekuncai
      * @date: 2023/3/1 15:06
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeMaintenanceRecord> findByBridgeInfoId(String bridgeInfoId);
}
