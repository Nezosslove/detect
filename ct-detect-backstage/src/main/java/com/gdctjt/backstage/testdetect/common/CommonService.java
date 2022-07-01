package com.gdctjt.backstage.testdetect.common;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

/**
 * @author houxiaohui
 * @date 2022/7/1 10:06
 */
@Component
@RequiredArgsConstructor
public class CommonService
{
    private final IRecordChartConfigService recordChartConfigService;

    /**
     * 获取表编码
     * @author houxiaohui
     * @date 2022/7/1 10:26
     * @param entityName 业务表实体名称
     * @return java.lang.String
     */
    public String getTableCodes(String entityName)
    {
        String template = BusinessTableEnum.getTemplate(entityName);
        return recordChartConfigService.getTableCodes(template);
    }
}
