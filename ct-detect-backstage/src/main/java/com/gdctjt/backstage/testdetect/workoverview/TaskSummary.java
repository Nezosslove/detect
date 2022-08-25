package com.gdctjt.backstage.testdetect.workoverview;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;


/**
 * @author zhangke
 * @date 2022/3/17 14:33
 */
@Data
public class TaskSummary
{
	@ApiModelProperty(value="任务登记id")
	private String taskRegisterId;

	@ApiModelProperty(value = "任务登记名称")
	private String taskRegisterName;

	@ApiModelProperty(value = "汇总数量")
	private long count;

	@ApiModelProperty(value = "状态")
	private String status;

	@ApiModelProperty(value = "类型：检测，记录，复核")
	private String type;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@ApiModelProperty(value = "记录日期-起")
	private Date recordDateStart;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@ApiModelProperty(value = "记录日期-止")
	private Date recordDateEnd;

}

