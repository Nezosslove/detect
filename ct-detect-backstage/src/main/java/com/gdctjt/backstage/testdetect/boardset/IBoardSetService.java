package com.gdctjt.backstage.testdetect.boardset;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfo;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import com.gdctjt.backstage.testdetect.instrument.InstrumentExcelForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 桥梁基本信息iservice
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
public interface IBoardSetService extends IBackService<BoardSet>
{

    /**
     * 列表
     * @author qianxinghui
     * @date 2023/3/2 12:03
     */
    BoardSet findByDelFlag();

    /**
     * 列表
     * @author qianxinghui
     * @date 2023/3/2 12:03
     */
    WeatherDTO getById(String id);
}
