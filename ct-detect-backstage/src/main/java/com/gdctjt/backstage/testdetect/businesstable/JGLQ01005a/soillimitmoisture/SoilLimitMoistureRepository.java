package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule.BridgeTechnicalConditionSchedule;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface SoilLimitMoistureRepository extends IBaseRepository<SoilLimitMoisture, String>
{
    /**
     * 根据Id查找
     * @author houxiaohui
     * @date 2022/7/26 9:23
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.soillimitmoisture.SoilLimitMoisture
     */
    SoilLimitMoisture findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<SoilLimitMoisture> findByIdInAndDelFlagOrderByPageNo(List<String> idList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewId 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    @Query(value = "SELECT * FROM bs_tb_soil_limit_moisture WHERE record_Review_id =?1 and del_flag = ?2 and detect_date is not null ORDER BY detect_date ", nativeQuery = true)
    List<SoilLimitMoisture> findByRecordReviewIdAndDelFlagOrderByDetectDate(String recordReviewId, String delFlag);
}
