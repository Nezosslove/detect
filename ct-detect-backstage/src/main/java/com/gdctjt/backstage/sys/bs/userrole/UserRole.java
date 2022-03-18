package com.gdctjt.backstage.sys.bs.userrole;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户角色实体
 * 
 * @author chenguang
 * @date 2019-08-13 15:33:58
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_user_role")
@org.hibernate.annotations.Table(appliesTo = "ct_sys_user_role", comment = "用户角色实体.")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class UserRole extends BaseEntity
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name = "userId", columnDefinition = ("varchar(36) COMMENT '用户Id.'"))
	private String userId;

	@Column(name = "roleId", columnDefinition = ("varchar(36) COMMENT '角色Id.'"))
	private String roleId;
}
