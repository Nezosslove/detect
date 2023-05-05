package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.BridgeTechnicalCondition;
import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:26
 */
@Repository
public interface TunnelTechnicalStatusRepository extends IBaseRepository<TunnelTechnicalStatus, String>
{
    /**
     * 根据Id查找实体
     * @author houxiaohui
     * @date 2022/7/26 9:23
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus
     */
    TunnelTechnicalStatus findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<TunnelTechnicalStatus> findByIdInAndDelFlag(List<String> idList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param recordReviewId 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    @Query(value = "SELECT * FROM bs_tb_tunnel_technical_status WHERE record_Review_id =?1 and del_flag = ?2 and detect_date is not null ORDER BY detect_date ", nativeQuery = true)
    List<TunnelTechnicalStatus> findByRecordReviewIdAndDelFlagOrderByDetectDate(String recordReviewId, String delFlag);
}
