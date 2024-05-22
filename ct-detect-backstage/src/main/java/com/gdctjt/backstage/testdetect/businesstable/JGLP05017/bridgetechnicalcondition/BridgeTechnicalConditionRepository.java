package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture.SoilLimitMoisture;
import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JGLP02005c桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Repository
public interface BridgeTechnicalConditionRepository extends IBaseRepository<BridgeTechnicalCondition, String>
{
    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<BridgeTechnicalCondition> findByIdInAndDelFlag(List<String> idList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewIdList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<BridgeTechnicalCondition> findByRecordReviewIdInAndDelFlag(List<String> recordReviewIdList, String delFlag);

    BridgeTechnicalCondition findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewId 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    @Query(value = "SELECT * FROM bs_tb_bridge_technical_condition WHERE record_Review_id =?1 and del_flag = ?2 and detect_date is not null ORDER BY detect_date ", nativeQuery = true)
    List<BridgeTechnicalCondition> findByRecordReviewIdAndDelFlagOrderByDetectDate(String recordReviewId, String delFlag);
}
