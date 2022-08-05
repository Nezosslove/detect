package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * 涵洞技术状况试验检测记录表(附图）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICulvertTechnicalStatusImgService extends IBackService<CulvertTechnicalStatusImg>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatusimg.CulvertTechnicalStatusImg
     */
    CulvertTechnicalStatusImg findTopById(String id);
}
