package com.gdctjt.backstage.sys.bs.user;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
/**
 * 用户实体类
 * @author chenguang
 * @date 2019-06-24 09:55:15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_user")
@org.hibernate.annotations.Table(appliesTo="ct_sys_user", comment="用户实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class User extends BaseEntity implements Cloneable
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name="loginname",columnDefinition=("varchar(40) COMMENT '登录名.'"))
	private String loginname;

	@Column(name="password",columnDefinition=("varchar(100) COMMENT '密码.'"))
	private String password;

	@Column(name="username",columnDefinition=("varchar(20) COMMENT '用户名.'"))
	private String username;

	@Column(name="phone",columnDefinition=("varchar(20) COMMENT '电话.'"))
	private String phone;

	@Column(name="email",columnDefinition=("varchar(40) COMMENT '邮箱.'"))
	private String email;

	@Column(name="sex",columnDefinition=("varchar(10) COMMENT '性别.'"))
	private String sex;

	@Column(name="address",columnDefinition=("varchar(200) COMMENT '地址.'"))
	private String address;

	@Column(name="status",columnDefinition=("varchar(15) COMMENT '账号状态.'"))
	private String status;

	@Column(name="avatar",columnDefinition=("varchar(255) COMMENT '用户头像文件名.'"))
	private String avatar;

	@Transient
	private List<String> roleIds;

	@Transient
	private boolean isCheck;

	/**
	 * 是否启用
	 */
	@Transient
	private String isActive;

	@Override
	protected Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}

}
