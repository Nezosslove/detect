package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus;

import java.util.Date;
import java.util.List;

/**
 * 涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ICulvertTechnicalStatusService extends IBackService<CulvertTechnicalStatus>
{
    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param id	id
     * @return com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus.CulvertTechnicalStatus
     */
    CulvertTechnicalStatus findTopById(String id);

    /**
     * 根据试验检测Id获取列表
     * @author qianxinghui
     * @date 2022/8/5 8:39
     * @param idList 试验检测ids
     * @return
     */
    List<CulvertTechnicalStatus> findByIdIn(List<String> idList);

    /**
     * 更新试验检测状态
     * @author houxiaohui
     * @date 2022/6/13 14:14
     * @param id	id
     * @return void
     */
    void updatePageNum(String id);

    /**
     * 获取指定id的实体数据
     * @author houxiaohui
     * @date 2022/6/27 9:01
     * @param recordReviewId	试验检测id
     * @return com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus.BridgeTechnicalStatus
     */
    Date findRecordDateByRecordReviewId(String recordReviewId);
    /**
     * 更新总页数
     * @author qianxinghui
     * @date 2023/4/6 14:14
     * @param recordReviewId	试验检测id
     * @param id	id
     * @return void
     */
    void updateTotalPage(String recordReviewId,String id);
}
