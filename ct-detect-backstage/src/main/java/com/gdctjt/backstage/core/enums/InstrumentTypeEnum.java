package com.gdctjt.backstage.core.enums;

import com.gdctjt.core.utils.Util;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 设备类型枚举
 * @author leiyunhong
 */
public enum InstrumentTypeEnum
{
    WD100KE("广州广材WD-100KE", "", ""),
    WD50KE("广州广材WD-50KE", "时间（s）", "变形（mm）"),
    XLD500E("广州广材XLD-500E", "时间（秒）", "变形（mm）"),

    MGAW5000("吉林金力MGAW-5000", "时间（s）", "负荷（KN）"),

    CBT1305("美特斯CBT1305", "时间（s）", "力（KN）"),
    CDT13052("美特斯CDT1305-2", "时间（s）", "力（N）"),
    CMT4104("美特斯CMT4104", "位移（mm）", "力（KN）"),
    CMT4304("美特斯CMT4304", "位移（mm）", "力（N）"),
    SHT4106("美特斯SHT4106", "时间（s）", "力（KN）"),
    SHT4106G("美特斯SHT4106-G", "变形（mm）", "力（KN）"),
    YAW4306("美特斯YAW4306", "时间（s）", "力（KN）"),

    WAW600S("上海华龙WAW-600S", "", ""),
    WDW300("上海华龙WDW-300", "时间（Sec）", "负荷（KN）"),
    WSC300("上海华龙WSC-300", "时间（s）", "松弛率（%）"),
    YJW10000("上海华龙YJW-10000", "应变（%）", "应力（MPa）");

    /**
     * 设备类型
     */
    private final String type;
    /**
     * x轴数据类型
     */
    private final String xDataType;
    /**
     * y轴数据类型
     */
    private final String yDataType;

    InstrumentTypeEnum(String type, String xDataType, String yDataType)
    {
        this.type = type;
        this.xDataType = xDataType;
        this.yDataType = yDataType;
    }

    /**
     * 通过type去枚举
     * @author leiyunhong
     * @date 2023-05-30 14:04:43
     * @param type 设备类型
     */
    public static InstrumentTypeEnum getInstrumentType(String type)
    {
        Map<String, InstrumentTypeEnum> map = Stream.of(values()).filter(a -> Util.blank.isNotBlank(a.getType())).collect(Collectors.toMap(InstrumentTypeEnum::getType, i -> i));
        return map.getOrDefault(type, null);
    }

    public String getType()
    {
        return type;
    }

    public String getxDataType()
    {
        return xDataType;
    }

    public String getyDataType()
    {
        return yDataType;
    }
}
