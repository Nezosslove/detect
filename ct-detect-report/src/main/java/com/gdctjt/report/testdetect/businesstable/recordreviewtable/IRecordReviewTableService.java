package com.gdctjt.report.testdetect.businesstable.recordreviewtable;

import com.gdctjt.core.service.IService;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/14 14:44
 */
public interface IRecordReviewTableService extends IService<RecordReviewTable>
{
    /**
     * 保存试验检测Id对应业务表Id的中间表数据
     * @author houxiaohui
     * @date 2022/6/14 14:55
     * @param recordReviewId	试验检测id
     * @param objId	业务id
     * @param type	业务类型/类名
     * @return void
     */
    void save(String recordReviewId, String objId, String type);

    /**
     * 根据试验检测IdList获取中间表数据根据记录编号排序
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewIdList 试验检测IdList
     */
    List<RecordReviewTable> findByRecordReviewIdIn(List<String> recordReviewIdList);
}
