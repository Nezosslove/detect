package com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁检测评定历史repository
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Repository
public interface BridgeDetectHistoryRepository extends IBaseRepository<BridgeDetectHistory, String>
{
    /**
      * 根据桥梁基本信息id获取桥梁检测评定历史
      * @author: yekuncai
      * @date: 2023/3/1 15:06
      * @param bridgeInfoId
      * @return:
      */
    List<BridgeDetectHistory> findByBridgeInfoId(String bridgeInfoId);
}
