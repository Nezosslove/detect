package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoisture;

import java.util.Date;
import java.util.List;

/**
 * JGLP05017桥梁技术状况试验检测记录表service
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
public interface IBridgeTechnicalConditionService extends IBackService<BridgeTechnicalCondition>
{
    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测ids
     * @return
     */
    List<BridgeTechnicalCondition> findByIdIn(List<String> idList);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewIdList 试验检测ids
     * @return
     */
    List<BridgeTechnicalCondition> findByRecordReviewIdIn(List<String> recordReviewIdList);

    /**
     * 更新试验检测状态
     * @author houxiaohui
     * @date 2022/6/13 14:14
     * @param id	id
     * @return void
     */
    void updatePageNum(String id);

    /**
     * 获取指定id的实体数据
     * @author qianxinghui
     * @date 2022/7/12 9:01
     * @param id	id
     */
    BridgeTechnicalCondition findTopById(String id);

    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param recordReviewId	试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    Date findRecordDateByRecordReviewId(String recordReviewId);

    /**
     * 更新总页数
     * @author qianxinghui
     * @date 2023/4/6 14:14
     * @param recordReviewId	试验检测id
     * @param id	id
     * @return void
     */
    void updateTotalPage(String recordReviewId,String id);
}
