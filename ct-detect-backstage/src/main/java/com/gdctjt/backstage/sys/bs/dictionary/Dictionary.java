package com.gdctjt.backstage.sys.bs.dictionary;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BaseTreeEntity;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据字典实体.
 * @author chenguang
 * @date 2019-08-02 10:39:05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_sys_dictionary")
@org.hibernate.annotations.Table(appliesTo="ct_sys_dictionary", comment="数据字典实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Dictionary extends BaseTreeEntity
{
	private static final long serialVersionUID = 4748415722130324331L;
	@Column(name="name",columnDefinition=("varchar(60) COMMENT '节点名称.'"))
	@NotBlank
	private String name;

	@Column(name="value",columnDefinition=("varchar(50) COMMENT '编码值.'"))
	@NotBlank
	private String value;

	@Column(name="displayName",columnDefinition=("varchar(100) COMMENT '显示名称.'"))
	private String displayName;

	@Column(name="displayValue",columnDefinition=("varchar(80) COMMENT '显示值.'"))
	private String displayValue;

	@Column(name="effectiveFlag",columnDefinition=("varchar(1) COMMENT '有效标志.'"))
	private String effectiveFlag = Constant.operate.YES;

	@Column(name="type",columnDefinition=("varchar(1) COMMENT '类型.(1:结构节点;0:内容节点)'"))
	private String type;

	@Column(name = "icon", columnDefinition = ("varchar(255) COMMENT '图标'"))
	@ApiModelProperty(value = "图标")
	private String icon;

	@Column(name = "color", columnDefinition = ("varchar(255) COMMENT '颜色'"))
	@ApiModelProperty(value = "颜色")
	private String color;

	@Column(name = "memo", columnDefinition = ("varchar(255) COMMENT '备注'"))
	@ApiModelProperty(value = "备注")
	private String memo;

	@SuppressWarnings("static-access")
	@Override
	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getParentId());
		ztree.setParentIds(getParentIds());
		ztree.setText(getName());
		ztree.setType(getType());
		ztree.setCode(getValue());
		//目录节点
		if(Util.blank.isNotBlank(ztree.getType())
				&& ztree.getType().equals(Constant.dictionary.NODETYPE_CATALOG))
		{
			ztree.setIconSkin("dictionaryIndex");
			ztree.setOpen(true);
			ztree.setColor("#2E5C9A");
		}
		//内容节点
		else
		{
			ztree.setIconSkin("dictionaryContent");
			ztree.setColor("#38A1B4");
		}
		return ztree;
	}

}
