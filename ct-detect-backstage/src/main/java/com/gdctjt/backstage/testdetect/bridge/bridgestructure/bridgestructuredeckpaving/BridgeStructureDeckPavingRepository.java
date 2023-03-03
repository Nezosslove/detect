package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁结构信息-桥面铺装repository
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Repository
public interface BridgeStructureDeckPavingRepository extends IBaseRepository<BridgeStructureDeckPaving, String>
{
    /**
      * 根据桥梁基本信息id获取桥梁结构信息-桥面铺装
      * @author: yekuncai
      * @date: 2023/3/1 15:06
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureDeckPaving> findByBridgeInfoId(String bridgeInfoId);
}
