package com.gdctjt.backstage.sys.mobile.appdesk;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseTreeEntity;
import com.gdctjt.core.model.ZtreeEntity;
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
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * app工作台
 * 
 * @author durenniu
 * @date 2020年3月10日
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "sys_bs_app_desk")
@SQLDelete(sql = "update sys_bs_app_desk set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update sys_bs_app_desk set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class AppDesk extends BaseTreeEntity
{

	@Column(name = "name", columnDefinition = ("varchar(255) COMMENT '名称'"))
	@ApiModelProperty(value = "名称")
	@NotBlank
	private String name;
	
	@Column(name = "code", columnDefinition = ("varchar(255) COMMENT '编码'"))
	@ApiModelProperty(value = "编码")
	@NotBlank
	private String code;

	@Column(name = "icon", columnDefinition = ("varchar(255) COMMENT '图标'"))
	@ApiModelProperty(value = "图标")
	@NotBlank
	private String icon;
	
	@Column(name = "url", columnDefinition = ("varchar(500) COMMENT 'URL'"))
	@ApiModelProperty(value = "URL")
	private String url;

	@Column(name = "isShow", columnDefinition = ("text COMMENT '0代表默认展示，1代表不默认展示'"))
	@ApiModelProperty(value = "0代表默认展示，1代表不默认展示")
	@NotBlank
	private String isShow;

	@Column(name = "scopeType", columnDefinition = ("varchar(1) COMMENT '查看人范围类型：0-全部人，1-部分人'"))
	@ApiModelProperty(value="查看人范围类型：0-全部人，1-部分人")
	private String scopeType;

	@Column(name = "roleIds", columnDefinition = ("text COMMENT '授权的角色id'"))
	@ApiModelProperty(value="授权的角色ids")
	private String roleIds;

	@Column(name = "userIds", columnDefinition = ("text COMMENT '权限用户Ids'"))
	@ApiModelProperty(value = "权限用户Ids")
	private String userIds;

	@Column(name = "appSystemType", columnDefinition = ("varchar(64) COMMENT '工作台系统类型: android, ios, mina'"))
	@ApiModelProperty(value = "工作台系统类型: android, ios, mina")
	@NotBlank
	private String appSystemType;

	@Transient
	private List<AppDesk> childrenMenu;

	@Override
	public ZtreeEntity toZtree() {
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getParentId());
		ztree.setParentIds(getParentIds());
		ztree.setText(getName());
		ztree.setOpen(false);
		ztree.setIconSkin("ct-icon-users5-cyan");
		ztree.setType("node");

		return ztree;
	}

}
