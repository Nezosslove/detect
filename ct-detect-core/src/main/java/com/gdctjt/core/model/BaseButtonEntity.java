package com.gdctjt.core.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 自定义按钮.
 * @author liangyi
 * @date 2019-07-04 16:21:44
 */
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
@SuppressWarnings("serial")
public abstract class BaseButtonEntity extends BaseSortEntity
{

	/**
	 * 自定义按钮.
	 */
	@Transient
	private List<String> showTableBtns = new ArrayList<String>();
}