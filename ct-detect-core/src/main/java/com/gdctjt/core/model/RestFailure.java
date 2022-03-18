package com.gdctjt.core.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

import lombok.Data;

/**
 * 接口校验错误信息.
 * @author liyuci
 * @date 2022-03-14 10:32:39
 */
@ApiModel
@SuppressWarnings("serial")
@Data
@JsonInclude(JsonInclude.Include.ALWAYS)
public class RestFailure implements Serializable
{
	// 中文名称，允许为空
	@ApiModelProperty(value = "名称")
	private String name;
	// 字段的名称，与前端交互的字段对应，允许为空
	@ApiModelProperty(value = "字段名")
	private String key;
	@ApiModelProperty(value = "提示信息")
	private String msg;
}

