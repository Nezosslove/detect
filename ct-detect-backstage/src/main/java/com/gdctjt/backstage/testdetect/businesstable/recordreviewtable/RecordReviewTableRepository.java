package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
    List<RecordReviewTable> findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(List<String> recordReviewIdList,String status,String delFlag);
    /**
     * 根据试验检测IdList获取中间表数据
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewIdList 试验检测IdList
     */
    @Query(value = "select * from bs_tb_record_review_table where record_review_id in ?1 and del_flag = ?2 order by record_review_id ,sort_order ", nativeQuery = true)
    List<RecordReviewTable> findByRecordReviewIdInOrderBySortOrder(List<String> recordReviewIdList,String delFlag);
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
    List<RecordReviewTable> findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(String recordReviewId,String status,String delFlag);

    /**
     * 根据试验检测IdList获取中间表数据
     * @author linjianhui
     * @date 2022/6/21 09:41
     * @param recordReviewId 试验检测IdList
     */
    List<RecordReviewTable> findByRecordReviewIdAndDelFlagOrderBySortOrder(String recordReviewId,String delFlag);

    /**
     * 设置试验检测的状态
     * @author qianxinghui
     * @date 2022/6/13 14:11
     * @param id	id
     * @param status 状态
     * @return void
     */
    @Modifying
    @Query(value = "UPDATE bs_tb_record_review_table SET `status` = :status WHERE obj_id = :id AND del_flag = :delFlag ", nativeQuery = true)
    void updateStatusById(@Param("id") String id, @Param("status") String status, @Param("delFlag") String delFlag);
}
