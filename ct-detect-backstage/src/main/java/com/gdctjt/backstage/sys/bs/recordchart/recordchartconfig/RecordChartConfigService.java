package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 记录表配置接口
 * @author linjianhui
 * @date 2022/4/18 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordChartConfigService extends BackService<RecordChartConfig> implements IRecordChartConfigService
{
    private final RecordChartConfigRepository recordChartConfigRepository;
    private final TableCodeRepository tableCodeRepository;

    @Override
    public Page<RecordChartConfig> listJson(String search, String tableName, String tableCode, String classify, Pageable pageable)
    {
        StringBuilder condition = new StringBuilder();
        if (Util.blank.isNotBlank(tableName))
        {
            condition.append("tableName like '%").append(tableName.trim()).append("%' and ");
        }
        if (Util.blank.isNotBlank(tableCode))
        {
            condition.append("tableCode like '%").append(tableCode.trim()).append("%' and ");
        }
        if (Util.blank.isNotBlank(classify))
        {
            List<String> list = Util.str.split(classify, ',');
            condition.append("classify in ('").append(Util.str.join("','", list)).append("') and ");
        }
        return fuzzySearch(search, pageable, condition.toString(), null, null);
    }

    @Override
    public RecordChartConfig saveOrUpdate(RecordChartConfig recordChartConfig)
    {
        if(Util.blank.isNotBlank(recordChartConfig.getTableCodeList()))
        {
            List<TableCode> tableCodeList = new ArrayList<>();
            for (String tableCodeStr : recordChartConfig.getTableCodeList())
            {
                TableCode tableCode = new TableCode();
                tableCode.setTableCode(tableCodeStr);
                tableCode.setRecordChartConfigId(recordChartConfig.getId());
                tableCodeList.add(tableCode);
            }
            tableCodeRepository.removeByRecordChartConfigId(recordChartConfig.getId());
            tableCodeRepository.saveAll(tableCodeList);
        }
        return recordChartConfigRepository.save(recordChartConfig);
    }
}
