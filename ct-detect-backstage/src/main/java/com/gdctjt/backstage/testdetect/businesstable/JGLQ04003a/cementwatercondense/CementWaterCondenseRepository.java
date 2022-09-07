package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CementWaterCondenseRepository extends IBaseRepository<CementWaterCondense, String>
{
    /**
     * 根据Id获取对象
     * @author houxiaohui
     * @date 2022/8/5 8:38
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    CementWaterCondense findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<CementWaterCondense> findByIdInAndDelFlagOrderByPageNo(List<String> idList, String delFlag);
}
