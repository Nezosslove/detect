package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.annotation.JsonInclude;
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
import org.hibernate.validator.constraints.Range;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.math.BigDecimal;
import java.util.Date;

/**
 * JGLP05017桥梁技术状况试验检测记录表entity
 * @author qianxinghui
 * @date 2022/6/14 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_bridge_technical_condition")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_tb_bridge_technical_condition set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_bridge_technical_condition set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "JGLP05017_BridgeTechnicalCondition", name = "桥梁技术状况试验检测记录表")
public class BridgeTechnicalCondition extends BackEntity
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

	@ApiModelProperty(value="检测单位")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测单位'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测单位"})
	private String deptName;

	@ApiModelProperty(value="表编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '表编号'"))
	private String tableCodes;

	@ApiModelProperty(value="记录编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"记录编号"})
	private String recordCode;

	@ApiModelProperty(value="桥梁名称")
	@Column(columnDefinition = ("varchar(50) COMMENT '桥梁名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"桥梁名称"})
	private String bridgeName;

	@ApiModelProperty(value="路线名称")
	@Column(columnDefinition = ("varchar(50) COMMENT '路线名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"路线名称"})
	private String routeName;

	@ApiModelProperty(value="委托/任务编号")
	@Column(columnDefinition = ("varchar(50) COMMENT '委托/任务编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"委托/任务编号"})
	private String taskNumber;

	@ApiModelProperty(value="仪器名称及编号")
	@Column(columnDefinition = ("varchar(100) COMMENT '仪器名称及编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"仪器名称及编号"})
	private String instrumentName;

	@ApiModelProperty(value="检测环境")
	@Column(columnDefinition = ("varchar(50) COMMENT '检测环境'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测环境"})
	private String detectEnvironment;

	@ApiModelProperty(value="检测依据")
	@Column(columnDefinition = ("varchar(100) COMMENT '检测依据'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测依据"})
	private String detectBasis;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '检测日期'"))
	@ApiModelProperty(value="检测日期")
	public Date detectDate;


	@ApiModelProperty(value="构件名称第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第1行"})
	private String componentName1;

	@ApiModelProperty(value="构件名称第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第2行"})
	private String componentName2;

	@ApiModelProperty(value="构件名称第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第3行"})
	private String componentName3;

	@ApiModelProperty(value="构件名称第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第4行"})
	private String componentName4;

	@ApiModelProperty(value="构件名称第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第5行"})
	private String componentName5;

	@ApiModelProperty(value="构件名称第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第6行"})
	private String componentName6;

	@ApiModelProperty(value="构件名称第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第7行"})
	private String componentName7;

	@ApiModelProperty(value="构件名称第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第8行"})
	private String componentName8;

	@ApiModelProperty(value="构件名称第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第9行"})
	private String componentName9;

	@ApiModelProperty(value="构件名称第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第10行"})
	private String componentName10;

	@ApiModelProperty(value="构件名称第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第11行"})
	private String componentName11;

	@ApiModelProperty(value="构件名称第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第12行"})
	private String componentName12;

	@ApiModelProperty(value="构件名称第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第13行"})
	private String componentName13;

	@ApiModelProperty(value="构件名称第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第14行"})
	private String componentName14;

	@ApiModelProperty(value="构件名称第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第15行"})
	private String componentName15;

	@ApiModelProperty(value="构件名称第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件名称第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称第16行"})
	private String componentName16;

	@ApiModelProperty(value="构件编号第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第1行"})
	private String componentNo1;

	@ApiModelProperty(value="构件编号第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第2行"})
	private String componentNo2;

	@ApiModelProperty(value="构件编号第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第3行"})
	private String componentNo3;

	@ApiModelProperty(value="构件编号第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第4行"})
	private String componentNo4;

	@ApiModelProperty(value="构件编号第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第5行"})
	private String componentNo5;

	@ApiModelProperty(value="构件编号第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第6行"})
	private String componentNo6;

	@ApiModelProperty(value="构件编号第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第7行"})
	private String componentNo7;

	@ApiModelProperty(value="构件编号第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第8行"})
	private String componentNo8;

	@ApiModelProperty(value="构件编号第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第9行"})
	private String componentNo9;

	@ApiModelProperty(value="构件编号第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第10行"})
	private String componentNo10;

	@ApiModelProperty(value="构件编号第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第11行"})
	private String componentNo11;

	@ApiModelProperty(value="构件编号第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第12行"})
	private String componentNo12;

	@ApiModelProperty(value="构件编号第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第13行"})
	private String componentNo13;

	@ApiModelProperty(value="构件编号第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第14行"})
	private String componentNo14;

	@ApiModelProperty(value="构件编号第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第15行"})
	private String componentNo15;

	@ApiModelProperty(value="构件编号第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '构件编号第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号第16行"})
	private String componentNo16;

	@ApiModelProperty(value="病害类型第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第1行"})
	private String diseaseType1;

	@ApiModelProperty(value="病害类型第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第2行"})
	private String diseaseType2;

	@ApiModelProperty(value="病害类型第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第3行"})
	private String diseaseType3;

	@ApiModelProperty(value="病害类型第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第4行"})
	private String diseaseType4;

	@ApiModelProperty(value="病害类型第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第5行"})
	private String diseaseType5;

	@ApiModelProperty(value="病害类型第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第6行"})
	private String diseaseType6;

	@ApiModelProperty(value="病害类型第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第7行"})
	private String diseaseType7;

	@ApiModelProperty(value="病害类型第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第8行"})
	private String diseaseType8;

	@ApiModelProperty(value="病害类型第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第9行"})
	private String diseaseType9;

	@ApiModelProperty(value="病害类型第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第10行"})
	private String diseaseType10;

	@ApiModelProperty(value="病害类型第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第11行"})
	private String diseaseType11;

	@ApiModelProperty(value="病害类型第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第12行"})
	private String diseaseType12;

	@ApiModelProperty(value="病害类型第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第13行"})
	private String diseaseType13;

	@ApiModelProperty(value="病害类型第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第14行"})
	private String diseaseType14;

	@ApiModelProperty(value="病害类型第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第15行"})
	private String diseaseType15;

	@ApiModelProperty(value="病害类型第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '病害类型第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型第16行"})
	private String diseaseType16;

	@ApiModelProperty(value="位置第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第1行"})
	private String position1;

	@ApiModelProperty(value="位置第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第2行"})
	private String position2;

	@ApiModelProperty(value="位置第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第3行"})
	private String position3;

	@ApiModelProperty(value="位置第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第4行"})
	private String position4;

	@ApiModelProperty(value="位置第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第5行"})
	private String position5;

	@ApiModelProperty(value="位置第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第6行"})
	private String position6;

	@ApiModelProperty(value="位置第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第7行"})
	private String position7;

	@ApiModelProperty(value="位置第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第8行"})
	private String position8;

	@ApiModelProperty(value="位置第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第9行"})
	private String position9;

	@ApiModelProperty(value="位置第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第10行"})
	private String position10;

	@ApiModelProperty(value="位置第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第11行"})
	private String position11;

	@ApiModelProperty(value="位置第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第12行"})
	private String position12;

	@ApiModelProperty(value="位置第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第13行"})
	private String position13;

	@ApiModelProperty(value="位置第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第14行"})
	private String position14;

	@ApiModelProperty(value="位置第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第15行"})
	private String position15;

	@ApiModelProperty(value="位置第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '位置第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"位置第16行"})
	private String position16;

	@Range(min = 0)
	@ApiModelProperty(value="面积第1行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第1行"})
	private BigDecimal area1;

	@Range(min = 0)
	@ApiModelProperty(value="面积第2行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第2行"})
	private BigDecimal area2;

	@Range(min = 0)
	@ApiModelProperty(value="面积第3行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第3行"})
	private BigDecimal area3;

	@Range(min = 0)
	@ApiModelProperty(value="面积第4行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第4行"})
	private BigDecimal area4;

	@Range(min = 0)
	@ApiModelProperty(value="面积第5行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第5行"})
	private BigDecimal area5;

	@Range(min = 0)
	@ApiModelProperty(value="面积第6行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第6行"})
	private BigDecimal area6;

	@Range(min = 0)
	@ApiModelProperty(value="面积第7行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第7行"})
	private BigDecimal area7;

	@Range(min = 0)
	@ApiModelProperty(value="面积第8行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第8行"})
	private BigDecimal area8;

	@Range(min = 0)
	@ApiModelProperty(value="面积第9行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第9行"})
	private BigDecimal area9;

	@Range(min = 0)
	@ApiModelProperty(value="面积第10行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第10行"})
	private BigDecimal area10;

	@Range(min = 0)
	@ApiModelProperty(value="面积第11行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第11行"})
	private BigDecimal area11;

	@Range(min = 0)
	@ApiModelProperty(value="面积第12行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第12行"})
	private BigDecimal area12;

	@Range(min = 0)
	@ApiModelProperty(value="面积第13行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第13行"})
	private BigDecimal area13;

	@Range(min = 0)
	@ApiModelProperty(value="面积第14行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第14行"})
	private BigDecimal area14;

	@Range(min = 0)
	@ApiModelProperty(value="面积第15行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第15行"})
	private BigDecimal area15;

	@Range(min = 0)
	@ApiModelProperty(value="面积第16行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '面积第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"面积第16行"})
	private BigDecimal area16;

	@Range(min = 0)
	@ApiModelProperty(value="长度第1行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第1行"})
	private BigDecimal length1;

	@Range(min = 0)
	@ApiModelProperty(value="长度第2行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第2行"})
	private BigDecimal length2;

	@Range(min = 0)
	@ApiModelProperty(value="长度第3行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第3行"})
	private BigDecimal length3;

	@Range(min = 0)
	@ApiModelProperty(value="长度第4行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第4行"})
	private BigDecimal length4;

	@Range(min = 0)
	@ApiModelProperty(value="长度第5行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第5行"})
	private BigDecimal length5;

	@Range(min = 0)
	@ApiModelProperty(value="长度第6行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第6行"})
	private BigDecimal length6;

	@Range(min = 0)
	@ApiModelProperty(value="长度第7行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第7行"})
	private BigDecimal length7;

	@Range(min = 0)
	@ApiModelProperty(value="长度第8行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第8行"})
	private BigDecimal length8;

	@Range(min = 0)
	@ApiModelProperty(value="长度第9行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第9行"})
	private BigDecimal length9;

	@Range(min = 0)
	@ApiModelProperty(value="长度第10行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第10行"})
	private BigDecimal length10;

	@Range(min = 0)
	@ApiModelProperty(value="长度第11行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第11行"})
	private BigDecimal length11;

	@Range(min = 0)
	@ApiModelProperty(value="长度第12行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第12行"})
	private BigDecimal length12;

	@Range(min = 0)
	@ApiModelProperty(value="长度第13行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第13行"})
	private BigDecimal length13;

	@Range(min = 0)
	@ApiModelProperty(value="长度第14行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第14行"})
	private BigDecimal length14;

	@Range(min = 0)
	@ApiModelProperty(value="长度第15行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第15行"})
	private BigDecimal length15;

	@Range(min = 0)
	@ApiModelProperty(value="长度第16行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '长度第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"长度第16行"})
	private BigDecimal length16;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第1行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第1行"})
	private BigDecimal width1;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第2行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第2行"})
	private BigDecimal width2;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第3行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第3行"})
	private BigDecimal width3;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第4行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第4行"})
	private BigDecimal width4;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第5行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第5行"})
	private BigDecimal width5;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第6行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第6行"})
	private BigDecimal width6;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第7行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第7行"})
	private BigDecimal width7;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第8行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第8行"})
	private BigDecimal width8;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第9行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第9行"})
	private BigDecimal width9;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第100行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第10行"})
	private BigDecimal width10;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第11行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第11行"})
	private BigDecimal width11;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第12行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第12行"})
	private BigDecimal width12;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第13行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第13行"})
	private BigDecimal width13;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第14行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第14行"})
	private BigDecimal width14;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第15行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第15行"})
	private BigDecimal width15;

	@Range(min = 0)
	@ApiModelProperty(value="宽度第16行")
	@Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"宽度第16行"})
	private BigDecimal width16;

	@ApiModelProperty(value="照片编号第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第1行"})
	private String photoNo1;

	@ApiModelProperty(value="照片编号第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第2行"})
	private String photoNo2;

	@ApiModelProperty(value="照片编号第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第3行"})
	private String photoNo3;

	@ApiModelProperty(value="照片编号第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第4行"})
	private String photoNo4;

	@ApiModelProperty(value="照片编号第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第5行"})
	private String photoNo5;

	@ApiModelProperty(value="照片编号第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第6行"})
	private String photoNo6;

	@ApiModelProperty(value="照片编号第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第7行"})
	private String photoNo7;

	@ApiModelProperty(value="照片编号第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第8行"})
	private String photoNo8;

	@ApiModelProperty(value="照片编号第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第9行"})
	private String photoNo9;

	@ApiModelProperty(value="照片编号第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第10行"})
	private String photoNo10;

	@ApiModelProperty(value="照片编号第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第11行"})
	private String photoNo11;

	@ApiModelProperty(value="照片编号第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第12行"})
	private String photoNo12;

	@ApiModelProperty(value="照片编号第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第13行"})
	private String photoNo13;

	@ApiModelProperty(value="照片编号第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第14行"})
	private String photoNo14;

	@ApiModelProperty(value="照片编号第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第15行"})
	private String photoNo15;

	@ApiModelProperty(value="照片编号第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片编号第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片编号第16行"})
	private String photoNo16;

	@ApiModelProperty(value="照片附件第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第1行"})
	private String photoSessionId1;

	@ApiModelProperty(value="照片附件第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第2行"})
	private String photoSessionId2;

	@ApiModelProperty(value="照片附件第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第3行"})
	private String photoSessionId3;

	@ApiModelProperty(value="照片附件第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第4行"})
	private String photoSessionId4;

	@ApiModelProperty(value="照片附件第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第5行"})
	private String photoSessionId5;

	@ApiModelProperty(value="照片附件第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第6行"})
	private String photoSessionId6;

	@ApiModelProperty(value="照片附件第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第7行"})
	private String photoSessionId7;

	@ApiModelProperty(value="照片附件第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第8行"})
	private String photoSessionId8;

	@ApiModelProperty(value="照片附件第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第9行"})
	private String photoSessionId9;

	@ApiModelProperty(value="照片附件第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第10行"})
	private String photoSessionId10;

	@ApiModelProperty(value="照片附件第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第11行"})
	private String photoSessionId11;

	@ApiModelProperty(value="照片附件第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第12行"})
	private String photoSessionId12;

	@ApiModelProperty(value="照片附件第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第13行"})
	private String photoSessionId13;

	@ApiModelProperty(value="照片附件第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第14行"})
	private String photoSessionId14;

	@ApiModelProperty(value="照片附件第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第15行"})
	private String photoSessionId15;

	@ApiModelProperty(value="照片附件第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '照片附件第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片附件第16行"})
	private String photoSessionId16;

	@ApiModelProperty(value="图片编号第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第1行"})
	private String pictureNo1;

	@ApiModelProperty(value="图片编号第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第2行"})
	private String pictureNo2;

	@ApiModelProperty(value="图片编号第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第3行"})
	private String pictureNo3;

	@ApiModelProperty(value="图片编号第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第4行"})
	private String pictureNo4;

	@ApiModelProperty(value="图片编号第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第5行"})
	private String pictureNo5;

	@ApiModelProperty(value="图片编号第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第6行"})
	private String pictureNo6;

	@ApiModelProperty(value="图片编号第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第7行"})
	private String pictureNo7;

	@ApiModelProperty(value="图片编号第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第8行"})
	private String pictureNo8;

	@ApiModelProperty(value="图片编号第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第9行"})
	private String pictureNo9;

	@ApiModelProperty(value="图片编号第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第10行"})
	private String pictureNo10;

	@ApiModelProperty(value="图片编号第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第11行"})
	private String pictureNo11;

	@ApiModelProperty(value="图片编号第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第12行"})
	private String pictureNo12;

	@ApiModelProperty(value="图片编号第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第13行"})
	private String pictureNo13;

	@ApiModelProperty(value="图片编号第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第14行"})
	private String pictureNo14;

	@ApiModelProperty(value="图片编号第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第15行"})
	private String pictureNo15;

	@ApiModelProperty(value="图片编号第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片编号第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号第16行"})
	private String pictureNo16;

	@ApiModelProperty(value="图片附件第1行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第1行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第1行"})
	private String pictureSessionId1;

	@ApiModelProperty(value="图片附件第2行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第2行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第2行"})
	private String pictureSessionId2;

	@ApiModelProperty(value="图片附件第3行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第3行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第3行"})
	private String pictureSessionId3;

	@ApiModelProperty(value="图片附件第4行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第4行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第4行"})
	private String pictureSessionId4;

	@ApiModelProperty(value="图片附件第5行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第5行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第5行"})
	private String pictureSessionId5;

	@ApiModelProperty(value="图片附件第6行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第6行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第6行"})
	private String pictureSessionId6;

	@ApiModelProperty(value="图片附件第7行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第7行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第7行"})
	private String pictureSessionId7;

	@ApiModelProperty(value="图片附件第8行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第8行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第8行"})
	private String pictureSessionId8;

	@ApiModelProperty(value="图片附件第9行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第9行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第9行"})
	private String pictureSessionId9;

	@ApiModelProperty(value="图片附件第10行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第10行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第10行"})
	private String pictureSessionId10;

	@ApiModelProperty(value="图片附件第11行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第11行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第11行"})
	private String pictureSessionId11;

	@ApiModelProperty(value="图片附件第12行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第12行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第12行"})
	private String pictureSessionId12;

	@ApiModelProperty(value="图片附件第13行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第13行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第13行"})
	private String pictureSessionId13;

	@ApiModelProperty(value="图片附件第14行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第14行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第14行"})
	private String pictureSessionId14;

	@ApiModelProperty(value="图片附件第15行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第15行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第15行"})
	private String pictureSessionId15;

	@ApiModelProperty(value="图片附件第16行")
	@Column(columnDefinition = ("varchar(50) COMMENT '图片附件第16行'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件第16行"})
	private String pictureSessionId16;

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
	private String type = "BridgeTechnicalCondition";
}




