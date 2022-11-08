package com.gdctjt.backstage.sys.bs.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
import com.gdctjt.core.model.ZtreeEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;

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
@ApiModel(value = "用户实体类")
public class User extends DetectEntity implements Cloneable
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name="loginname",columnDefinition=("varchar(255) COMMENT '登录名.'"))
	@NotBlank
	@Length(max = 255, message = "账号过长")
	private String loginname;

	@Column(name="password",columnDefinition=("varchar(100) COMMENT '密码.'"))
	private String password;

	@Column(name="username",columnDefinition=("varchar(255) COMMENT '用户名.'"))
	@NotBlank
	@Length(max = 255, message = "姓名过长")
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
	@NotBlank
	private String status;

	@Column(name="avatar",columnDefinition=("varchar(255) COMMENT '用户头像文件名.'"))
	private String avatar;

	@Column(name="employeeNumber",columnDefinition=("varchar(255) COMMENT '员工号.'"))
	@ApiModelProperty(value = "员工号")
	@NotBlank
	@Length(max = 255, message = "员工号过长")
	private String employeeNumber;

	@Column(name="signSessionId", columnDefinition=("varchar(255) COMMENT '签名sessionId.'"))
	@ApiModelProperty(value = "签名sessionId.")
	private String signSessionId;

	@ApiModelProperty(value = "电子签名url")
	@Column(name="signUrl", columnDefinition=("varchar(255) COMMENT '签名Url'"))
	private String signUrl;

	@ApiModelProperty(value = "部门Ids")
	@Transient
	private String deptIds;

	@ApiModelProperty(value = "所属部门")
	@Transient
	private String deptNames;

	@ApiModelProperty(value = "角色Ids")
	@Transient
	private String roleIds;

	@ApiModelProperty(value = "所属角色")
	@Transient
	private String roleNames;

	@Transient
	private boolean isCheck;

	@ApiModelProperty(value = "排序字段")
	@Transient
	private Long sortOrder;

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

	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setText(getUsername());
		ztree.setCode(getUsername());
		ztree.setIconSkin("ct-icon-user-manage1-dark-orange");
		ztree.setType("User");
		ztree.setTelephone(getPhone());
		ztree.setSortOrder(getSortOrder());
		return ztree;
	}

	@Override
	public Object toVO()
	{
		return null;
	}
}
