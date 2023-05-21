package com.gdctjt.core.model;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Date;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;

import com.gdctjt.core.utils.Util;
import io.swagger.annotations.ApiModelProperty;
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

	/**
	 * id生成策略的名称.
	 */
	public static final String GENERATOR_NAME = "com.gdctjt.core.model.CustomUUIDGenerator";
	/**
	 * id生成策略的方式.
	 */
	public static final String GENERATOR_STRATEGY = "custom-uuid";

	@Id
	@Column(name = "id", nullable = false, length = 36,columnDefinition=("varchar(36) COMMENT '主键id.'"))
	@GenericGenerator(name = GENERATOR_STRATEGY, strategy = GENERATOR_NAME)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = GENERATOR_STRATEGY)
	protected String id;

	@Column(name="delFlag",columnDefinition=("varchar(1) COMMENT '删除标识.'"))
	protected String delFlag = Constant.operate.YES;

	@Column(name = "createBy", columnDefinition = ("varchar(255) COMMENT '创建人'"))
	@ApiModelProperty(value="创建人")
	public String createBy;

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
		HttpServletRequest request = Util.request.getRequest();
		try
		{
			if (Util.blank.isNotBlank(request) && Util.blank.isNotBlank(request.getHeader("originalName")))
			{
				this.createBy = URLDecoder.decode(request.getHeader("originalName"), "UTF-8");
			}
		} catch (UnsupportedEncodingException e)
		{

		}
	}

	@PreUpdate
	public void preUpdate()
	{
		this.updateDate = new Date();
	}

}
