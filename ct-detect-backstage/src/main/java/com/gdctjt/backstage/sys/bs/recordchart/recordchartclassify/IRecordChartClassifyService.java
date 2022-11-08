package com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;

import java.util.List;

/**
 * 记录表分类接口
 * @author linjianhui
 * @date 2022/4/14 14:09
 */
public interface IRecordChartClassifyService extends IBackService<RecordChartClassify>
{
    /**
     * 获取树，按编号升序
     * @author linjianhui
     * @date 2022/4/14 16:01
     */
    List<ZtreeEntity> getTree();

    /**
     * 获列表
     * @author linjianhui
     * @date 2022/4/26 10:01
     */
    List<RecordChartClassify> findAll();
}
