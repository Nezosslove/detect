package com.gdctjt.backstage.reviseconfig.fieldmetadata;

import lombok.Data;

import java.io.Serializable;

/**
 * 基础数据元数据，用于保存在缓存中.
 * @author liyuci
 * @date 2022-03-24 16:25:10
 */
@Data
@SuppressWarnings("serial")
public class FieldMetadataCache implements Serializable
{
	/**
	 * 字段标识Key.
	 */
	private String fieldKey;              
	/**
	 * 字段标识Value.
	 */
	private String fieldValue;
}
