package com.gdctjt.report.testdetect.businesstable.cementwatercondense;

import com.gdctjt.core.service.IService;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICementWaterCondenseService extends IService<CementWaterCondense>
{
    CementWaterCondense findTopById(String id);
}
