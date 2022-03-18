package com.gdctjt.core.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;

import com.gdctjt.core.constants.Constant;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 基础实体类
 * @author chenguang
 * @date 2019-06-23 11:11:28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
public class BaseEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "id", nullable = false, length = 36,columnDefinition=("varchar(36) COMMENT '主键id.'"))
	@GeneratedValue(generator = "system-uuid")
	@GenericGenerator(name = "system-uuid", strategy = "uuid")
	protected String id;

	//删除标示
	@Column(name="delFlag",columnDefinition=("varchar(1) COMMENT '删除标识.'"))
	protected String delFlag = Constant.operate.YES;

	/**
	 * 创建日期.
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "createDate", columnDefinition = ("datetime COMMENT '创建日期.'"))
	public Date createDate;
	/**
	 * 更新日期.
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "updateDate", columnDefinition = ("datetime COMMENT '更新日期.'"))
	public Date updateDate;

	@PrePersist
	public void prePersist()
	{
		this.createDate = new Date();
		this.updateDate = new Date();
	}

	@PreUpdate
	public void preUpdate()
	{
		this.updateDate = new Date();
	}

}
