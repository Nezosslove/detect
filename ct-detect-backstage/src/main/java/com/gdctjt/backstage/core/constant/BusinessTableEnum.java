package com.gdctjt.backstage.core.constant;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author houxiaohui
 * @date 2022/7/1 9:23
 */
public enum BusinessTableEnum
{

    CULVERTTECHNICALSTATUS("CulvertTechnicalStatus","TableCulvertTechnicalConditions","涵洞技术状况试验检测记录表"),
    CULVERTTECHNICALSTATUSIMG("CulvertTechnicalStatusImg", "TableCulvertTechnicalConditionsFigure", "涵洞技术状况试验检测记录表（附图）"),
    BRIDGETECHNICALSTATUS("BridgeTechnicalStatus", "TableBridgeTechnicalConditionsFirst", "JGLP02005a桥梁技术状况试验检测记录表"),
    BRIDGETECHNICALCONDITIONSCHEDULE("BridgeTechnicalConditionSchedule","TableBridgeTechnicalConditionsFigure", "JGLP02005c桥梁技术状况试验检测记录表（附图）"),
    BRIDGETECHNICALCONDITION("BridgeTechnicalCondition", "TableBridgeTechnicalConditionsSecond", "JGLP05017桥梁技术状况试验检测记录表"),
    SOILLIMITMOISTURE("SoilLimitMoisture", "TableSoilLimitMoisture", "土的界限含水率试验检测记录表（液塑限联合测定仪法）"),
    CEMENTWATERCONDENSE("CementWaterCondense", "TableCementStandardConsistency", "水泥标准稠度用水量、凝结时间试验检测记录表"),
    TUNNELTECHNICALSTATUS("TunnelTechnicalStatus", "TableTunnelTechnicalConditions", "隧道技术状况试验检测记录表"),
    TUNNELTECHNICALSTATUSIMG("TunnelTechnicalStatusImg", "TableTunnelTechnicalConditionsFigure", "隧道技术状况试验检测记录表（附图）");

    BusinessTableEnum(String entityName, String template, String description)
    {
        this.entityName = entityName;
        this.template = template;
        this.description = description;
    }
    //业务表实体名称
    private final String entityName;
    //前端模板名
    private final String template;
    //业务表名称
    private final String description;

    public static String getTemplate(String entityName)
    {
        Map<String, String> map = Stream.of(values()).collect(Collectors.toMap(BusinessTableEnum::getEntityName, BusinessTableEnum::getTemplate));
        return map.get(entityName);
    }

    public static String getDescription(String entityName)
    {
        Map<String, String> map = Stream.of(values()).collect(Collectors.toMap(BusinessTableEnum::getEntityName, BusinessTableEnum::getDescription));
        return map.get(entityName);
    }

    public static String getEntityName(String template)
    {
        Map<String, String> map = Stream.of(values()).collect(Collectors.toMap(BusinessTableEnum::getTemplate, BusinessTableEnum::getEntityName));
        return map.get(template);
    }

    public String getEntityName()
    {
        return entityName;
    }

    public String getTemplate()
    {
        return template;
    }
    public String getDescription()
    {
        return description;
    }
}
