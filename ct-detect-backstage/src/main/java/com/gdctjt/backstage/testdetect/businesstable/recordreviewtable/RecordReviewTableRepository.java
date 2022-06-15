package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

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
}
