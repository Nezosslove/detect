package com.gdctjt.backstage.testdetect.businesstable.culvert.culverttechnicalstatus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
 * 涵洞技术状况试验检测记录表 entity
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_culvert_technical_status")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@SQLDelete(sql = "update bs_tb_culvert_technical_status set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_culvert_technical_status set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "CulvertTechnicalStatus", name = "涵洞技术状况试验检测记录表")
public class CulvertTechnicalStatus extends BackEntity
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

	@ApiModelProperty(value="检测单位")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测单位'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测单位"})
	private String deptName;

	@ApiModelProperty(value="记录编号")
	@Column(columnDefinition = ("varchar(100) COMMENT '记录编号'"))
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

	@ApiModelProperty(value="涵洞名称")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '涵洞名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"涵洞名称"})
	private String culvertName;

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
	public String instrumentCode;

	@ApiModelProperty(value="检查环境")
	@Length(max = 20)
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检查环境"})
	@Column(columnDefinition = ("varchar(20) COMMENT '检查环境'"))
	public String detectInstrument;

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
	private String detectDate;

	@ApiModelProperty(value="涵洞类型")
	@Length(max = 100)
	@Column(columnDefinition = ("varchar(100) COMMENT '涵洞类型'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"涵洞类型"})
	private String culvertType;

	@ApiModelProperty(value="构件编号第1列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第1列"})
	private String componentCodeRow1;

	@ApiModelProperty(value="构件编号第2列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第2列"})
	private String componentCodeRow2;

	@ApiModelProperty(value="构件编号第3列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第3列"})
	private String componentCodeRow3;

	@ApiModelProperty(value="构件编号第4列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第4列"})
	private String componentCodeRow4;

	@ApiModelProperty(value="构件编号第5列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第5列"})
	private String componentCodeRow5;

	@ApiModelProperty(value="构件编号第6列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第6列"})
	private String componentCodeRow6;

	@ApiModelProperty(value="构件编号第7列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第7列"})
	private String componentCodeRow7;

	@ApiModelProperty(value="构件编号第8列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第8列"})
	private String componentCodeRow8;

	@ApiModelProperty(value="构件编号第9列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第9列"})
	private String componentCodeRow9;

	@ApiModelProperty(value="构件编号第10列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第10列"})
	private String componentCodeRow10;

	@ApiModelProperty(value="构件编号第11列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第11列"})
	private String componentCodeRow11;

	@ApiModelProperty(value="构件编号第12列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第12列"})
	private String componentCodeRow12;

	@ApiModelProperty(value="构件编号第13列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第13列"})
	private String componentCodeRow13;

	@ApiModelProperty(value="构件编号第14列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第14列"})
	private String componentCodeRow14;

	@ApiModelProperty(value="构件编号第15列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第15列"})
	private String componentCodeRow15;

	@ApiModelProperty(value="构件编号第16列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第16列"})
	private String componentCodeRow16;

	@ApiModelProperty(value="构件编号第17列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第17列"})
	private String componentCodeRow17;

	@ApiModelProperty(value="构件名称第1列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第1列"})
	private String componentNameRow1;

	@ApiModelProperty(value="构件名称第2列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第2列"})
	private String componentNameRow2;

	@ApiModelProperty(value="构件名称第3列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第3列"})
	private String componentNameRow3;

	@ApiModelProperty(value="构件名称第4列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第4列"})
	private String componentNameRow4;

	@ApiModelProperty(value="构件名称第5列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第5列"})
	private String componentNameRow5;

	@ApiModelProperty(value="构件名称第6列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第6列"})
	private String componentNameRow6;

	@ApiModelProperty(value="构件名称第7列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第7列"})
	private String componentNameRow7;

	@ApiModelProperty(value="构件名称第8列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第8列"})
	private String componentNameRow8;

	@ApiModelProperty(value="构件名称第9列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第9列"})
	private String componentNameRow9;

	@ApiModelProperty(value="构件名称第10列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第10列"})
	private String componentNameRow10;

	@ApiModelProperty(value="构件名称第11列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第11列"})
	private String componentNameRow11;

	@ApiModelProperty(value="构件名称第12列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第12列"})
	private String componentNameRow12;

	@ApiModelProperty(value="构件名称第13列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第13列"})
	private String componentNameRow13;

	@ApiModelProperty(value="构件名称第14列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第14列"})
	private String componentNameRow14;

	@ApiModelProperty(value="构件名称第15列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第15列"})
	private String componentNameRow15;

	@ApiModelProperty(value="构件名称第16列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第16列"})
	private String componentNameRow16;

	@ApiModelProperty(value="构件名称第17列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第17列"})
	private String componentNameRow17;

	@ApiModelProperty(value="位置第1列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第1列"})
	private String positionRow1;

	@ApiModelProperty(value="位置第2列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第2列"})
	private String positionRow2;

	@ApiModelProperty(value="位置第3列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第3列"})
	private String positionRow3;

	@ApiModelProperty(value="位置第4列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第4列"})
	private String positionRow4;

	@ApiModelProperty(value="位置第5列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第5列"})
	private String positionRow5;

	@ApiModelProperty(value="位置第6列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第6列"})
	private String positionRow6;

	@ApiModelProperty(value="位置第7列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第7列"})
	private String positionRow7;

	@ApiModelProperty(value="位置第8列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第8列"})
	private String positionRow8;

	@ApiModelProperty(value="位置第9列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第9列"})
	private String positionRow9;

	@ApiModelProperty(value="位置第10列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第10列"})
	private String positionRow10;

	@ApiModelProperty(value="位置第11列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第11列"})
	private String positionRow11;

	@ApiModelProperty(value="位置第12列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第12列"})
	private String positionRow12;

	@ApiModelProperty(value="位置第13列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第13列"})
	private String positionRow13;

	@ApiModelProperty(value="位置第14列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第14列"})
	private String positionRow14;

	@ApiModelProperty(value="位置第15列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第15列"})
	private String positionRow15;

	@ApiModelProperty(value="位置第16列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第16列"})
	private String positionRow16;

	@ApiModelProperty(value="位置第17列")
	@Length(max = 50)
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第17列"})
	private String positionRow17;

	@ApiModelProperty(value="病害类型第1列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第1列"})
	private String diseaseTypeRow1;

	@ApiModelProperty(value="病害类型第2列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第2列"})
	private String diseaseTypeRow2;

	@ApiModelProperty(value="病害类型第3列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第3列"})
	private String diseaseTypeRow3;

	@ApiModelProperty(value="病害类型第4列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第4列"})
	private String diseaseTypeRow4;

	@ApiModelProperty(value="病害类型第5列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第5列"})
	private String diseaseTypeRow5;

	@ApiModelProperty(value="病害类型第6列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第6列"})
	private String diseaseTypeRow6;

	@ApiModelProperty(value="病害类型第7列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第7列"})
	private String diseaseTypeRow7;

	@ApiModelProperty(value="病害类型第8列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第8列"})
	private String diseaseTypeRow8;

	@ApiModelProperty(value="病害类型第9列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第9列"})
	private String diseaseTypeRow9;

	@ApiModelProperty(value="病害类型第10列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第10列"})
	private String diseaseTypeRow10;

	@ApiModelProperty(value="病害类型第11列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第11列"})
	private String diseaseTypeRow11;

	@ApiModelProperty(value="病害类型第12列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第12列"})
	private String diseaseTypeRow12;

	@ApiModelProperty(value="病害类型第13列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第13列"})
	private String diseaseTypeRow13;

	@ApiModelProperty(value="病害类型第14列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第14列"})
	private String diseaseTypeRow14;

	@ApiModelProperty(value="病害类型第15列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第15列"})
	private String diseaseTypeRow15;

	@ApiModelProperty(value="病害类型第16列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第16列"})
	private String diseaseTypeRow16;

	@ApiModelProperty(value="病害类型第17列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第17列"})
	private String diseaseTypeRow17;

	@ApiModelProperty(value="病害数量第1列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第1列"})
	private BigDecimal diseaseNumRow1;

	@ApiModelProperty(value="病害数量第2列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第2列"})
	private BigDecimal diseaseNumRow2;

	@ApiModelProperty(value="病害数量第3列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第3列"})
	private BigDecimal diseaseNumRow3;

	@ApiModelProperty(value="病害数量第4列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第4列"})
	private BigDecimal diseaseNumRow4;

	@ApiModelProperty(value="病害数量第5列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第5列"})
	private BigDecimal diseaseNumRow5;

	@ApiModelProperty(value="病害数量第6列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第6列"})
	private BigDecimal diseaseNumRow6;

	@ApiModelProperty(value="病害数量第7列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第7列"})
	private BigDecimal diseaseNumRow7;

	@ApiModelProperty(value="病害数量第8列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第8列"})
	private BigDecimal diseaseNumRow8;

	@ApiModelProperty(value="病害数量第9列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第9列"})
	private BigDecimal diseaseNumRow9;

	@ApiModelProperty(value="病害数量第10列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第10列"})
	private BigDecimal diseaseNumRow10;

	@ApiModelProperty(value="病害数量第11列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第11列"})
	private BigDecimal diseaseNumRow11;

	@ApiModelProperty(value="病害数量第12列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第12列"})
	private BigDecimal diseaseNumRow12;

	@ApiModelProperty(value="病害数量第13列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第13列"})
	private BigDecimal diseaseNumRow13;

	@ApiModelProperty(value="病害数量第14列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第14列"})
	private BigDecimal diseaseNumRow14;

	@ApiModelProperty(value="病害数量第15列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第15列"})
	private BigDecimal diseaseNumRow15;

	@ApiModelProperty(value="病害数量第16列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第16列"})
	private BigDecimal diseaseNumRow16;

	@ApiModelProperty(value="病害数量第17列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害数量第17列"})
	private BigDecimal diseaseNumRow17;

	@ApiModelProperty(value="面积第1列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow1;

	@ApiModelProperty(value="面积第2列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow2;

	@ApiModelProperty(value="面积第3列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow3;

	@ApiModelProperty(value="面积第4列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第4列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow4;

	@ApiModelProperty(value="面积第5列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第5列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow5;

	@ApiModelProperty(value="面积第6列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第6列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow6;

	@ApiModelProperty(value="面积第7列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第7列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow7;

	@ApiModelProperty(value="面积第8列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第8列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow8;

	@ApiModelProperty(value="面积第9列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第9列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow9;

	@ApiModelProperty(value="面积第10列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第10列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow10;

	@ApiModelProperty(value="面积第11列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第11列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow11;

	@ApiModelProperty(value="面积第12列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第12列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow12;

	@ApiModelProperty(value="面积第13列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第13列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow13;

	@ApiModelProperty(value="面积第14列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第14列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow14;

	@ApiModelProperty(value="面积第15列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第15列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow15;

	@ApiModelProperty(value="面积第16列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第16列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow16;

	@ApiModelProperty(value="面积第17列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第17列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal areaRow17;

	@ApiModelProperty(value="长度第1列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow1;

	@ApiModelProperty(value="长度第2列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow2;

	@ApiModelProperty(value="长度第3列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow3;

	@ApiModelProperty(value="长度第4列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第4列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow4;

	@ApiModelProperty(value="长度第5列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第5列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow5;

	@ApiModelProperty(value="长度第6列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第6列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow6;

	@ApiModelProperty(value="长度第7列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第7列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow7;

	@ApiModelProperty(value="长度第8列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第8列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow8;

	@ApiModelProperty(value="长度第9列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第9列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow9;

	@ApiModelProperty(value="长度第10列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第10列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow10;

	@ApiModelProperty(value="长度第11列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第11列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow11;

	@ApiModelProperty(value="长度第12列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第12列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow12;

	@ApiModelProperty(value="长度第13列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第13列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow13;

	@ApiModelProperty(value="长度第14列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第14列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow14;

	@ApiModelProperty(value="长度第15列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第15列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow15;

	@ApiModelProperty(value="长度第16列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第16列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow16;

	@ApiModelProperty(value="长度第17列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第17列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal lengthRow17;

	@ApiModelProperty(value="宽度第1列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第1列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow1;

	@ApiModelProperty(value="宽度第2列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第2列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow2;

	@ApiModelProperty(value="宽度第3列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第3列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow3;

	@ApiModelProperty(value="宽度第4列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第4列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow4;

	@ApiModelProperty(value="宽度第5列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第5列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow5;

	@ApiModelProperty(value="宽度第6列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第6列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow6;

	@ApiModelProperty(value="宽度第7列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第7列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow7;

	@ApiModelProperty(value="宽度第8列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第8列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow8;

	@ApiModelProperty(value="宽度第9列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第9列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow9;

	@ApiModelProperty(value="宽度第10列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第10列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow10;

	@ApiModelProperty(value="宽度第11列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第11列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow11;

	@ApiModelProperty(value="宽度第12列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第12列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow12;

	@ApiModelProperty(value="宽度第13列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第13列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow13;

	@ApiModelProperty(value="宽度第14列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第14列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow14;

	@ApiModelProperty(value="宽度第15列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第15列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow15;

	@ApiModelProperty(value="宽度第16列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第16列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow16;

	@ApiModelProperty(value="宽度第17列")
	@Range(min = 0)
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第17列"})
	@JsonSerialize(using = BigDecimalSerializer.class)
	private BigDecimal widthRow17;

	@ApiModelProperty(value="照片编号第1列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第1列"})
	private String photoCodeRow1;

	@ApiModelProperty(value="照片编号第2列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第2列"})
	private String photoCodeRow2;

	@ApiModelProperty(value="照片编号第3列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第3列"})
	private String photoCodeRow3;

	@ApiModelProperty(value="照片编号第4列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第4列"})
	private String photoCodeRow4;

	@ApiModelProperty(value="照片编号第5列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第5列"})
	private String photoCodeRow5;

	@ApiModelProperty(value="照片编号第6列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第6列"})
	private String photoCodeRow6;

	@ApiModelProperty(value="照片编号第7列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第7列"})
	private String photoCodeRow7;

	@ApiModelProperty(value="照片编号第8列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第8列"})
	private String photoCodeRow8;

	@ApiModelProperty(value="照片编号第9列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第9列"})
	private String photoCodeRow9;

	@ApiModelProperty(value="照片编号第10列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第10列"})
	private String photoCodeRow10;

	@ApiModelProperty(value="照片编号第11列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第11列"})
	private String photoCodeRow11;

	@ApiModelProperty(value="照片编号第12列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第12列"})
	private String photoCodeRow12;

	@ApiModelProperty(value="照片编号第13列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第13列"})
	private String photoCodeRow13;

	@ApiModelProperty(value="照片编号第14列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第14列"})
	private String photoCodeRow14;

	@ApiModelProperty(value="照片编号第15列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第15列"})
	private String photoCodeRow15;

	@ApiModelProperty(value="照片编号第16列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第16列"})
	private String photoCodeRow16;

	@ApiModelProperty(value="照片编号第17列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第17列"})
	private String photoCodeRow17;

	@ApiModelProperty(value="图片编号第1列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第1列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第1列"})
	private String imgCodeRow1;

	@ApiModelProperty(value="图片编号第2列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第2列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第2列"})
	private String imgCodeRow2;

	@ApiModelProperty(value="图片编号第3列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第3列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第3列"})
	private String imgCodeRow3;

	@ApiModelProperty(value="图片编号第4列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第4列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第4列"})
	private String imgCodeRow4;

	@ApiModelProperty(value="图片编号第5列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第5列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第5列"})
	private String imgCodeRow5;

	@ApiModelProperty(value="图片编号第6列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第6列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第6列"})
	private String imgCodeRow6;

	@ApiModelProperty(value="图片编号第7列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第7列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第7列"})
	private String imgCodeRow7;

	@ApiModelProperty(value="图片编号第8列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第8列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第8列"})
	private String imgCodeRow8;

	@ApiModelProperty(value="图片编号第9列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第9列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第9列"})
	private String imgCodeRow9;

	@ApiModelProperty(value="图片编号第10列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第10列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第10列"})
	private String imgCodeRow10;

	@ApiModelProperty(value="图片编号第11列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第11列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第11列"})
	private String imgCodeRow11;

	@ApiModelProperty(value="图片编号第12列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第12列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第12列"})
	private String imgCodeRow12;

	@ApiModelProperty(value="图片编号第13列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第13列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第13列"})
	private String imgCodeRow13;

	@ApiModelProperty(value="图片编号第14列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第14列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第14列"})
	private String imgCodeRow14;

	@ApiModelProperty(value="图片编号第15列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第15列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第15列"})
	private String imgCodeRow15;

	@ApiModelProperty(value="图片编号第16列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第16列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第16列"})
	private String imgCodeRow16;

	@ApiModelProperty(value="图片编号第17列")
	@Length(max = 20)
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第17列'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第17列"})
	private String imgCodeRow17;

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
}




