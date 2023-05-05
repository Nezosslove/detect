package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg;

import com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus;
import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 涵洞技术状况试验检测记录表(附图）
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface CulvertTechnicalStatusImgRepository extends IBaseRepository<CulvertTechnicalStatusImg, String>
{
    /**
     * 根据Id获取实体数据
     * @author houxiaohui
     * @date 2022/8/5 8:43
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg.CulvertTechnicalStatusImg
     */
    CulvertTechnicalStatusImg findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<CulvertTechnicalStatusImg> findByIdInAndDelFlag(List<String> idList, String delFlag);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.cementwatercondense.CementWaterCondense
     */
    List<CulvertTechnicalStatusImg> findByIdInAndDelFlagOrderByPageNo(List<String> idList, String delFlag);
}
