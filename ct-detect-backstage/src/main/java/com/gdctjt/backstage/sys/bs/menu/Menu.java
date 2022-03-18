package com.gdctjt.backstage.sys.bs.menu;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseTreeEntity;
import com.gdctjt.core.model.ZtreeEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 菜单实体
 * @author chenguang
 * @date 2019-06-25 13:35:06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_menu")
@org.hibernate.annotations.Table(appliesTo="ct_sys_menu", comment="菜单实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Menu extends BaseTreeEntity 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Column(name="code",unique=true,columnDefinition=("varchar(50) COMMENT '菜单编码.'"))
	private String code;

	@Column(name="name",columnDefinition=("varchar(50) COMMENT '菜单名称.'"))
	private String name;

	@Column(name="effectiveFlag",columnDefinition=("tinyint(1) COMMENT '是否有效.'"))
	private Boolean effectiveFlag;

	@Column(name="component",columnDefinition=("varchar(50) COMMENT '菜单组件.'"))
	private String component;

	@Column(name="redirect",columnDefinition=("varchar(100) COMMENT '菜单跳转.'"))
	private String redirect;

	@Column(name="icon",columnDefinition=("varchar(100) COMMENT '菜单图标.'"))
	private String icon;

	@Column(name="router",unique=true,columnDefinition=("varchar(255) COMMENT '路由/url.'"))
	private String router;

	@Column(name="type",columnDefinition=("varchar(1) COMMENT '菜单类型:0-模块;1-系统;2-url'"))
	private String type;

	@Column(name="operateBtns",columnDefinition=("varchar(300) COMMENT '操作按钮.'"))
	private String operateBtns;

	@Column(name="memo",columnDefinition=("TEXT COMMENT '备注.'"))
	private String memo;

	@Column(name="keepalived", columnDefinition=("tinyint(1) COMMENT '是否缓存'"))
	private Boolean keepalived;
	@Override
	public ZtreeEntity toZtree() 
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getParentId());
		ztree.setParentIds(getParentIds());
		ztree.setText(getName());
		ztree.setIconSkin(getIcon());
		ztree.setType(getType());
		return ztree;
	}

}
