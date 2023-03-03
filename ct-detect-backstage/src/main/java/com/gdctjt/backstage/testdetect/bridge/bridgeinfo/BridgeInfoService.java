package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 桥梁基本信息iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Service
@Slf4j
public class BridgeInfoService extends BackService<BridgeInfo> implements IBridgeInfoService
{
    @Autowired
    private BridgeInfoRepository bridgeInfoRepository;

    @Override
    public Page<BridgeInfo> listJson(String search, Pageable pageable)
    {
        //生成查询条件
        StringBuilder condition = new StringBuilder();
        //查询条件：用户所能看到的部门的任务登记Id
        return fuzzySearch(search, pageable, condition.toString(), null, null);
    }

    @Override
    public void saveBridgeInfo(String taskRegisterId, BridgeInfoVO bridgeInfoVO)
    {
        if(Util.blank.isNotBlank(bridgeInfoVO))
        {
            BridgeInfo bridgeInfo = this.saveOrUpdate(bridgeInfoVO.getBridgeInfo());

        }
    }

}
