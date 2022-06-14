package com.gdctjt.backstage.testdetect.workoverview;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;


/**
 * @author zhangke
 * @date 2022/3/17 14:33
 */
@Data
public class ProjectSummary
{
	@ApiModelProperty(value="任务登记id")
	private String taskRegisterId;

	@ApiModelProperty(value = "工程项目名称")
	private String projectName;

	@ApiModelProperty(value = "汇总数量")
	private long summaryCount;

	@ApiModelProperty(value = "状态")
	private String status;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@ApiModelProperty(value = "记录日期-起")
	private Date recordDateStart;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@ApiModelProperty(value = "记录日期-止")
	private Date recordDateEnd;
}

