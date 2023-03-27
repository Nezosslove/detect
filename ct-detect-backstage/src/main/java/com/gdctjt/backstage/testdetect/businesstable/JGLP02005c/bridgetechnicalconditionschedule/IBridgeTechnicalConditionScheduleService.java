package com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;

import java.util.Date;
import java.util.List;

/**
 * JGLP02005c桥梁技术状况试验检测记录表service
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
public interface IBridgeTechnicalConditionScheduleService extends IBackService<BridgeTechnicalConditionSchedule>
{
    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测ids
     * @return
     */
    List<BridgeTechnicalConditionSchedule> findByIdIn(List<String> idList);

    /**
     * 更新试验检测状态
     * @author houxiaohui
     * @date 2022/6/13 14:14
     * @param id	id
     * @return void
     */
    void updatePageNum(String id);

    /**
     * 查询最早日期
     * @author qianxinghui
     * @date 2022/6/27 9:01
     * @param recordReviewId	试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    Date findRecordDateByRecordReviewId(String recordReviewId);
}
