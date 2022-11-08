package com.gdctjt.backstage.sys.bs.role;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
import com.gdctjt.core.model.PermitDetail;
import com.gdctjt.core.model.ZtreeEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 角色实体
 * @author chenguang
 * @date 2019-08-13 15:31:48
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_role")
@org.hibernate.annotations.Table(appliesTo="ct_sys_role", comment="角色实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Role extends DetectEntity
{
	@Column(name="name",columnDefinition=("varchar(50) COMMENT '角色名称.'"))
	@NotBlank
	private String name;

	@Column(name="code",columnDefinition=("varchar(50) COMMENT '角色编码.'"))
	private String code;

	@Column(name="description",columnDefinition=("TEXT COMMENT '备注.'"))
	private String description;

	/**
	 * 用户ids
	 */
	@Transient
	private String userIds;

	/**
	 * 菜单权限
	 */
	@Transient
	private List<PermitDetail> permitDetailList;

	@Override
	public Object toVO()
	{
		return null;
	}

	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setText(getName());
		ztree.setCode(getCode());
		ztree.setIconSkin("ct-icon-member-info-green");
		ztree.setType("Role");
		return ztree;
	}
}
