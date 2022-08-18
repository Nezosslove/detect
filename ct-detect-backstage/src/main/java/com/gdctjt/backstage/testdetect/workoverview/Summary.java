package com.gdctjt.backstage.testdetect.workoverview;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;


/**
 * @author zhangke
 * @date 2022/3/17 14:33
 */
@Data
public class Summary
{
	@ApiModelProperty(value = "名称")
	private String name;

	@ApiModelProperty(value = "数量")
	private long count;

	@ApiModelProperty(value="子列表")
	private List<Summary> children;

}

