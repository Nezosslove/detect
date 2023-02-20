package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 记录表配置接口
 * @author linjianhui
 * @date 2022/4/18 14:09
 */
public interface IRecordChartConfigService extends IBackService<RecordChartConfig>
{
    /**
     * 模糊查询列表
     * @author linjianhui
     * @date 2022/4/26 10:35
     * @param search 模糊搜索
     */
    List<RecordChartConfig> fuzzySearchList(String search);

    /**
     * 高级查询列表
     * @author linjianhui
     * @date 2022/4/26 10:35
     * @param tableName tableName
     * @param classifyId classifyId
     * @param tableCode tableCode
     */
    List<RecordChartConfig> advancedSearchList(String tableName, String classifyId, String tableCode);

    /**
     * 根据模板获取表编号
     * @author houxiaohui
     * @date 2022/7/1 10:11
     * @param template	模板
     * @return java.lang.String
     */
    String getTableCodes(String template);

    /**
     * 查询离线的所有表配置信息
     * @author leiyunhong
     * @date 2022-08-29 15:39:53
     * @param isOffline 是否离线
     */
    List<RecordChartConfig> findByIsOffline(String isOffline);

    /**
      * 获取所有记录表.
      * @author: yekuncai
      * @date: 2023/2/17 11:41
      * @param
      * @return:
      */
    List<RecordChartConfig> findAll();
}
