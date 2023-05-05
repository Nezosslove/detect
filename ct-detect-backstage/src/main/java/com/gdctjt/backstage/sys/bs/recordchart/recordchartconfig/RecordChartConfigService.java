package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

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
        tableCodeRepository.removeByRecordChartConfigIdIn(Collections.singletonList(save.getId()));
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
            tableCodeRepository.saveAll(tableCodeList);
        }
        return save;
    }

    @Override
    public String getTableCodes(String template)
    {
        RecordChartConfig recordChartConfig = recordChartConfigRepository.findTopByTemplate(template);
        List<TableCode> tableCodeList = tableCodeRepository.findByRecordChartConfigId(recordChartConfig.getId());
        String tableCodes = tableCodeList.stream().map(TableCode::getTableCode).collect(Collectors.joining(Util.str.LF));
        return tableCodes;
    }

    @Override
    public List<RecordChartConfig> findByIsOffline(String isOffline)
    {
        return this.recordChartConfigRepository.findByIsOffline(isOffline);
    }

    @Override
    public List<RecordChartConfig> findAll()
    {
        return this.recordChartConfigRepository.findAll();
    }
}
