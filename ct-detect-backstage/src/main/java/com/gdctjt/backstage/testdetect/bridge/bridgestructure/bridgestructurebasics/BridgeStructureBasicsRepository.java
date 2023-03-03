package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁结构信息-基础repository
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Repository
public interface BridgeStructureBasicsRepository extends IBaseRepository<BridgeStructureBasics, String>
{
    /**
      * 根据桥梁基本信息id获取桥梁结构信息-基础
      * @author: yekuncai
      * @date: 2023/3/1 15:06
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureBasics> findByBridgeInfoId(String bridgeInfoId);
}
