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
    public List<RecordChartConfig> fuzzySearchList(String search)
    {
        search = Util.blank.isBlank(search) ? "" : search;
        return recordChartConfigRepository.fuzzySearchList(search);
    }

    @Override
    public List<RecordChartConfig> advancedSearchList(String tableName, String classifyId, String tableCode)
    {
        tableName = Util.blank.isBlank(tableName) ? "" : tableName;
        classifyId = Util.blank.isBlank(classifyId) ? "" : classifyId;
        tableCode = Util.blank.isBlank(tableCode) ? "" : tableCode;
        return recordChartConfigRepository.advancedSearchList(tableName, classifyId, tableCode);
    }

    @Override
    public RecordChartConfig saveOrUpdate(RecordChartConfig recordChartConfig)
    {
        RecordChartConfig save = recordChartConfigRepository.save(recordChartConfig);
        if(Util.blank.isNotBlank(recordChartConfig.getTableCodeList()))
        {
            List<TableCode> tableCodeList = new ArrayList<>();
            for (String tableCodeStr : recordChartConfig.getTableCodeList())
            {
                TableCode tableCode = new TableCode();
                tableCode.setTableCode(tableCodeStr);
                tableCode.setRecordChartConfigId(save.getId());
                tableCodeList.add(tableCode);
            }
            tableCodeRepository.removeByRecordChartConfigIdIn(Collections.singletonList(save.getId()));
            tableCodeRepository.saveAll(tableCodeList);
        }
        return save;
    }
}
