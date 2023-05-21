package com.gdctjt.feign.backstage.dictionary;

import com.gdctjt.feign.common.vo.BaseTreeEntityVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据字典VO
 * @author chenguang
 * @date 2018-05-21 16:54:10
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class DictionaryVO extends BaseTreeEntityVO
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 名称
	 */
	private String name;
	/**
	 * 编码值
	 */
	private String value;

	/**
	 * 显示名称
	 */
	private String displayName;

	/**
	 * 显示值
	 */
	private String displayValue;

	/**
	 * 颜色
	 */
	private String color;

	/**
	 * 图标
	 */
	private String icon;
	/**
	 * 有效标志.
	 */
	private String effectiveFlag;
	/**
	 * 类型.
	 */
	private String type;
	/**
	 * 备注.
	 */
	private String memo;

}
