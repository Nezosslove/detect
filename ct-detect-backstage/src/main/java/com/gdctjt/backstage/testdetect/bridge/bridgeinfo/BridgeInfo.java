package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 桥梁基本信息
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_bridge_info")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_bridge_info set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_bridge_info set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BridgeInfo extends BackEntity
{
    @ApiModelProperty(value="任务登记id")
    @Column(name = "taskRegisterId", columnDefinition = ("varchar(64) COMMENT '任务登记id'"))
    private String taskRegisterId;

    /****************A 桥梁所处行政区划代码********************/
    @ApiModelProperty(value="桥梁所处行政区划代码")
    @Column(name = "areaCode", columnDefinition = ("varchar(64) COMMENT '桥梁所处行政区划代码'"))
    private String areaCode;
    /************************************/

    /****************B 行政识别数据********************/
    @ApiModelProperty(value="路线编号")
    @Column(name = "routeCode", columnDefinition = ("varchar(64) COMMENT '路线编号'"))
    private String routeCode;

    @ApiModelProperty(value="路线名称")
    @Column(name = "routeName", columnDefinition = ("varchar(255) COMMENT '路线名称'"))
    private String routeName;

    @ApiModelProperty(value="路线等级")
    @Column(name = "routeGrade", columnDefinition = ("varchar(64) COMMENT '路线等级'"))
    private String routeGrade;

    @ApiModelProperty(value="桥梁编号")
    @Column(name = "bridgeCode", columnDefinition = ("varchar(64) COMMENT '桥梁编号'"))
    private String bridgeCode;

    @ApiModelProperty(value="桥梁名称")
    @Column(name = "bridgeName", columnDefinition = ("varchar(64) COMMENT '桥梁名称'"))
    private String bridgeName;

    @ApiModelProperty(value="桥位桩号")
    @Column(name = "bridgePositionNum", columnDefinition = ("varchar(64) COMMENT '桥位桩号'"))
    private String bridgePositionNum;

    @ApiModelProperty(value="功能类型")
    @Column(name = "functionType", columnDefinition = ("varchar(64) COMMENT '功能类型'"))
    private String functionType;

    @ApiModelProperty(value="被跨越道路（通道）名称")
    @Column(name = "acrossRoadName", columnDefinition = ("varchar(64) COMMENT '被跨越道路（通道）名称'"))
    private String acrossRoadName;

    @ApiModelProperty(value="被跨越道路（通道）桩号")
    @Column(name = "acrossRoadNum", columnDefinition = ("varchar(64) COMMENT '被跨越道路（通道）桩号'"))
    private String acrossRoadNum;

    @ApiModelProperty(value="设计载荷")
    @Column(name = "designLoad", columnDefinition = ("varchar(64) COMMENT '设计载荷'"))
    private String designLoad;

    @ApiModelProperty(value="桥梁坡度")
    @Column(name = "bridgeGrade", columnDefinition = ("varchar(64) COMMENT '桥梁坡度'"))
    private String bridgeGrade;

    @ApiModelProperty(value="桥梁平曲线半径")
    @Column(name = "bridgeFlatCurveRadius", columnDefinition = ("decimal(6,2) COMMENT '桥梁平曲线半径'"))
    private BigDecimal bridgeFlatCurveRadius;

    @ApiModelProperty(value="建成时间")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(name = "buildDate", columnDefinition = ("datetime COMMENT '建成时间'"))
    public Date buildDate;

    @ApiModelProperty(value="设计单位")
    @Column(name = "designUnit", columnDefinition = ("varchar(64) COMMENT '设计单位'"))
    private String designUnit;

    @ApiModelProperty(value="施工单位")
    @Column(name = "constructionUnit", columnDefinition = ("varchar(64) COMMENT '施工单位'"))
    private String constructionUnit;

    @ApiModelProperty(value="监理单位")
    @Column(name = "supervisionUnit", columnDefinition = ("varchar(64) COMMENT '监理单位'"))
    private String supervisionUnit;

    @ApiModelProperty(value="业主单位")
    @Column(name = "ownerUnit", columnDefinition = ("varchar(64) COMMENT '业主单位'"))
    private String ownerUnit;

    @ApiModelProperty(value="管养单位")
    @Column(name = "custodyUnit", columnDefinition = ("varchar(64) COMMENT '管养单位'"))
    private String custodyUnit;

    /****************C 桥梁技术指标********************/
    @ApiModelProperty(value="桥梁全长")
    @Column(name = "bridgeLength", columnDefinition = ("decimal(6,2) COMMENT '桥梁全长'"))
    private BigDecimal bridgeLength;

    @ApiModelProperty(value="桥面总宽（m）")
    @Column(name = "bridgeWidth", columnDefinition = ("decimal(6,2) COMMENT '桥面总宽（m）'"))
    private BigDecimal bridgeWidth;

    @ApiModelProperty(value="车道宽度（m）")
    @Column(name = "laneWidth", columnDefinition = ("decimal(6,2) COMMENT '车道宽度（m）'"))
    private BigDecimal laneWidth;

    @ApiModelProperty(value="人行道宽度（m）")
    @Column(name = "sidewalkWidth", columnDefinition = ("decimal(6,2) COMMENT '人行道宽度（m）'"))
    private BigDecimal sidewalkWidth;

    @ApiModelProperty(value="护栏或防撞墙高度（m）")
    @Column(name = "guardrailHeight", columnDefinition = ("decimal(6,2) COMMENT '护栏或防撞墙高度（m）'"))
    private BigDecimal guardrailHeight;

    @ApiModelProperty(value="中央分隔带宽度")
    @Column(name = "centralDividerWidth", columnDefinition = ("decimal(6,2) COMMENT '中央分隔带宽度'"))
    private BigDecimal centralDividerWidth;

    @ApiModelProperty(value="桥面标准净空（m）")
    @Column(name = "bridgeStandardClearance", columnDefinition = ("decimal(6,2) COMMENT '桥面标准净空（m）'"))
    private BigDecimal bridgeStandardClearance;

    @ApiModelProperty(value="桥面实际净空（m）")
    @Column(name = "bridgeActualClearance", columnDefinition = ("decimal(6,2) COMMENT '桥面实际净空（m）'"))
    private BigDecimal bridgeActualClearance;

    @ApiModelProperty(value="桥下通航等级及标准净空（m）")
    @Column(name = "underBridgeNavigationGrade", columnDefinition = ("decimal(6,2) COMMENT '桥下通航等级及标准净空（m）'"))
    private BigDecimal underBridgeStandardClearance;

    @ApiModelProperty(value="桥下实际净空")
    @Column(name = "underBridgeActualClearance", columnDefinition = ("decimal(6,2) COMMENT '桥下实际净空'"))
    private BigDecimal underBridgeActualClearance;

    @ApiModelProperty(value="引道总宽（m）")
    @Column(name = "approachWidth", columnDefinition = ("decimal(6,2) COMMENT '引道总宽（m）'"))
    private BigDecimal approachWidth;

    @ApiModelProperty(value="引道线形或曲线半径（m）1")
    @Column(name = "approachCurveRadiusOne", columnDefinition = ("varchar(64) COMMENT '引道线形或曲线半径（m）1'"))
    private String approachCurveRadiusOne;

    @ApiModelProperty(value="引道线形或曲线半径（m）2")
    @Column(name = "approachCurveRadiusTwo", columnDefinition = ("varchar(64) COMMENT '引道线形或曲线半径（m）2'"))
    private String approachCurveRadiusTwo;

    @ApiModelProperty(value="设计洪水频率及其水位1")
    @Column(name = "designFloodFrequencyOne", columnDefinition = ("varchar(64) COMMENT '设计洪水频率及其水位1'"))
    private String designFloodFrequencyOne;

    @ApiModelProperty(value="设计洪水频率及其水位2")
    @Column(name = "designFloodFrequencyTwo", columnDefinition = ("varchar(64) COMMENT '设计洪水频率及其水位2'"))
    private String designFloodFrequencyTwo;

    @ApiModelProperty(value="历史洪水位")
    @Column(name = "historicalFloodLevel", columnDefinition = ("varchar(64) COMMENT '历史洪水位'"))
    private String historicalFloodLevel;

    @ApiModelProperty(value="设计地震动峰值加速度系数")
    @Column(name = "designEarthquakeCoefficient", columnDefinition = ("decimal(6,3) COMMENT '设计地震动峰值加速度系数'"))
    private BigDecimal designEarthquakeCoefficient;

    @ApiModelProperty(value="桥面高程（m）")
    @Column(name = "bridgeElevation", columnDefinition = ("decimal(6,2) COMMENT '桥面高程（m）'"))
    private BigDecimal bridgeElevation;
    /************************************/

    /****************D 桥梁结构信息********************/
    @ApiModelProperty(value="桥梁分孔（m）")
    @Column(name = "bridgeHole", columnDefinition = ("decimal(6,2) COMMENT '桥梁分孔（m）'"))
    private BigDecimal bridgeHole;

    @ApiModelProperty(value="结构体系")
    @Column(name = "structuralSystem", columnDefinition = ("varchar(64) COMMENT '结构体系'"))
    private String structuralSystem;

    /**************桥面系形式与材料****************/
    @ApiModelProperty(value="人行道、路缘-右")
    @Column(name = "sidewalkRight", columnDefinition = ("varchar(64) COMMENT '人行道、路缘-右'"))
    private String sidewalkRight;

    @ApiModelProperty(value="人行道、路缘-左")
    @Column(name = "sidewalkLeft", columnDefinition = ("varchar(64) COMMENT '人行道、路缘-左'"))
    private String sidewalkLeft;

    @ApiModelProperty(value="栏杆、护栏-中护栏-护栏等级")
    @Column(name = "centerFenceGuardrailGrade", columnDefinition = ("varchar(64) COMMENT '栏杆、护栏-中护栏-护栏等级'"))
    private String centerFenceGuardrailGrade;

    @ApiModelProperty(value="栏杆、护栏-边护栏-护栏等级")
    @Column(name = "sideFenceGuardrailGrade", columnDefinition = ("varchar(64) COMMENT '栏杆、护栏-边护栏-护栏等级'"))
    private String sideFenceGuardrailGrade;

    @ApiModelProperty(value="照明、标志")
    @Column(name = "lightingAndSign", columnDefinition = ("varchar(64) COMMENT '照明、标志'"))
    private String lightingAndSign;

    /**************下部结构形式与材料****************/
    @ApiModelProperty(value="锥坡、护坡-左（小桩号侧）")
    @Column(name = "conicalSlopeLeftSmallPile", columnDefinition = ("varchar(64) COMMENT '锥坡、护坡-左（小桩号侧）'"))
    private String conicalSlopeLeftSmallPile;

    @ApiModelProperty(value="锥坡、护坡-右（小桩号侧）")
    @Column(name = "conicalSlopeRightSmallPile", columnDefinition = ("varchar(64) COMMENT '锥坡、护坡-右（小桩号侧）'"))
    private String conicalSlopeRightSmallPile;

    @ApiModelProperty(value="锥坡、护坡-左（大桩号侧）")
    @Column(name = "conicalSlopeLeftBigPile", columnDefinition = ("varchar(64) COMMENT '锥坡、护坡-左（大桩号侧）'"))
    private String conicalSlopeLeftBigPile;

    @ApiModelProperty(value="锥坡、护坡-右（大桩号侧）")
    @Column(name = "conicalSlopeRightBigPile", columnDefinition = ("varchar(64) COMMENT '锥坡、护坡-右（大桩号侧）'"))
    private String conicalSlopeRightBigPile;

    @ApiModelProperty(value="翼墙、耳墙-左（小桩号侧）")
    @Column(name = "wingWallLeftSmallPile", columnDefinition = ("varchar(64) COMMENT '翼墙、耳墙-左（小桩号侧）'"))
    private String wingWallLeftSmallPile;

    @ApiModelProperty(value="翼墙、耳墙-右（小桩号侧）")
    @Column(name = "wingWallRightSmallPile", columnDefinition = ("varchar(64) COMMENT '翼墙、耳墙-右（小桩号侧）'"))
    private String wingWallRightSmallPile;

    @ApiModelProperty(value="翼墙、耳墙-左（大桩号侧）")
    @Column(name = "wingWallLeftBigPile", columnDefinition = ("varchar(64) COMMENT '翼墙、耳墙-左（大桩号侧）'"))
    private String wingWallLeftBigPile;

    @ApiModelProperty(value="翼墙、耳墙-右（小桩号侧）")
    @Column(name = "wingWallRightBigPile", columnDefinition = ("varchar(64) COMMENT '翼墙、耳墙-右（大桩号侧）'"))
    private String wingWallRightBigPile;

    /**************支座形式材料与附属设施****************/
    @ApiModelProperty(value="航标及排水系统-航标-位置")
    @Column(name = "beaconPosition", columnDefinition = ("varchar(64) COMMENT '航标及排水系统-航标-位置'"))
    private String beaconPosition;

    @ApiModelProperty(value="航标及排水系统-航标-形式")
    @Column(name = "beaconForm", columnDefinition = ("varchar(255) COMMENT '航标及排水系统-航标-形式'"))
    private String beaconForm;

    @ApiModelProperty(value="航标及排水系统-排水系统-位置")
    @Column(name = "drainageSystemPosition", columnDefinition = ("varchar(64) COMMENT '航标及排水系统-航标-位置'"))
    private String drainageSystemPosition;

    @ApiModelProperty(value="航标及排水系统-排水系统-形式")
    @Column(name = "drainageSystemForm", columnDefinition = ("varchar(255) COMMENT '航标及排水系统-航标-形式'"))
    private String drainageSystemForm;

    @ApiModelProperty(value="调治构造物")
    @Column(name = "regulatingStructure", columnDefinition = ("varchar(255) COMMENT '调治构造物'"))
    private String regulatingStructure;
    /************************************/

    /****************E 桥梁档案资料********************/
    @ApiModelProperty(value="设计图纸")
    @Column(name = "designDrawing", columnDefinition = ("varchar(64) COMMENT '设计图纸'"))
    private String designDrawing;

    @ApiModelProperty(value="设计文件")
    @Column(name = "designDocument", columnDefinition = ("varchar(64) COMMENT '设计文件'"))
    private String designDocument;

    @ApiModelProperty(value="竣工图纸")
    @Column(name = "completionDrawing", columnDefinition = ("varchar(64) COMMENT '竣工图纸'"))
    private String completionDrawing;

    @ApiModelProperty(value="施工文件（含施工缺陷处理）")
    @Column(name = "constructionDocument", columnDefinition = ("varchar(64) COMMENT '施工文件（含施工缺陷处理）'"))
    private String constructionDocument;

    @ApiModelProperty(value="验收文件")
    @Column(name = "acceptanceDocument", columnDefinition = ("varchar(64) COMMENT '验收文件'"))
    private String acceptanceDocument;

    @ApiModelProperty(value="行政审批文件")
    @Column(name = "administrationApproveFile", columnDefinition = ("varchar(64) COMMENT '行政审批文件'"))
    private String administrationApproveFile;

    @ApiModelProperty(value="定期检查资料")
    @Column(name = "periodicCheckData", columnDefinition = ("varchar(64) COMMENT '定期检查资料'"))
    private String periodicCheckData;

    @ApiModelProperty(value="特殊检查资料")
    @Column(name = "specialCheckData", columnDefinition = ("varchar(64) COMMENT '特殊检查资料'"))
    private String specialCheckData;

    @ApiModelProperty(value="历次维修、加固资料")
    @Column(name = "previousMaintenanceInfo", columnDefinition = ("varchar(64) COMMENT '历次维修、加固资料'"))
    private String previousMaintenanceInfo;

    @ApiModelProperty(value="其他档案")
    @Column(name = "otherFile", columnDefinition = ("varchar(64) COMMENT '其他档案'"))
    private String otherFile;

    @ApiModelProperty(value="档案形式")
    @Column(name = "fileForm", columnDefinition = ("varchar(64) COMMENT '档案形式'"))
    private String fileForm;

    @ApiModelProperty(value="建档时间（年/月）")
    @JsonFormat(pattern = "yyyy-MM", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM")
    @Column(name = "filingDate", columnDefinition = ("datetime COMMENT '建档时间（年/月）'"))
    private Date filingDate;
    /************************************/

    /****************F 桥梁检测评定历史********************/
    /************************************/

    /****************G 养护处治记录********************/
    /************************************/

    /****************H 需要说明的事项（含桥梁管养单位的变更情况）********************/
    @ApiModelProperty(value="桥梁总体照片")
    @Column(name = "bridgeOverallSessionId", columnDefinition = ("varchar(64) COMMENT '桥梁总体照片'"))
    private String bridgeOverallSessionId;

    @ApiModelProperty(value="桥梁正面照片")
    @Column(name = "bridgeFrontSessionId", columnDefinition = ("varchar(64) COMMENT '桥梁正面照片'"))
    private String bridgeFrontSessionId;

    @ApiModelProperty(value="桥梁工程师")
    @Column(name = "bridgeEngineerUserId", columnDefinition = ("varchar(64) COMMENT '桥梁工程师'"))
    private String bridgeEngineerUserId;

    @ApiModelProperty(value="填卡人")
    @Column(name = "cardFillerUserId", columnDefinition = ("varchar(64) COMMENT '填卡人'"))
    private String cardFillerUserId;

    @ApiModelProperty(value="填卡日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(name = "cardFillingDate", columnDefinition = ("datetime COMMENT '填卡日期'"))
    public Date cardFillingDate;
    /************************************/

}
