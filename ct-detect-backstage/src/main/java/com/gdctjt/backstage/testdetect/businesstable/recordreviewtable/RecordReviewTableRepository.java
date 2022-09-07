package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/14 14:44
 */
@Repository
public interface RecordReviewTableRepository extends IBaseRepository<RecordReviewTable, String>
{

    /**
     * 根据试验检测Id获取中间表数据
     * @author houxiaohui
     * @date 2022/6/14 16:41
     * @param recordReviewId
     * @return com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable
     */
    RecordReviewTable findTopByRecordReviewId(String recordReviewId);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewIdList 试验检测IdList
     */
    List<RecordReviewTable> findByRecordReviewIdIn(List<String> recordReviewIdList);
    /**
     * 根据试验检测Id获取中间表数据
     * @author qianxinghui
     * @date 2022/6/14 16:41
     * @param objId
     * @return com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable
     */
    RecordReviewTable findByObjId(String objId);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewId 试验检测IdList
     */
    List<RecordReviewTable> findByRecordReviewIdAndStatusAndDelFlag(String recordReviewId,String status,String delFlag);
}
