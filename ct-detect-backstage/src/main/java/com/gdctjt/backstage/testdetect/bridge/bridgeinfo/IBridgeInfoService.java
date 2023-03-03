package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 桥梁基本信息iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBridgeInfoService extends IBackService<BridgeInfo>
{

    /**
     * 列表
     * @author yekuncai
     * @date 2022/8/16 12:03
     */
    Page<BridgeInfo> listJson(String search, Pageable pageable);

    /**
      * 保存桥梁基本信息
      * @author: yekuncai
      * @date: 2023/3/1 10:47
      * @param taskRegisterId
      * @param bridgeInfoVO
      * @return:
      */
    void saveBridgeInfo(String taskRegisterId, BridgeInfoVO bridgeInfoVO);

}
