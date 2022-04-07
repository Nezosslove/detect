package com.gdctjt.backstage.testdetect.workoverview;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;


/**
 * @author zhangke
 * @date 2022/3/17 14:33
 */
@Data
public class PersonOverview
{
	@ApiModelProperty(value = "未完成检测数量")
	private long notDetectCount;

	@ApiModelProperty(value = "未完成复核数量")
	private long notReviewCount;

	@ApiModelProperty(value = "本周完成数量")
	private long weekCompleteCount;

	@ApiModelProperty(value = "本月完成数量")
	private long monthCompleteCount;

	@ApiModelProperty(value = "工程项目汇总-未完成检测")
	private List<ProjectSummary> notDetectSummaryList;

	@ApiModelProperty(value = "工程项目汇总-未完成复核")
	private List<ProjectSummary> notReviewSummaryList;

	@ApiModelProperty(value = "工程项目汇总-本周完成")
	private List<ProjectSummary> weekSummaryList;

	@ApiModelProperty(value = "工程项目汇总-本月完成")
	private List<ProjectSummary> monthSummaryList;

}

