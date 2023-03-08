package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁基本信息repository
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Repository
public interface BridgeInfoRepository extends IBaseRepository<BridgeInfo, String>
{
    /**
      * 根据taskRegisterId获取桥梁信息
      * @author: yekuncai
      * @date: 2023/3/7 14:59
      * @param taskRegisterId
      * @return:
      */
    BridgeInfo findByTaskRegisterId(String taskRegisterId);

}
