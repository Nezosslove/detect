package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;

import java.util.Date;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:17
 */
public interface IBridgeTechnicalStatusService extends IBackService<BridgeTechnicalStatus>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    BridgeTechnicalStatus findTopById(String id);
    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测ids
     * @return
     */
    List<BridgeTechnicalStatus> findByIdIn(List<String> idList);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewIdList 试验检测ids
     * @return
     */
    List<BridgeTechnicalStatus> findByRecordReviewIdIn(List<String> recordReviewIdList);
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
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param recordReviewId	试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    Date findRecordDateByRecordReviewId(String recordReviewId);
}
