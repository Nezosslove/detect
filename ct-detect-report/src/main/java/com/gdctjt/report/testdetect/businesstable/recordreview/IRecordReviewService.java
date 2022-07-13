package com.gdctjt.report.testdetect.businesstable.recordreview;

import com.gdctjt.core.service.IService;

import java.util.List;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
public interface IRecordReviewService extends IService<RecordReview>
{
    /**
     * 根据任务Id获取列表
     * @author linjianhui
     * @date 2022/6/21 09:29
     * @param taskRegisterId	任务Id
     * @return List<RecordReview>
     */
    List<RecordReview> findByTaskRegisterId(String taskRegisterId);
    /**
     * 根据任务Id获取列表
     * @author qianxinghui
     * @date 2022/7/12 09:29
     * @param taskRegisterId	任务Id
     * @return List<RecordReview>
     */
    List<RecordReview> findByTaskRegisterIdAndStatusOrderByRecordCode(String taskRegisterId,String status);
}
