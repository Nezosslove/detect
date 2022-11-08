package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

/**
 * @author linjianhui
 * @date 2022/4/19 14:26
 */
public interface TableCodeRepository extends IBaseRepository<TableCode, String>
{
    /**
     * 根据记录表配置id删除
     * @author linjianhui
     * @date 2022/4/19 14:19
     * @param recordChartConfigIdList 记录表配置idList
     */
    void removeByRecordChartConfigIdIn(List<String> recordChartConfigIdList);

    /**
     * 根据记录表配置id获取
     * @author linjianhui
     * @date 2022/4/19 14:19
     * @param recordChartConfigId 记录表配置id
     */
    List<TableCode> findByRecordChartConfigId(String recordChartConfigId);

    /**
     * 根据记录表配置idList获取
     * @author linjianhui
     * @date 2022/4/19 14:19
     * @param recordChartConfigIdList 记录表配置idList
     */
    List<TableCode> findByRecordChartConfigIdIn(List<String> recordChartConfigIdList);
}
