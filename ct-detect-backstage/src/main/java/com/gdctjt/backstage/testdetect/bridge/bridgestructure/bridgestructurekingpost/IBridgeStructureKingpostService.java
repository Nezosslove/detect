package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁结构信息-主梁iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeStructureKingpostService extends IBackService<BridgeStructureKingpost>
{

    /**
      * 根据桥梁基本信息id获取桥梁结构信息-主梁
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureKingpost> findByBridgeInfoId(String bridgeInfoId);

}
