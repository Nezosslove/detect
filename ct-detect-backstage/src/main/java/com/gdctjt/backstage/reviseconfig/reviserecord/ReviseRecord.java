package com.gdctjt.backstage.reviseconfig.reviserecord;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.backstage.core.entity.DetectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;
import java.time.LocalDateTime;

/**
 * 修订记录.
 * @author liyuci
 * @date 2022-03-20 08:54:22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_revise_record", indexes = {
		@Index(name = "type_objId_fieldName_delFlag_index", columnList = "type,objId,fieldName,delFlag"),
		@Index(name = "type_objId_delFlag_index", columnList = "type,objId,delFlag")})
public class ReviseRecord extends DetectEntity
{
	
	@Column(name="fieldName", columnDefinition=("varchar(200) COMMENT '字段名称.'"))
  	private String fieldName;

	@Column(name="objId", columnDefinition=("varchar(64) COMMENT '业务id.'"))
	private String objId;

	@Column(name="type", columnDefinition=("varchar(200) COMMENT '业务类型/类名.'"))
	private String type;

	@Column(name="operateType", columnDefinition=("varchar(200) COMMENT '操作类型.'"))
	private String operateType;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@Column(name = "reviseDate", columnDefinition = ("datetime COMMENT '修订日期'"), nullable = false)
	private LocalDateTime reviseDate;

	@Column(name="reviseUserId", columnDefinition=("varchar(64) COMMENT '修订人id.'"))
	private String reviseUserId;

	@Column(name="reviseUserName", columnDefinition=("varchar(200) COMMENT '修订人名称.'"))
	private String reviseUserName;

	@Column(name="reviseBefore", columnDefinition=("varchar(200) COMMENT '修订前值.'"))
	private String reviseBefore;

	@Column(name="reviseAfter", columnDefinition=("varchar(200) COMMENT '修订后值.'"))
	private String reviseAfter;

	@Column(name="fieldChineseName", columnDefinition=("varchar(200) COMMENT '字段中文名.'"))
	private String fieldChineseName;

	@Column(name="cellLocation", columnDefinition=("varchar(200) COMMENT '单元格位置.'"))
	private String cellLocation;

	@Column(columnDefinition = ("integer(5) COMMENT '第几页'"))
	private Integer pageNo;

	@Column(columnDefinition = ("integer(5) COMMENT '第几页'"))
	private Integer rowNo;
	
	@Override
	public Object toVO()
	{
		return null;
	}

}
