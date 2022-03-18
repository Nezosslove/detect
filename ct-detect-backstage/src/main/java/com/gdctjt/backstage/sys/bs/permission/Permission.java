package com.gdctjt.backstage.sys.bs.permission;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 权限实体
 * @author chenguang
 * @date 2019-06-26 14:35:16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_permission")
@org.hibernate.annotations.Table(appliesTo="ct_sys_permission", comment="权限实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Permission extends BaseEntity 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name="roleId",columnDefinition=("varchar(36) COMMENT '角色Id'"))
	private String roleId;

	@Column(name="resourceDataId",columnDefinition=("varchar(200) COMMENT '资源数据Id(menuId,menuId+btn)'"))
	private String resourceDataId;

	@Column(name="url",columnDefinition=("varchar(150) COMMENT 'url'"))
	private String url;

	@Column(name="type",columnDefinition=("varchar(10) COMMENT '权限类型(module:菜单,url:url)'"))
	private String type;

}
