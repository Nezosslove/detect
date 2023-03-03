package com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁养护处治记录iservice
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
public interface IBridgeMaintenanceRecordService extends IBackService<BridgeMaintenanceRecord>
{

    /**
      * 根据桥梁基本信息id获取桥梁养护处治记录
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeMaintenanceRecord> findByBridgeInfoId(String bridgeInfoId);

}
