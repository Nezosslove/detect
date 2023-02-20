package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode;

import com.gdctjt.backstage.core.service.BackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 表编号接口
 * @author linjianhui
 * @date 2022/4/19 14:09
 */
@Service
@RequiredArgsConstructor
public class TableCodeService extends BackService<TableCode> implements ITableCodeService
{
    private final TableCodeRepository tableCodeRepository;

    @Override
    public void removeByRecordChartConfigIdList(List<String> recordChartConfigIdList)
    {
        tableCodeRepository.removeByRecordChartConfigIdIn(recordChartConfigIdList);
    }

    @Override
    public List<TableCode> findByRecordChartConfigId(String recordChartConfigId)
    {
        return tableCodeRepository.findByRecordChartConfigId(recordChartConfigId);
    }

    @Override
    public List<TableCode> findByRecordChartConfigIdList(List<String> recordChartConfigIdList)
    {
        return tableCodeRepository.findByRecordChartConfigIdIn(recordChartConfigIdList);
    }

    @Override
    public List<TableCode> findAll()
    {
        return this.tableCodeRepository.findAll();
    }
}
