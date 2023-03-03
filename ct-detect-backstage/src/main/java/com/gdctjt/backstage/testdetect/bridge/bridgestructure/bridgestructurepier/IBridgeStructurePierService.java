package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁结构信息-桥墩iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeStructurePierService extends IBackService<BridgeStructurePier>
{

    /**
      * 根据桥梁基本信息id获取桥梁结构信息-桥墩
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructurePier> findByBridgeInfoId(String bridgeInfoId);

}
