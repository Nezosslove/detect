package com.gdctjt.core.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import lombok.Data;
import lombok.EqualsAndHashCode;
/**
 *
 * @author chenguang
 * @date 2019-06-23 17:43:17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
@SuppressWarnings("serial")
public abstract class BaseTreeEntity extends BaseSortEntity implements TreeInterface {

	@Column(name="parentId",columnDefinition=("varchar(32) COMMENT '父节点id.'"))
	private String parentId;

	@Column(name="parentIds",columnDefinition=("varchar(500) COMMENT '所有父节点id(逗号隔开).'"))
	private String parentIds;

	@Transient
	private List<?> children;

	/**
	 * 将对象转换为Ztree.
	 * @author chenguang </p>
	 * @date 2019-06-23 17:49:41 </p>
	 * @return </p>
	 */
	public abstract ZtreeEntity toZtree();

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getParentIds() {
		return parentIds;
	}

	public void setParentIds(String parentIds) {
		this.parentIds = parentIds;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public void setChildNode(List children) {
		this.children = children;
	}

}
