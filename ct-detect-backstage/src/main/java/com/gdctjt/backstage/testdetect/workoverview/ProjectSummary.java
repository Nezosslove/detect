package com.gdctjt.backstage.testdetect.workoverview;

import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;


/**
 * @author zhangke
 * @date 2022/3/17 14:33
 */
@Data
public class ProjectSummary
{
	@ApiModelProperty(value = "工程项目名称")
	private String projectName;

	@ApiModelProperty(value = "汇总数量")
	private long summaryCount;

	@ApiModelProperty(value = "记录与复核列表")
	private List<RecordReview> recordReviewList;

}

