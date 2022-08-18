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
	@ApiModelProperty(value = "工程项目名称")
	private String summaryName;

	@ApiModelProperty(value = "汇总数量")
	private long summaryCount;

	@ApiModelProperty(value="子列表")
	private List<Summary> summaryList;

}

