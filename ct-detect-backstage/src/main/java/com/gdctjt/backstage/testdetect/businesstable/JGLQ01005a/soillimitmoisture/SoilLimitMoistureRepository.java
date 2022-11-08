package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense.CementWaterCondense;
import com.gdctjt.core.repository.IBaseRepository;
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
}
