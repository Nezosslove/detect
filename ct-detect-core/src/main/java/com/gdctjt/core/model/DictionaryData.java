package com.gdctjt.core.model;

import java.util.Date;


import org.springframework.format.annotation.DateTimeFormat;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;

import com.gdctjt.core.constants.Constant;
import lombok.Data;

/**
 * 数据字典数据实体(用于存入redis中)
 * @author chenguang
 * @date 2020-06-12 14:28:32
 */
@Data
public class DictionaryData {

	private String id;

	private String delFlag = Constant.operate.YES;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createDate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	public Date updateDate;

	private Long sortOrder;

	private String parentId;

	private String parentIds;

	private String name;

	private String value;

	private String displayName;

	private String displayValue;

	private String icon;

	private String color;

	private String effectiveFlag = Constant.operate.YES;

	private String type;

	private String memo;
}
