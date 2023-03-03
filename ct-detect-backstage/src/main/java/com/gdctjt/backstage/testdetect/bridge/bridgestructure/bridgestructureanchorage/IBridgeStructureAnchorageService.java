package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁结构信息-锚碇（悬索桥）iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeStructureAnchorageService extends IBackService<BridgeStructureAnchorage>
{

    /**
      * 根据桥梁基本信息id获取桥梁结构信息-锚碇（悬索桥）
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureAnchorage> findByBridgeInfoId(String bridgeInfoId);

}
