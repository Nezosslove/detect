package com.gdctjt.backstage.core.entity;

import java.io.Serializable;

import lombok.Data;

/**
 * 修订位置.
 * @author liyuci
 * @date 2022-03-20 08:53:51
 */
@Data
@SuppressWarnings("serial")
public class RevisePosition implements Serializable
{
	// 字段名称
  	private String fieldName;
  	// 字段标识Key
  	private String fieldKey;
  	// 字段标识Value
  	private String fieldValue;
  	// 排序字段
  	private Long sortOrder;
}
