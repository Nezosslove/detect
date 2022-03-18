package com.gdctjt.core.model;

import lombok.Data;

/**
 * 权限资源数据(存入redis中)
 * @author chenguang </p>
 * @date 2020年11月30日下午2:59:20</p>
 */
@Data
public class MenuData
{

	protected String id;

	private String name;

	private String code;

	private String router;

	private String effectiveFlag;

	private String moduleFlag;

	private String systemFlag;

	private String operateBtns;

	private String parentId;
}
