package com.gdctjt.backstage.testdetect.businesstable.JGLP02005c.bridgetechnicalconditionschedule;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
import java.util.Date;

/**
 * JGLP02005c桥梁技术状况试验检测记录表entity
 * @author qianxinghui
 * @date 2022/6/14 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_bridge_technical_condition_schedule")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@SQLDelete(sql = "update bs_tb_bridge_technical_condition_schedule set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_bridge_technical_condition_schedule set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "JGLP02005c_BridgeTechnicalConditionSchedule", name = "桥梁技术状况试验检测记录表")
public class BridgeTechnicalConditionSchedule extends BackEntity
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
	@Column(columnDefinition = ("varchar(255) COMMENT '桥梁名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"桥梁名称"})
	private String bridgeName;

	@ApiModelProperty(value="路线名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '路线名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"路线名称"})
	private String routeName;

	@ApiModelProperty(value="照片/图编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '照片/图编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"照片/图编号"})
	private String photographNo;

	@ApiModelProperty(value="部件名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '部件名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"部件名称"})
	private String partName;

	@ApiModelProperty(value="检测环境")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测环境'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"检测环境"})
	private String detectEnvironment;

	@ApiModelProperty(value="构件名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '构件名称'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称"})
	private String componentName;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '检测日期'"))
	@ApiModelProperty(value="检测日期")
	private Date detectDate;

	@ApiModelProperty(value="示意图1")
	@Column(columnDefinition = ("varchar(255) COMMENT '示意图1'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"示意图1"})
	private String attachmentId1;

	@ApiModelProperty(value="示意图2")
	@Column(columnDefinition = ("varchar(255) COMMENT '示意图2'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"示意图2"})
	private String attachmentId2;

	@ApiModelProperty(value="示意图3")
	@Column(columnDefinition = ("varchar(255) COMMENT '示意图3'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"示意图3"})
	private String attachmentId3;

	@ApiModelProperty(value="示意图4")
	@Column(columnDefinition = ("varchar(255) COMMENT '示意图4'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"示意图4"})
	private String attachmentId4;

	@ApiModelProperty(value="构件编号1")
	@Column(columnDefinition = ("varchar(255) COMMENT '构件编号1'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号1"})
	private String componentNo1;

	@ApiModelProperty(value="构件编号2")
	@Column(columnDefinition = ("varchar(255) COMMENT '构件编号2'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号2"})
	private String componentNo2;

	@ApiModelProperty(value="构件编号3")
	@Column(columnDefinition = ("varchar(255) COMMENT '构件编号3'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号3"})
	private String componentNo3;

	@ApiModelProperty(value="构件编号4")
	@Column(columnDefinition = ("varchar(255) COMMENT '构件编号4'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"构件编号4"})
	private String componentNo4;

	@ApiModelProperty(value="病害类型1")
	@Column(columnDefinition = ("varchar(255) COMMENT '病害类型1'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型1"})
	private String diseaseType1;

	@ApiModelProperty(value="病害类型2")
	@Column(columnDefinition = ("varchar(255) COMMENT '病害类型2'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型2"})
	private String diseaseType2;

	@ApiModelProperty(value="病害类型3")
	@Column(columnDefinition = ("varchar(255) COMMENT '病害类型3'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型3"})
	private String diseaseType3;

	@ApiModelProperty(value="病害类型4")
	@Column(columnDefinition = ("varchar(255) COMMENT '病害类型4'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害类型4"})
	private String diseaseType4;

	@ApiModelProperty(value="图片编号1")
	@Column(columnDefinition = ("varchar(255) COMMENT '图片编号1'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号1"})
	private String pictureNumber1;

	@ApiModelProperty(value="图片编号2")
	@Column(columnDefinition = ("varchar(255) COMMENT '图片编号2'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号2"})
	private String pictureNumber2;

	@ApiModelProperty(value="图片编号3")
	@Column(columnDefinition = ("varchar(255) COMMENT '图片编号3'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号3"})
	private String pictureNumber3;

	@ApiModelProperty(value="图片编号4")
	@Column(columnDefinition = ("varchar(255) COMMENT '图片编号4'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号4"})
	private String pictureNumber4;

	@ApiModelProperty(value="病害记录页码1")
	@Column(columnDefinition = ("text COMMENT '病害记录页码1'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害记录页码1"})
	private String diseasePage1;

	@ApiModelProperty(value="病害记录页码2")
	@Column(columnDefinition = ("text COMMENT '病害记录页码2'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害记录页码2"})
	private String diseasePage2;

	@ApiModelProperty(value="病害记录页码3")
	@Column(columnDefinition = ("text COMMENT '病害记录页码3'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害记录页码3"})
	private String diseasePage3;

	@ApiModelProperty(value="病害记录页码4")
	@Column(columnDefinition = ("text COMMENT '病害记录页码4'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"病害记录页码4"})
	private String diseasePage4;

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
	private String type = "BridgeTechnicalConditionSchedule";
}




