package com.gdctjt.backstage.testdetect.boardset;

import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfo;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 桥梁基本信息repository
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Repository
public interface BoardSetRepository extends IBaseRepository<BoardSet, String>
{

    /**
     * 获取全部数据按编号顺序
     * @author houxiaohui
     * @date 2022/6/30 11:44
     * @param delFlag
     * @return java.util.List<com.gdctjt.backstage.testdetect.instrument.Instrument>
     */
    List<BoardSet> findByDelFlag(String delFlag);
}
