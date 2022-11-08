package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * @author linjianhui
 * @date 2022/4/18 14:26
 */
public interface RecordChartConfigRepository extends IBaseRepository<RecordChartConfig, String>
{
    @Query(value = "select * from ct_sys_record_chart_config where del_flag = '1'" +
            " and (table_name like concat('%',:search,'%')" +
            " or (:search = '' or id in (select record_chart_config_id from ct_sys_record_chart_config_table_code where table_code like concat('%',:search,'%'))))" +
            " order by create_date desc", nativeQuery = true)
    List<RecordChartConfig> fuzzySearchList(@Param("search")String search);

    @Query(value = "select * from ct_sys_record_chart_config where del_flag = '1'" +
            " and table_name like concat('%',:tableName,'%')" +
            " and classify_ids like concat('%',:classifyId,'%')" +
            " and (:tableCode = '' or id in (select record_chart_config_id from ct_sys_record_chart_config_table_code where table_code like concat('%',:tableCode,'%')))" +
            " order by create_date desc", nativeQuery = true)
    List<RecordChartConfig> advancedSearchList(@Param("tableName")String tableName, @Param("classifyId")String classifyId, @Param("tableCode")String tableCode);

    /**
     * 根据模板获取相应记录表配置实体
     * @author houxiaohui
     * @date 2022/7/1 9:28
     * @param template 模板
     * @return com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig
     */
    RecordChartConfig findTopByTemplate(String template);

    /**
     * 根据是否离线查询记录表配置列表
     * @author leiyunhong
     * @date 2022-08-29 15:41:16
     * @param isOffline 是否离线
     */
    List<RecordChartConfig> findByIsOffline(String isOffline);
}
