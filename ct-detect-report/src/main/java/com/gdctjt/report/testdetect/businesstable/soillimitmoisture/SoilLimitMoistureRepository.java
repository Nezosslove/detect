package com.gdctjt.report.testdetect.businesstable.soillimitmoisture;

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
    SoilLimitMoisture findTopById(String id);
}
