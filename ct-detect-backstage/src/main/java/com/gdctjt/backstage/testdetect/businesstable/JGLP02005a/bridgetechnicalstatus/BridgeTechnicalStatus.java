package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:16
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_bridge_technical_status")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@SQLDelete(sql = "update bs_tb_bridge_technical_status set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_bridge_technical_status set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "JGLP02005a", name = "桥梁技术状况试验检测记录表")
public class BridgeTechnicalStatus extends BackEntity
{
    @ApiModelProperty(value="试验检测实体id")
    @Column(columnDefinition = ("varchar(64) COMMENT '试验检测实体id'"))
    private String recordReviewId;

    @Range(min = 1)
    @ApiModelProperty(value="第几页")
    @Column(columnDefinition = ("integer(2) COMMENT '第几页'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"第几页"})
    private Integer pageNo;

    @Range(min = 1)
    @ApiModelProperty(value="总页数")
    @Column(columnDefinition = ("integer(2) COMMENT '总页数'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"总页数"})
    private Integer totalPage;

    @ApiModelProperty(value="表编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '表编号'"))
    private String tableCodes;

    @ApiModelProperty(value="检测单位")
    @Column(columnDefinition = ("varchar(255) COMMENT '检测单位'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测单位"})
    private String deptName;

    @ApiModelProperty(value="记录编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"记录编号"})
    private String recordCode;

    @ApiModelProperty(value="桥梁名称")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '桥梁名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"桥梁名称"})
    private String bridgeName;

    @ApiModelProperty(value="路线名称")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '路线名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"路线名称"})
    private String lineName;

    @ApiModelProperty(value="委托/任务编号")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(20) COMMENT '委托/任务编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"委托/任务编号"})
    private String taskCode;

    @ApiModelProperty(value="仪器名称及编号")
    @Length(max = 100)
    @Column(columnDefinition = ("varchar(100) COMMENT '仪器名称及编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"仪器名称及编号"})
    private String instrumentCode;

    @ApiModelProperty(value="检测环境")
    @Length(max = 20)
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测环境"})
    @Column(columnDefinition = ("varchar(20) COMMENT '检测环境'"))
    private String detectInstrument;

    @Dict("JCYJ")
    @ApiModelProperty(value="检测依据")
    @Length(max = 100)
    @Column(columnDefinition = ("varchar(100) COMMENT '检测依据'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测依据"})
    private String detectBasis;

    @ApiModelProperty(value="检测日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("varchar(100) COMMENT '检测日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测日期"})
    private Date detectDate;

    @ApiModelProperty(value="跨径组合")
    @Length(max = 100)
    @Column(columnDefinition = ("varchar(100) COMMENT '跨径组合'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"跨径组合"})
    private String spanCombination;

    @ApiModelProperty(value="结构形式")
    @Length(max = 100)
    @Column(columnDefinition = ("varchar(100) COMMENT '结构形式'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"结构形式"})
    private String structuralStyle;

    @ApiModelProperty(value="部件名称第1行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第1行"})
    private String partNameRow1;

    @ApiModelProperty(value="部件名称第2行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第2行"})
    private String partNameRow2;

    @ApiModelProperty(value="部件名称第3行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第3行"})
    private String partNameRow3;

    @ApiModelProperty(value="部件名称第4行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第4行"})
    private String partNameRow4;

    @ApiModelProperty(value="部件名称第5行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第5行"})
    private String partNameRow5;

    @ApiModelProperty(value="部件名称第6行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第6行"})
    private String partNameRow6;

    @ApiModelProperty(value="部件名称第7行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第7行"})
    private String partNameRow7;

    @ApiModelProperty(value="部件名称第8行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第8行"}, defaultValue = "翼墙、耳墙")
    private String partNameRow8;

    @ApiModelProperty(value="部件名称第9行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第9行"}, defaultValue = "锥坡、护坡")
    private String partNameRow9;

    @ApiModelProperty(value="部件名称第10行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第10行"}, defaultValue = "桥墩")
    private String partNameRow10;

    @ApiModelProperty(value="部件名称第11行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第11行"}, defaultValue = "桥台")
    private String partNameRow11;

    @ApiModelProperty(value="部件名称第12行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第12行"}, defaultValue = "墩台基础")
    private String partNameRow12;

    @ApiModelProperty(value="部件名称第13行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第13行"}, defaultValue = "河床")
    private String partNameRow13;

    @ApiModelProperty(value="部件名称第14行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第14行"}, defaultValue = "调制构造物")
    private String partNameRow14;

    @ApiModelProperty(value="部件名称第15行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第15行"}, defaultValue = "桥面铺装")
    private String partNameRow15;

    @ApiModelProperty(value="部件名称第16行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第16行"}, defaultValue = "伸缩缝")
    private String partNameRow16;

    @ApiModelProperty(value="部件名称第17行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第17行"}, defaultValue = "人行道")
    private String partNameRow17;

    @ApiModelProperty(value="部件名称第18行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第18行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第18行"}, defaultValue = "栏杆、护栏")
    private String partNameRow18;

    @ApiModelProperty(value="部件名称第19行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第19行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第19行"}, defaultValue = "排水系统")
    private String partNameRow19;

    @ApiModelProperty(value="部件名称第20行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第20行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第20行"}, defaultValue = "照明、标志")
    private String partNameRow20;

    @ApiModelProperty(value="数量第1行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第1行"})
    private BigDecimal numRow1;

    @ApiModelProperty(value="数量第2行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第2行"})
    private BigDecimal numRow2;

    @ApiModelProperty(value="数量第3行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第3行"})
    private BigDecimal numRow3;

    @ApiModelProperty(value="数量第4行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第4行"})
    private BigDecimal numRow4;

    @ApiModelProperty(value="数量第5行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第5行"})
    private BigDecimal numRow5;

    @ApiModelProperty(value="数量第6行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第6行"})
    private BigDecimal numRow6;

    @ApiModelProperty(value="数量第7行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第7行"})
    private BigDecimal numRow7;

    @ApiModelProperty(value="数量第8行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第8行"})
    private BigDecimal numRow8 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第9行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第9行"})
    private BigDecimal numRow9 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第10行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第10行"})
    private BigDecimal numRow10 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第11行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第11行"})
    private BigDecimal numRow11 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第12行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第12行"})
    private BigDecimal numRow12 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第13行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第13行"})
    private BigDecimal numRow13 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第14行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第14行"})
    private BigDecimal numRow14 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第15行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第15行"})
    private BigDecimal numRow15 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第16行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第16行"})
    private BigDecimal numRow16 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第17行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第17行"})
    private BigDecimal numRow17 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第18行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第18行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第18行"})
    private BigDecimal numRow18 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第19行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第19行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第19行"})
    private BigDecimal numRow19 = new BigDecimal(0.0);

    @ApiModelProperty(value="数量第20行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '数量第20行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"数量", "第20行"})
    private BigDecimal numRow20 = new BigDecimal(0.0);

    @ApiModelProperty(value="检测人姓名")
    @Column(columnDefinition = ("varchar(1000) COMMENT '检测人姓名'"))
    private String detectUserNames;

    @ApiModelProperty(value="检测人ids")
    @Column(columnDefinition = ("varchar(1000) COMMENT '检测人ids'"))
    private String detectUserIds;

    @ApiModelProperty(value="记录日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '记录日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"日期"})
    private Date recordDate;

    @Transient
    private String type = "BridgeTechnicalStatus";
}
