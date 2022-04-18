package com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

/**
 * @author linjianhui
 * @date 2022/4/14 14:26
 */
public interface RecordChartClassifyRepository extends IBaseRepository<RecordChartClassify, String>
{
    /**
     * 获取列表
     * @author linjianhui
     * @date 2022/4/15 11:19
     * @param level level
     */
    List<RecordChartClassify> findByLevel(Integer level);
}
