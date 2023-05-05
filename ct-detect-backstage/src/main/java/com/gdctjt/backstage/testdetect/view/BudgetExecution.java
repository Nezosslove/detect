package com.gdctjt.backstage.testdetect.view;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.core.model.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 预算执行.
 * @author lxx
 * @date 2021-11-22 13:25:37
 */
@ApiModel(value = "预算执行")
@Data
public class BudgetExecution extends BaseEntity
{
	@ApiModelProperty(value="预算id.")
	private String budgetId;

	@ApiModelProperty(value="部门id.")
	private String deptId;

	@ApiModelProperty(value="部门名称.")
	private String deptName;

	@ApiModelProperty(value="预算名称.")
	private String name;

	@ApiModelProperty(value="执行年份.")
	private String year;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@ApiModelProperty(value="预算编制日期.")
	private LocalDate compileDate;

	@ApiModelProperty(value="预算编制说明.")
	private String description;

	@ApiModelProperty(value="上报预算.")
	private BigDecimal reportBudget;

	@ApiModelProperty(value="调整金额.")
	private BigDecimal adjustAmount;

	@ApiModelProperty(value="调整后金额.")
	private BigDecimal afterAdjustAmount;

	@ApiModelProperty(value = "预算执行细项")
	private List<BudgetExecutionDetail> budgetExecutionDetailList;
}