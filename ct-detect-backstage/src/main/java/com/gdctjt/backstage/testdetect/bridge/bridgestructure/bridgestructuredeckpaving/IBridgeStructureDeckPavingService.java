package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁结构信息-桥面铺装iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeStructureDeckPavingService extends IBackService<BridgeStructureDeckPaving>
{

    /**
      * 根据桥梁基本信息id获取桥梁结构信息-桥面铺装
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureDeckPaving> findByBridgeInfoId(String bridgeInfoId);

}
