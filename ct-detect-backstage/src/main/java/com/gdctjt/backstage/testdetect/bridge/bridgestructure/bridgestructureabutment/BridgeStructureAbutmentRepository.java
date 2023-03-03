package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁结构信息-桥台repository
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Repository
public interface BridgeStructureAbutmentRepository extends IBaseRepository<BridgeStructureAbutment, String>
{
    /**
      * 根据桥梁基本信息id获取桥梁结构信息-桥台
      * @author: yekuncai
      * @date: 2023/3/1 15:06
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeStructureAbutment> findByBridgeInfoId(String bridgeInfoId);
}
