package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @author houxiaohui
 * @date 2022/6/14 14:44
 */
public interface IRecordReviewTableService extends IBackService<RecordReviewTable>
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
}
