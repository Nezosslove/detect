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
     * 列表
     * @author linjianhui
     * @date 2022/4/18 14:35
     * @param search 模糊查询
     * @param tableName 表名称
     * @param tableCode 表编号
     * @param classify 所属分类
     * @param pageable 分页
     */
    Page<RecordChartConfig> listJson(String search, String tableName, String tableCode, String classify, Pageable pageable);
}
