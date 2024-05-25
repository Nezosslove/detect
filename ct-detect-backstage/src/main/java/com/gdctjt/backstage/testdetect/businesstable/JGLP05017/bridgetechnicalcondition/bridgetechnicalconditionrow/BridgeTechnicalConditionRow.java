package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.backstage.core.entity.BaseRowEntity;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import com.gdctjt.core.utils.Util;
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
import javax.persistence.Transient;

/**
 * JGLP05017桥梁技术状况试验检测记录表行数据 entity
 * @author qianxinghui
 * @date 2022/6/14 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_bridge_technical_condition_row")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_tb_bridge_technical_condition_row set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_bridge_technical_condition_row set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "JGLP05017_BridgeTechnicalConditionRow", name = "桥梁技术状况试验检测记录表行数据")
public class BridgeTechnicalConditionRow extends BaseRowEntity
{
	@ApiModelProperty(value="构件名称")
	@Column(columnDefinition = ("text COMMENT '构件名称'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"构件名称", "第1列"})
	private String componentName;

	@ApiModelProperty(value="构件编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '构件编号'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"构件编号", "第2列"})
	private String componentNo;

	@ApiModelProperty(value="病害类型")
	@Column(columnDefinition = ("varchar(255) COMMENT '病害类型'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第3列"})
	private String diseaseType;

	@ApiModelProperty(value="病害位置及描述")
	@Column(columnDefinition = ("text COMMENT '病害位置及描述'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害位置及描述", "第4列"})
	private String position;

	@ApiModelProperty(value="特征参数1")
	@Column(columnDefinition = ("varchar(255) COMMENT '特征参数1'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"特征参数", "第5列"})
	private String featureOne;

	@ApiModelProperty(value="值1")
	@Column(columnDefinition = ("varchar(255) COMMENT '值1'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"值", "第6列"})
	private String valueOne;

	@ApiModelProperty(value="特征参数2")
	@Column(columnDefinition = ("varchar(255) COMMENT '特征参数2'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"特征参数", "第7列"})
	private String featureTwo;

	@ApiModelProperty(value="值2")
	@Column(columnDefinition = ("varchar(255) COMMENT '值2'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"值", "第8列"})
	private String valueTwo;

	@ApiModelProperty(value="重要性")
	@Column(columnDefinition = ("varchar(255) COMMENT '重要性'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"重要性"})
	private String importance;

	@ApiModelProperty(value="标度")
	@Column(columnDefinition = ("varchar(255) COMMENT '标度'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"标度"})
	private String scale;

	@ApiModelProperty(value="趋势")
	@Column(columnDefinition = ("varchar(255) COMMENT '趋势'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"趋势"})
	private String trend;

	@ApiModelProperty(value="是否新增")
	@Column(columnDefinition = ("varchar(64) COMMENT '是否新增'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"是否新增"})
	private String isAdd;

	@ApiModelProperty(value="照片编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '照片编号'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第9列"})
	private String photoNo;

	@ApiModelProperty(value="照片附件")
	@Column(columnDefinition = ("varchar(64) COMMENT '照片附件'"))
	@FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第9列"})
	private String photoSessionId;

	@ApiModelProperty(value="图片编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '图片编号'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片编号"})
	private String pictureNo;

	@ApiModelProperty(value="图片附件")
	@Column(columnDefinition = ("varchar(64) COMMENT '图片附件'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"图片附件"})
	private String pictureSessionId;

	public String getFeatureOne() {
		return Util.blank.isBlank(featureOne)?"":featureOne;
	}

	public String getValueOne() {
		return Util.blank.isBlank(valueOne)?"":valueOne;
	}

	@Transient
	private String type = "BridgeTechnicalConditionRow";
}




