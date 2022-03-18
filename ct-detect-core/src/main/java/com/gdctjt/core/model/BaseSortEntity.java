package com.gdctjt.core.model;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

import lombok.Data;
import lombok.EqualsAndHashCode;
/**
 * 排序实体
 * @author chenguang
 * @date 2019-06-23 17:41:05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
@SuppressWarnings("serial")
public class BaseSortEntity extends BaseEntity{
	/**
	 * 排序.
	 */
	@Column(name = "sortOrder", columnDefinition = ("bigint(20) COMMENT '排序'"))
	private Long sortOrder;

}
