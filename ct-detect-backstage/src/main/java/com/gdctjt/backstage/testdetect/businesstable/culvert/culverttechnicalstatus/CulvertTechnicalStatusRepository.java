package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CulvertTechnicalStatusRepository extends IBaseRepository<CulvertTechnicalStatus, String>
{
    /**
     * 根据Id获取对象
     * @author houxiaohui
     * @date 2022/8/5 8:40
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus
     */
    CulvertTechnicalStatus findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<CulvertTechnicalStatus> findByIdInAndDelFlag(List<String> idList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewId 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    @Query(value = "SELECT * FROM bs_tb_culvert_technical_status WHERE record_Review_id =?1 and del_flag = ?2 and detect_date is not null ORDER BY detect_date ", nativeQuery = true)
    List<CulvertTechnicalStatus> findByRecordReviewIdAndDelFlagOrderByDetectDate(String recordReviewId, String delFlag);
}
