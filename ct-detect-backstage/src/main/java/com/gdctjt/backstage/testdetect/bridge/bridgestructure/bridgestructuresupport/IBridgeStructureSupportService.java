package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁结构信息-支座iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeStructureSupportService extends IBackService<BridgeStructureSupport>
{

    /**
      * 根据桥梁基本信息id获取桥梁结构信息-支座
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureSupport> findByBridgeInfoId(String bridgeInfoId);

}
