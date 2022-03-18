package com.gdctjt.feign.common.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * VO排序基类.
 * @author liyuci
 * @date 2018-03-24 13:35:43
 */
@Data
@EqualsAndHashCode(callSuper = false)
@SuppressWarnings("serial")
public class BaseSortEntityVO extends BaseEntityVO
{
	/**
	 * 排序.
	 */
	private Long sortOrder;
}
