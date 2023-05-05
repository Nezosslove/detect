package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 表编号接口
 * @author linjianhui
 * @date 2022/4/19 14:09
 */
public interface ITableCodeService extends IBackService<TableCode>
{
    /**
     * 根据记录表配置id删除
     * @author linjianhui
     * @date 2022/4/19 14:19
     * @param recordChartConfigIdList 记录表配置idList
     */
    void removeByRecordChartConfigIdList(List<String> recordChartConfigIdList);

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
    List<TableCode> findByRecordChartConfigIdList(List<String> recordChartConfigIdList);

    /**
      * 获取所有记录表编号
      * @author: yekuncai
      * @date: 2023/2/17 11:52
      * @param
      * @return:
      */
    List<TableCode> findAll();
}
