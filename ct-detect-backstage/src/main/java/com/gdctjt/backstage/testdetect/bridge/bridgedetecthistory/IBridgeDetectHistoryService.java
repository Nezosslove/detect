package com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁检测评定历史iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeDetectHistoryService extends IBackService<BridgeDetectHistory>
{

    /**
      * 根据桥梁基本信息id获取桥梁检测评定历史
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeDetectHistory> findByBridgeInfoId(String bridgeInfoId);

}
