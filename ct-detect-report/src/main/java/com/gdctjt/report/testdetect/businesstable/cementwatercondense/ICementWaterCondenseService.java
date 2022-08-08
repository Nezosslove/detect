package com.gdctjt.report.testdetect.businesstable.cementwatercondense;

import com.gdctjt.core.service.IService;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICementWaterCondenseService extends IService<CementWaterCondense>
{
    /**
     * 根据Id获取对象
     * @author houxiaohui
     * @date 2022/8/5 8:39
     * @param id	id
     * @return com.gdctjt.report.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    CementWaterCondense findTopById(String id);
}
