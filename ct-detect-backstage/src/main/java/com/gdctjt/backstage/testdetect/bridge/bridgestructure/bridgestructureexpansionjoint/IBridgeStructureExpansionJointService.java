package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * 桥梁结构信息-伸缩缝iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeStructureExpansionJointService extends IBackService<BridgeStructureExpansionJoint>
{

    /**
      * 根据桥梁基本信息id获取桥梁结构信息-桥面铺装
      * @author: yekuncai
      * @date: 2023/3/1 15:05
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureExpansionJoint> findByBridgeInfoId(String bridgeInfoId);

}
