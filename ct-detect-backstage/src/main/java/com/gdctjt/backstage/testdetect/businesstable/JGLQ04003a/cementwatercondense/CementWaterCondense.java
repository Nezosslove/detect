package com.gdctjt.backstage.testdetect.businesstable.JGLQ04003a.cementwatercondense;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.gdctjt.backstage.core.entity.BackEntity;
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
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.math.BigDecimal;
import java.util.Date;

/**
 * JGLQ04003a JGLQ04003b JGLQ04004水泥标准稠度用水量、凝结时间试验检测记录表 entity
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_cement_water_condense")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@SQLDelete(sql = "update bs_tb_cement_water_condense set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_cement_water_condense set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "JGLQ01005a_CementWaterCondense", name = "水泥标准稠度用水量、凝结时间试验检测记录表")
public class CementWaterCondense extends BackEntity
{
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
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"任务登记id"})
	private String taskRegisterId;

	@Transient
	@SearchField(mappingField = "taskRegisterId", tableName = "TaskRegister", searchField = "projectName" , serviceName = "ct-detect-backstage")
	@ApiModelProperty(value="工程名称")
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"工程名称"})
	private String projectName;

	@ApiModelProperty(value="工程部位")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(255) COMMENT '工程部位'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"工程部位"})
	private String projectPart;

	@ApiModelProperty(value="样品信息")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(255) COMMENT '样品信息'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"样品信息"})
	private String sampleInfo;

	@ApiModelProperty(value="盲样编号")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(255) COMMENT '盲样编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"盲样编号"})
	private String blindSampleCode;

	@ApiModelProperty(value="试验日期")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(255) COMMENT '试验日期'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"试验日期"})
	public String testDate;

	@ApiModelProperty(value="试验条件温度")
	@Length(max = 50)
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"试验条件温度"})
	@Column(columnDefinition = ("varchar(64) COMMENT '试验条件温度'"))
	public String testConditionTemperature;

	@ApiModelProperty(value="试验条件湿度")
	@Length(max = 50)
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"试验条件湿度"})
	@Column(columnDefinition = ("varchar(64) COMMENT '试验条件湿度'"))
	public String testConditionHumidity;

	@ApiModelProperty(value="检测依据")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测依据'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测依据"})
	private String detectBasis = "GB/T 1346-2011";

	@ApiModelProperty(value="判定依据")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(255) COMMENT '判定依据'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"判定依据"})
	private String judgeBasis;

	@ApiModelProperty(value="主要仪器设备名称编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '主要仪器设备名称编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"主要仪器设备名称编号"})
	private String equipmentNo = "CG02-002;CG18-001;CG18-002;CG12-001;CF42-001;CD30-002";

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-加水量1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-加水量第1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>加水量（g）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeAddWater1;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-加水量2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-加水量第2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>加水量（g）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeAddWater2;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-加水量3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-加水量第3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>加水量（g）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeAddWater3;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-试杆下沉距底板深度1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-试杆下沉距底板深度1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>试杆下沉距底板深度(mm）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeDepth1;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-试杆下沉距底板深度2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-试杆下沉距底板深度2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>试杆下沉距底板深度(mm）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeDepth2;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-试杆下沉距底板深度3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-试杆下沉距底板深度3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>试杆下沉距底板深度(mm）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeDepth3;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-标准稠度用水量1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-标准稠度用水量1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>标准稠度用水量（%）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeUseWater1;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-标准稠度用水量2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-标准稠度用水量2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>标准稠度用水量（%）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeUseWater2;

	@Range(min = 0)
	@ApiModelProperty(value="标准法-调整水量法-标准稠度用水量3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '标准法-调整水量法-标准稠度用水量3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"标准法>调整水量法>标准稠度用水量（%）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal standardChangeUseWater3;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-不变水量法-加水量1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-不变水量法-加水量1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>不变水量法>加水量（g）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceFixAddWater1;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-不变水量法-试锥下沉深度1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-不变水量法-试锥下沉深度1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>不变水量法>试锥下沉深度（mm）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceFixDepth1;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-不变水量法-标准稠度用水量1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-不变水量法-标准稠度用水量1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>不变水量法>标准稠度用水量（%）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceFixUserWater1;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-加水量1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-加水量第1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>加水量（g）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeAddWater1;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-加水量2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-加水量第2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>加水量（g）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeAddWater2;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-加水量3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-加水量第3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>加水量（g）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeAddWater3;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-试锥下沉深度1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-试锥下沉深度1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>试锥下沉深度(mm）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeDepth1;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-试锥下沉深度2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-试锥下沉深度2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>试锥下沉深度(mm）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeDepth2;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-试锥下沉深度3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-试锥下沉深度3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>试锥下沉深度(mm）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeDepth3;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-标准稠度用水量1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-标准稠度用水量1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>标准稠度用水量（%）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeUseWater1;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-标准稠度用水量2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-标准稠度用水量2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>标准稠度用水量（%）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeUseWater2;

	@Range(min = 0)
	@ApiModelProperty(value="代用法-调整水量法-标准稠度用水量3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '代用法-调整水量法-标准稠度用水量3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"代用法>调整水量法>标准稠度用水量（%）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal replaceChangeUseWater3;

	@ApiModelProperty(value="开始加水时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm")
	@Column(columnDefinition = ("datetime COMMENT '开始加水时间'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"开始加水时间"})
	private Date addWaterDate;

	@ApiModelProperty(value="凝结时间（hh:min）第1列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate1;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第1列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第1列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth1;

	@ApiModelProperty(value="凝结时间（hh:min）第2列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate2;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第2列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第2列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth2;

	@ApiModelProperty(value="凝结时间（hh:min）第3列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate3;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第3列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第3列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth3;

	@ApiModelProperty(value="凝结时间（hh:min）第4列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第4列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第4列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate4;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第4列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第4列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第4列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth4;

	@ApiModelProperty(value="凝结时间（hh:min）第5列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第5列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第5列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate5;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第5列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第5列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第5列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth5;

	@ApiModelProperty(value="凝结时间（hh:min）第6列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第6列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第6列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate6;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第6列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第6列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第6列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth6;

	@ApiModelProperty(value="凝结时间（hh:min）第7列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第7列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第7列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate7;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第7列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第7列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第7列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth7;

	@ApiModelProperty(value="凝结时间（hh:min）第8列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第8列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第8列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate8;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第8列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第8列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第8列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth8;

	@ApiModelProperty(value="凝结时间（hh:min）第9列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第9列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第9列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate9;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第9列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第9列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第9列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth9;

	@ApiModelProperty(value="凝结时间（hh:min）第10列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第10列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第10列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate10;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第10列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第10列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第10列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth10;

	@ApiModelProperty(value="凝结时间（hh:min）第11列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第11列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第11列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate11;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第11列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第11列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第11列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth11;

	@ApiModelProperty(value="凝结时间（hh:min）第12列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第12列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第12列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate12;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第12列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第12列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第12列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth12;

	@ApiModelProperty(value="凝结时间（hh:min）第13列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第13列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第13列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate13;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第13列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第13列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第13列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth13;

	@ApiModelProperty(value="凝结时间（hh:min）第14列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第14列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第14列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate14;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第14列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第14列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第14列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth14;

	@ApiModelProperty(value="凝结时间（hh:min）第15列")
	@Column(columnDefinition = ("varchar(50) COMMENT '凝结时间第15列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"凝结时间(hh:min)", "第15列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private String condenseDate15;

	@Range(min = 0)
	@ApiModelProperty(value="初凝：下沉距底板深度；终凝：下沉深度（mm）第15列")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '初凝：下沉距底板深度；终凝：下沉深度（mm）第15列'"))
	@FieldMetadataAnno(keys = {"字段名称","单元格位置"}, values = {"初凝：下沉距底板深度；终凝：下沉深度（mm）", "第15列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal condenseSinkDepth15;

	@ApiModelProperty(value="初凝时间")
	@Column(columnDefinition = ("varchar(50) COMMENT '初凝时间'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"凝结时间(min)"})
	private String startCondenseDate;

	@ApiModelProperty(value="终凝时间")
	@Column(columnDefinition = ("varchar(50) COMMENT '终凝时间'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"终凝时间(min)"})
	private String endCondenseDate;

	@ApiModelProperty(value="记录日期")
	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '记录日期'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"日期"})
	private Date recordDate;

	@ApiModelProperty(value="检测人姓名")
	@Column(columnDefinition = ("varchar(1000) COMMENT '检测人姓名'"))
	private String detectUserNames;

	@ApiModelProperty(value="检测人ids")
	@Column(columnDefinition = ("varchar(1000) COMMENT '检测人ids'"))
	private String detectUserIds;
}




