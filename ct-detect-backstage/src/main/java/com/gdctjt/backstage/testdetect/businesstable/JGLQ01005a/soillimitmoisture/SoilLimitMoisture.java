package com.gdctjt.backstage.testdetect.businesstable.JGLQ01005a.soillimitmoisture;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.gdctjt.backstage.core.entity.BackEntity;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.SearchField;
import com.gdctjt.core.annotation.TableMetadataAnno;
import com.gdctjt.core.model.BigDecimalSerializer;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Range;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.math.BigDecimal;
import java.util.Date;

/**
 * JGLQ01005a土的界限含水率试验检测表（液塑限联合测定仪法）entity
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_soil_limit_moisture")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@SQLDelete(sql = "update bs_tb_soil_limit_moisture set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_soil_limit_moisture set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "JGLQ01005a", name = "土的界限含水率试验检测记录表(液塑限联合测定仪法)")
public class SoilLimitMoisture extends BackEntity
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
	@Transient
	private String tableCodes;

	@ApiModelProperty(value="检测单位")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测单位'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测单位"})
	private String deptName;

	@ApiModelProperty(value="记录编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"记录编号"})
	private String recordCode;

	@ApiModelProperty(value="任务登记id")
	@Column(columnDefinition = ("varchar(64) COMMENT '任务登记id'"))
	private String taskRegisterId;

	@ApiModelProperty(value="工程名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '工程名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"工程名称"})
	private String projectName;

	@ApiModelProperty(value="工程部位")
	@Column(columnDefinition = ("varchar(255) COMMENT '工程部位'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"工程部位"})
	private String projectPart;

	@ApiModelProperty(value="样品信息")
	@Column(columnDefinition = ("varchar(255) COMMENT '样品信息'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"样品信息"})
	private String sampleInfo;

	@ApiModelProperty(value="盲样编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '盲样编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"盲样编号"})
	private String blindSampleCode;

	@Column(columnDefinition = ("varchar(255) COMMENT '试验日期'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"试验日期"})
	@ApiModelProperty(value="试验日期")
	public String testDate;

	@Column(columnDefinition = ("varchar(255) COMMENT '试验条件'"))
	@ApiModelProperty(value="试验条件")
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"试验条件"})
	public String testCondition;

	@ApiModelProperty(value="检测依据")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测依据'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测依据"}, defaultValue = "JTG 3430-2020")
	private String detectBasis;

	@ApiModelProperty(value="判定依据")
	@Column(columnDefinition = ("varchar(255) COMMENT '判定依据'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"判定依据"})
	private String judgeBasis;

	@ApiModelProperty(value="主要仪器编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '主要仪器编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"主要仪器编号"}, defaultValue = "CB08-001、CB18-002、CF43-001")
	private String equipmentNo;

	@Range(min = 0)
	@ApiModelProperty(value="入土深度(mn)：第一次试验h1_1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验h1_1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h1", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH1First1;

	@ApiModelProperty(value="入土深度(mn)：第一次试验h1_2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验h1_2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h1", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH1First2;

	@ApiModelProperty(value="入土深度(mn)：第一次试验h1_3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验h1_3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h1", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH1First3;

	@ApiModelProperty(value="入土深度(mn)：第一次试验h2_1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验h2_1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h2", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH2First1;

	@ApiModelProperty(value="入土深度(mn)：第一次试验h2_2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验h2_2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h2", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH2First2;

	@ApiModelProperty(value="入土深度(mn)：第一次试验h2_3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验h2_3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h2", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH2First3;

	@ApiModelProperty(value="入土深度(mn)：第一次试验平均值h1_h2_1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验平均值h1_h2_1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度平均值", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepAvgFirst1;

	@ApiModelProperty(value="入土深度(mn)：第一次试验平均值h1_h2_2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验平均值h1_h2_2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度平均值", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepAvgFirst2;

	@ApiModelProperty(value="入土深度(mn)：第一次试验平均值h1_h2_3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第一次试验平均值h1_h2_3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度平均值", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepAvgFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验盒号1")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第一次试验盒号1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第1列"})
	private String boxNumberFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验盒号2")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第一次试验盒号2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第2列"})
	private String boxNumberFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验盒号3")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第一次试验盒号3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第3列"})
	private String boxNumberFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验盒号4")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第一次试验盒号4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第4列"})
	private String boxNumberFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验盒号5")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第一次试验盒号5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第5列"})
	private String boxNumberFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验盒号6")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第一次试验盒号6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第6列"})
	private String boxNumberFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验盒质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualityFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验盒质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualityFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验盒质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualityFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验盒质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualityFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验盒质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualityFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验盒质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualityFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+湿土质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+湿土质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualityFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+湿土质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+湿土质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualityFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+湿土质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+湿土质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualityFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+湿土质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+湿土质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualityFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+湿土质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+湿土质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualityFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+湿土质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+湿土质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualityFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+干土质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+干土质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualityFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+干土质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+干土质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualityFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+干土质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+干土质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualityFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+干土质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+干土质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualityFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+干土质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+干土质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualityFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验盒+干土质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验盒+干土质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualityFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验水份质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验水份质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualityFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验水份质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验水份质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualityFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验水份质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验水份质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水分质量", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualityFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验水份质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验水分质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水分质量", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualityFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验水份质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验水份质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualityFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验水份质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验水份质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualityFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验干土质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验干土质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualityFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验干土质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验干土质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualityFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验干土质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验干土质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualityFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验干土质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验干土质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualityFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验干土质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验干土质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualityFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验干土质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验干土质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualityFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验含水率(%)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含水率(%)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验含水率(%)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含水率(%)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验含水率(%)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含水率(%)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateFirst3;

	@ApiModelProperty(value="含水率(%)：第一次试验含水率(%)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含水率(%)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateFirst4;

	@ApiModelProperty(value="含水率(%)：第一次试验含水率(%)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含水率(%)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateFirst5;

	@ApiModelProperty(value="含水率(%)：第一次试验含水率(%)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含水率(%)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateFirst6;

	@ApiModelProperty(value="含水率(%)：第一次试验平均含水率(%)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验平均含水率(%)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"平均含水率", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateAvgFirst1;

	@ApiModelProperty(value="含水率(%)：第一次试验平均含水率(%)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验含平均水率(%)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"平均含水率", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateAvgFirst2;

	@ApiModelProperty(value="含水率(%)：第一次试验平均含水率(%)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验平均含水率(%)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"平均含水率", "第3列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateAvgFirst3;

	@ApiModelProperty(value="结果处理：第一次试验液限(%)")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验液限(%)'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"液限", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal liquidLimitFirst;

	@ApiModelProperty(value="结果处理：第一次试验塑限(%)")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验塑限(%)'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"塑限", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal plasticLimitFirst;

	@ApiModelProperty(value="结果处理：第一次试验塑性指数(%)")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第一次试验塑性指数(%)'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"塑性指数", "第1列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal plasticIndexLimitFirst;

	@ApiModelProperty(value="入土深度(mn)：第二次试验h1_1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验h1_1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h1", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH1Second1;

	@ApiModelProperty(value="入土深度(mn)：第二次试验h1_2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验h1_2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h1", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH1Second2;

	@ApiModelProperty(value="入土深度(mn)：第二次试验h1_3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验h1_3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h1", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH1Second3;

	@ApiModelProperty(value="入土深度(mn)：第二次试验h2_1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验h2_1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h2", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH2Second1;

	@ApiModelProperty(value="入土深度(mn)：第二次试验h2_2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验h2_2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h2", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH2Second2;

	@ApiModelProperty(value="入土深度(mn)：第二次试验h2_3")
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度h2", "第6列"})
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验h2_3'"))
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepH2Second3;

	@ApiModelProperty(value="入土深度(mn)：第二次试验平均值h1_h2_1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验平均值h1_h2_1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度平均值", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepAvgSecond1;

	@ApiModelProperty(value="入土深度(mn)：第二次试验平均值h1_h2_2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验平均值h1_h2_2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度平均值", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepAvgSecond2;

	@ApiModelProperty(value="入土深度(mn)：第二次试验平均值h1_h2_3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '入土深度(mn)：第二次试验平均值h1_h2_3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"入土深度平均值", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal deepAvgSecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验盒号1")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第二次试验盒号1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第7列"})
	private String boxNumberSecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验盒号2")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第二次试验盒号2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第8列"})
	private String boxNumberSecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验盒号3")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第二次试验盒号3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第9列"})
	private String boxNumberSecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验盒号4")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第二次试验盒号4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第10列"})
	private String boxNumberSecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验盒号5")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第二次试验盒号5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第11列"})
	private String boxNumberSecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验盒号6")
	@Column(columnDefinition = ("varchar(255) COMMENT '含水率(%)：第二次试验盒号6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒号", "第12列"})
	private String boxNumberSecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验盒质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第7列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualitySecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验盒质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第8列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualitySecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验盒质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第9列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualitySecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验盒质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第10列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualitySecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验盒质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第11列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualitySecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验盒质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒质量", "第12列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxQualitySecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+湿土质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+湿土质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第7列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualitySecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+湿土质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+湿土质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第8列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualitySecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+湿土质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+湿土质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第9列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualitySecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+湿土质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+湿土质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第10列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualitySecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+湿土质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+湿土质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第11列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualitySecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+湿土质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+湿土质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+湿土质量", "第12列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxWetSoilQualitySecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+干土质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+干土质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第7列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualitySecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+干土质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+干土质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第8列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualitySecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+干土质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+干土质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第9列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualitySecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+干土质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+干土质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第10列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualitySecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+干土质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+干土质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第11列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualitySecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验盒+干土质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验盒+干土质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"盒+干土质量", "第12列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal boxGrySoilQualitySecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验水份质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验水份质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第7列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualitySecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验水份质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验水份质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第8列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualitySecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验水份质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验水份质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第9列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualitySecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验水份质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验水份质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第10列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualitySecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验水份质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验水份质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第11列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualitySecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验水份质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验水份质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"水份质量", "第12列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterQualitySecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验干土质量(g)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验干土质量(g)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第7列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualitySecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验干土质量(g)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验干土质量(g)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第8列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualitySecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验干土质量(g)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验干土质量(g)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第9列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualitySecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验干土质量(g)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验干土质量(g)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第10列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualitySecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验干土质量(g)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验干土质量(g)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第11列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualitySecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验干土质量(g)6")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验干土质量(g)6'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"干土质量", "第12列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal soilQualitySecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验含水率(%)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含水率(%)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第7列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateSecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验含水率(%)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含水率(%)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第8列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateSecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验含水率(%)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含水率(%)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第9列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateSecond3;

	@ApiModelProperty(value="含水率(%)：第二次试验含水率(%)4")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含水率(%)4'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第10列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateSecond4;

	@ApiModelProperty(value="含水率(%)：第二次试验含水率(%)5")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含水率(%)5'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第11列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateSecond5;

	@ApiModelProperty(value="含水率(%)：第二次试验含水率(%)6")
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"含水率", "第12列"})
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含水率(%)6'"))
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateSecond6;

	@ApiModelProperty(value="含水率(%)：第二次试验平均含水率(%)1")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验平均含水率(%)1'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"平均含水率", "第4列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateAvgSecond1;

	@ApiModelProperty(value="含水率(%)：第二次试验平均含水率(%)2")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验含平均水率(%)2'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"平均含水率", "第5列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateAvgSecond2;

	@ApiModelProperty(value="含水率(%)：第二次试验平均含水率(%)3")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验平均含水率(%)3'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"平均含水率", "第6列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal waterRateAvgSecond3;

	@ApiModelProperty(value="结果处理：第二次试验液限(%)")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验液限(%)'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"液限", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal liquidLimitSecond;

	@ApiModelProperty(value="结果处理：第二次试验塑限(%)")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验塑限(%)'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"塑限", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal plasticLimitSecond;

	@ApiModelProperty(value="结果处理：第二次试验塑性指数(%)")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '含水率(%)：第二次试验塑性指数(%)'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"塑性指数", "第2列"})
	@Range(min = 0)
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal plasticIndexLimitSecond;

	@ApiModelProperty(value="备注")
	@Column(columnDefinition = ("varchar(255) COMMENT '备注'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"备注"})
	private String memo;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '检测日期'"))
	@ApiModelProperty(value="检测日期")
	public Date detectDate;

	@ApiModelProperty(value="检测人姓名")
	@Column(columnDefinition = ("varchar(1000) COMMENT '检测人姓名'"))
	private String detectUserNames;

	@ApiModelProperty(value="检测人ids")
	@Column(columnDefinition = ("varchar(1000) COMMENT '检测人ids'"))
	private String detectUserIds;

	@Transient
	private String type = "SoilLimitMoisture";
}




