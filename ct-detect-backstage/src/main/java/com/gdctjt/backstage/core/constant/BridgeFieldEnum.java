package com.gdctjt.backstage.core.constant;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 工作台类型
 * @author zhangke
 * @date 2020/12/30 8:23
 */
public enum BridgeFieldEnum
{

    areaCode("areaCode","桥梁所处行政区划代码", 1),
    routeCode("routeCode","路线编号", 3),
    routeName("routeName","路线名称", 3),
    routeGrade("routeGrade","路线等级", 3),
    bridgeCode("bridgeCode","桥梁编号", 4),
    bridgeName("bridgeName","桥梁名称", 4),
    bridgePositionNum("bridgePositionNum","桥位桩号", 4),
    functionType("functionType","功能类型", 5),
    acrossRoadName("acrossRoadName","被跨越道路（通道）名称", 5),
    acrossRoadNum("acrossRoadNum","被跨越道路（通道）桩号", 5),
    designLoad("designLoad","设计载荷", 6),
    bridgeGrade("bridgeGrade","桥梁坡度", 6),
    bridgeFlatCurveRadius("bridgeFlatCurveRadius","桥梁平曲线半径", 6),
    buildDate("buildDate","建成时间", 7),
    designUnit("designUnit","设计单位", 7),
    constructionUnit("constructionUnit","施工单位", 7),
    supervisionUnit("supervisionUnit","监理单位", 8),
    ownerUnit("ownerUnit","业主单位", 8),
    custodyUnit("custodyUnit","管养单位", 8),
    bridgeLength("bridgeLength","桥梁全长", 10),
    bridgeWidth("bridgeWidth","桥面总宽（m）", 10),
    laneWidth("laneWidth","车道宽度（m）", 10),
    sidewalkWidth("sidewalkWidth","人行道宽度（m）", 11),
    guardrailHeight("guardrailHeight","护栏或防撞墙高度（m）", 11),
    centralDividerWidth("centralDividerWidth","中央分隔带宽度", 11),
    bridgeStandardClearance("bridgeStandardClearance","桥面标准净空（m）", 12),
    bridgeActualClearance("bridgeActualClearance","桥面实际净空（m）", 12),
    underBridgeStandardClearance("underBridgeStandardClearance","桥下通航等级及标准净空（m）", 12),
    underBridgeActualClearance("underBridgeActualClearance","桥下实际净空", 13),
    approachWidth("approachWidth","引道总宽（m）", 13),
    approachCurveRadiusOne("approachCurveRadiusOne","引道线形或曲线半径（m）1", 13),
    approachCurveRadiusTwo("approachCurveRadiusTwo","引道线形或曲线半径（m）2", 14),
    designFloodFrequencyOne("designFloodFrequencyOne","设计洪水频率及其水位1", 15),
    designFloodFrequencyTwo("designFloodFrequencyTwo","设计洪水频率及其水位2", 16),
    historicalFloodLevel("historicalFloodLevel","历史洪水位", 15),
    designEarthquakeCoefficient("designEarthquakeCoefficient","设计地震动峰值加速度系数", 15),
    bridgeElevation("bridgeElevation","桥面高程（m）", 17),
    bridgeHole("bridgeHole","桥梁分孔（m）", 19),
    structuralSystem("structuralSystem","结构体系", 20),
    sidewalkLeft("sidewalkLeft","人行道、路缘-左", 27),
    sidewalkRight("sidewalkRight","人行道、路缘-右", 28),
    centerFenceGuardrailGrade("centerFenceGuardrailGrade","栏杆、护栏-中护栏-护栏等级", 29),
    sideFenceGuardrailGrade("sideFenceGuardrailGrade","栏杆、护栏-边护栏-护栏等级", 30),
    lightingAndSign("lightingAndSign","照明、标志", 31),
    conicalSlopeLeftSmallPile("conicalSlopeLeftSmallPile","锥坡、护坡-左（小桩号侧）", 36),
    conicalSlopeRightSmallPile("conicalSlopeRightSmallPile","锥坡、护坡-右（小桩号侧）", 37),
    conicalSlopeLeftBigPile("conicalSlopeLeftBigPile","锥坡、护坡-左（大桩号侧）", 38),
    conicalSlopeRightBigPile("conicalSlopeRightBigPile","锥坡、护坡-右（大桩号侧）", 39),
    wingWallLeftSmallPile("wingWallLeftSmallPile","翼墙、耳墙-左（小桩号侧）", 40),
    wingWallRightSmallPile("wingWallRightSmallPile","翼墙、耳墙-右（小桩号侧）", 41),
    wingWallLeftBigPile("wingWallLeftBigPile","翼墙、耳墙-左（大桩号侧）", 42),
    wingWallRightBigPile("wingWallRightBigPile","翼墙、耳墙-右（小桩号侧）", 43),
    beaconPosition("beaconPosition","航标及排水系统-航标-位置", 53),
    beaconForm("beaconForm","航标及排水系统-航标-形式", 53),
    drainageSystemPosition("drainageSystemPosition","航标及排水系统-排水系统-位置", 55),
    drainageSystemForm("drainageSystemForm","航标及排水系统-排水系统-形式", 55),
    regulatingStructure("regulatingStructure","调治构造物", 56),
    designDrawing("designDrawing","设计图纸", 58),
    designDocument("designDocument","设计文件", 58),
    completionDrawing("completionDrawing","竣工图纸", 58),
    constructionDocument("constructionDocument","施工文件（含施工缺陷处理）", 59),
    acceptanceDocument("acceptanceDocument","验收文件", 59),
    administrationApproveFile("administrationApproveFile","行政审批文件", 59),
    periodicCheckData("periodicCheckData","定期检查资料", 60),
    specialCheckData("specialCheckData","特殊检查资料", 60),
    previousMaintenanceInfo("previousMaintenanceInfo","历次维修、加固资料", 60),
    otherFile("otherFile","其他档案", 61),
    fileForm("fileForm","档案形式", 61),
    filingDate("filingDate","建档时间（年/月）", 61),
    bridgeOverallSessionId("bridgeOverallSessionId","桥梁总体照片", 73),
    bridgeFrontSessionId("bridgeFrontSessionId","桥梁正面照片", 73),
    bridgeEngineerUserName("bridgeEngineerUserName","桥梁工程师名称", 74),
    cardFillerUserName("cardFillerUserName","填卡人名称", 74),
    cardFillingDate("cardFillingDate","填卡日期", 74)
    ;

    BridgeFieldEnum(String name, String description, Integer row)
    {
        this.name = name;
        this.description = description;
        this.row = row;
    }

    private final String name;
    private final String description;
    private final Integer row;

    public String getName()
    {
        return name;
    }
    public String getDescription()
    {
        return description;
    }

    public Integer getRow()
    {
        return row;
    }

    public static List<String> getNameList()
    {
        List<String> nameList = Stream.of(values()).map(BridgeFieldEnum::getName).collect(Collectors.toList());
        return nameList;
    }

    public static Integer getRow(String name)
    {
        Map<String, Integer> map = Stream.of(values()).collect(Collectors.toMap(BridgeFieldEnum::getName, BridgeFieldEnum::getRow));
        return map.get(name);
    }
}
