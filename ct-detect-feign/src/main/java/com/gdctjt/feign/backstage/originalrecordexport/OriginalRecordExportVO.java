package com.gdctjt.feign.backstage.originalrecordexport;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 原始记录导出VO
 * @author linjianhui
 * @date 2021年11月25日
 */
@Data
public class OriginalRecordExportVO
{

	@ApiModelProperty(value="工程名称")
	private String projectName;

	@ApiModelProperty(value="委托单位")
	private String trustDept;

	@ApiModelProperty(value="检测内容")
	public String detectContent;

	@ApiModelProperty(value = "报告名称及编号")
	private String reportName;

	@ApiModelProperty(value = "检测时间")
	private String detectDate;

	@ApiModelProperty(value = "记录页数")
	private String pages;

	@ApiModelProperty(value = "电子记录")
	private String electronicRecord;

}