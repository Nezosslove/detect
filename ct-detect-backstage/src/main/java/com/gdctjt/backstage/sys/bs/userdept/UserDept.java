package com.gdctjt.backstage.sys.bs.userdept;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户部门实体
 * 
 * @author chenguang
 * @date 2021年6月30日下午4:37:52
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_user_dept")
@org.hibernate.annotations.Table(appliesTo = "ct_sys_user_dept", comment = "用户部门实体.")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class UserDept extends BaseEntity
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name = "userId", columnDefinition = ("varchar(36) COMMENT '用户Id.'"))
	private String userId;

	@Column(name = "deptId", columnDefinition = ("varchar(36) COMMENT '部门Id.'"))
	private String deptId;
}
