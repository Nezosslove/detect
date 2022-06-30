package com.gdctjt.report.core.constants;

/**
 * 表类型
 * @author qianxinghui
 * @date 2022/6/30 8:23
 */
public enum ReportTypeEnum
{

    BRIDGETECHNICALCONDITIONSCHEDULE("BridgeTechnicalConditionSchedule","桥梁技术状况试验检测记录表（附图）.rpx" ),
    BRIDGETECHNICALCONDITION("BridgeTechnicalCondition","桥梁技术状况试验检测记录表.rpx"),
    SOILLIMITMOISTURE("SoilLimitMoisture","土的界限含水率试验检测表（液塑限联合测定仪法）.rpx"),
    CEMENTWATERCONDENSE("CementWaterCondense","水泥标准稠度用水量、凝结时间试验检测记录表.rpx"),
    TUNNELTECHNICALSTATUS("TunnelTechnicalStatus","隧道技术状况试验检测记录表.rpx" ),
    TUNNELTECHNICALSTATUSIMG("TunnelTechnicalStatusImg","隧道技术状况试验检测记录表（附图）.rpx");

    ReportTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;

    }

    private final String value;
    private final String description;

    public String getValue()
    {
        return value;
    }
    public String getDescription() {return description; }

}
