package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁结构信息-锚碇（悬索桥）repository
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Repository
public interface BridgeStructureAnchorageRepository extends IBaseRepository<BridgeStructureAnchorage, String>
{
    /**
      * 根据桥梁基本信息id获取桥梁结构信息-锚碇（悬索桥）
      * @author: yekuncai
      * @date: 2023/3/1 15:06
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureAnchorage> findByBridgeInfoId(String bridgeInfoId);
}
