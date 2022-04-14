package com.gdctjt.backstage.reviseconfig.fieldmetadata;

import com.gdctjt.backstage.core.entity.DetectEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * 基础数据元数据.
 * @author liyuci
 * @date 2022-03-17 14:32:27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_field_metadata", indexes = {
		@Index(name = "type_fieldName_delFlag_index", columnList = "type,fieldName,delFlag"),
		@Index(name = "type_delFlag_index", columnList = "type,delFlag")})
public class FieldMetadata extends DetectEntity
{
	@Column(name="fieldName", columnDefinition=("varchar(200) COMMENT '字段名称.'"))
	private String fieldName;
	@Column(name="fieldKey", columnDefinition=("varchar(200) COMMENT '字段标识Key.'"))
	private String fieldKey;              
	@Column(name="fieldValue", columnDefinition=("varchar(200) COMMENT '字段标识Value.'"))
	private String fieldValue;
	@Column(name="type", columnDefinition=("varchar(200) COMMENT '业务类型/类名.'"))
	private String type;
	@Column(name="typeFieldName", columnDefinition=("varchar(200) COMMENT '业务类型.字段名称.'"))
	private String typeFieldName;
	@Column(name="defaultValue", columnDefinition=("varchar(200) COMMENT '字段的默认值.'"))
	private String defaultValue;
	@Column(name = "sortOrder", columnDefinition = ("bigint(20) COMMENT '排序'"))
	@ApiModelProperty(value="排序.")
	private Long sortOrder;
	
	@Override
	public Object toVO()
	{
		return null;
	}
}
