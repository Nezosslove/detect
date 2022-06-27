package com.gdctjt.report.testdetect.businesstable.cementwatercondense;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CementWaterCondenseRepository extends IBaseRepository<CementWaterCondense, String>
{
    CementWaterCondense findTopById(String id);
}
