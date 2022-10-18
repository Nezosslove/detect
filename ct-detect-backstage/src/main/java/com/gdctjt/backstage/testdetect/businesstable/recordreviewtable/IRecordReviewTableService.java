package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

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

    /**
     * 根据试验检测IdList获取中间表数据
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewIdList 试验检测IdList
     */
    List<RecordReviewTable> findByRecordReviewIdIn(List<String> recordReviewIdList);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewIdList 试验检测IdList
     */
    List<RecordReviewTable> findByRecordReviewIdInAndStatus(List<String> recordReviewIdList,String status);

    /**
     * 根据试验检测Id获取表实体Id
     * @author houxiaohui
     * @date 2022/7/6 16:23
     * @param recordReviewId 试验检测Id
     * @return java.lang.String
     */
    String getObjId(String recordReviewId);

    /**
     * 批量保存试验检测Id对应业务表Ids的中间表数据
     * @author leiyunhong
     * @date 2022-08-29 18:15:30
     * @param recordReviewId	试验检测id
     * @param objIdList	业务ids
     * @param type	业务类型/类名
     */
    void batchSave(String recordReviewId, List<String> objIdList, String type);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author qianxinghui
     * @date 2022/6/21 09:41
     * @param recordReviewId 试验检测Id
     * @param status 状态
     */
    List<RecordReviewTable> findByRecordReviewIdAndStatus(String recordReviewId,String status);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author qianxinghui
     * @date 2022/6/21 09:41
     * @param recordReviewId 试验检测Id
     */
    List<RecordReviewTable> findByRecordReviewId(String recordReviewId);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author qianxinghui
     * @date 2022/6/21 09:41
     * @param recordReviewId 试验检测Id
     * @param status 状态
     */
    List<Object> findObjList(String recordReviewId,String status);
    /**
     * 更新试验检测状态
     * @author houxiaohui
     * @date 2022/6/13 14:14
     * @param id	id
     * @param status 状态
     * @return void
     */
    void updateStatus(String id, String status);
}
