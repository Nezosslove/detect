package com.gdctjt.backstage.sys.bs.dept;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseTreeEntity;
import com.gdctjt.core.model.ZtreeEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;

/**
 * 部门实体
 * 
 * @author chenguang
 * @date 2021年6月30日下午4:32:47
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_dept")
@org.hibernate.annotations.Table(appliesTo = "ct_sys_dept", comment = "部门实体.")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class Dept extends BaseTreeEntity
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name = "name", columnDefinition = ("varchar(255) COMMENT '部门名称.'"))
	@NotBlank
	private String name;

	@Column(name = "code", columnDefinition = ("varchar(50) COMMENT '部门编码.'"))
	private String code;

	@ApiModelProperty(value = "上级节点")
	@Transient
	private String parentName;

	@Override
	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getParentId());
		ztree.setParentIds(getParentIds());
		ztree.setText(getName());
		ztree.setIconSkin("id card");
		ztree.setType("dept");
		return ztree;
	}

}
