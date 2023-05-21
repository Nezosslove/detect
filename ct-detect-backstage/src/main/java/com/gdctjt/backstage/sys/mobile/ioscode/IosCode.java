package com.gdctjt.backstage.sys.mobile.ioscode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseEntity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "sys_bs_app_ios_code")
@SuppressWarnings("serial")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class IosCode extends BaseEntity
{

	@ApiModelProperty(value = "兑换码")
	@Column(name = "iosCode", columnDefinition = ("varchar(255) COMMENT '兑换码'"))
	private String iosCode;

	@ApiModelProperty(value = "获取标志")
	@Column(name = "getFlag", columnDefinition = ("varchar(255) COMMENT '获取标志'"))
	private String getFlag;

}
