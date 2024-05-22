package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:24
 */
@Repository
public interface BridgeTechnicalStatusRepository extends IBaseRepository<BridgeTechnicalStatus, String>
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
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<BridgeTechnicalStatus> findByIdInAndDelFlagOrderByPageNo(List<String> idList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewIdList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<BridgeTechnicalStatus> findByRecordReviewIdInAndDelFlagOrderByPageNo(List<String> recordReviewIdList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewId 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    @Query(value = "SELECT * FROM bs_tb_bridge_technical_status WHERE record_Review_id =?1 and del_flag = ?2 and detect_date is not null ORDER BY detect_date ", nativeQuery = true)
    List<BridgeTechnicalStatus> findByRecordReviewIdAndDelFlagOrderByDetectDate(String recordReviewId, String delFlag);
}
