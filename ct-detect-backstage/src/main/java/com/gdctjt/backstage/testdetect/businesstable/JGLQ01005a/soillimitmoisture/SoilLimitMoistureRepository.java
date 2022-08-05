package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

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
}
