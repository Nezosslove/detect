package com.gdctjt.feign.common.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * VO树形基类.
 * @author liyuci
 * @date 2018-03-24 13:36:29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@SuppressWarnings("serial")
public class BaseTreeEntityVO extends BaseSortEntityVO
{
	/**
	 * 父id.
	 */
	private String parentId;
	/**
	 * 所有的父id，以逗号隔开.
	 */
	private String parentIds;
}
