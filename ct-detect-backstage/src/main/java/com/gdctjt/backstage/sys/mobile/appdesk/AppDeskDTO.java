package com.gdctjt.backstage.sys.mobile.appdesk;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.core.constants.Constant;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel
public class AppDeskDTO implements Serializable{
	
	private String id;

	private Long sortOrder;


	@Column(name = "delFlag", columnDefinition = ("varchar(255) COMMENT '删除标志'"))
	@ApiModelProperty(value="删除标志",required=true,allowableValues="0,1")
	public String delFlag = Constant.operate.YES;
	/**
	 * 创建日期.
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty(value="创建日期.")
	public Date createDate;
	/**
	 * 更新日期.
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty(value="更新日期.")
	public Date updateDate;

	/**
	 * 父id.
	 */
	private String parentId;
	/**
	 * 所有的父id，以逗号隔开.
	 */
	private String parentIds;

	@ApiModelProperty(value = "名称")
	private String name;
	
	@ApiModelProperty(value = "编码")
	private String code;

	@ApiModelProperty(value = "图标")
	private String icon;


	private String url;

	/**
	 * 0代表默认展示，1代表不默认展示
	 */
	@ApiModelProperty(value = "0代表默认展示，1代表不默认展示")
	private String isShow;

	/**
	 * 0代表全部人，1代表部分人
	 */
	@ApiModelProperty(value="查看人范围类型")
	private String scopeType;

	@ApiModelProperty(value="授权的部门id")
	private String dept;

	@ApiModelProperty(value="授权的角色id")
	private String role;

	@ApiModelProperty(value = "权限用户Id")
	private String user;

	@ApiModelProperty(value = "工作台系统类型: android, ios, mina")
	private String appSystemType;
}
