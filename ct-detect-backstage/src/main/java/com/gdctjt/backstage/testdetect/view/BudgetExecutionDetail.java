package com.gdctjt.backstage.testdetect.view;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BaseSortEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 预算编制执行细项.
 * @author linjianhui
 * @date 2022-01-07 09:23:29
 */
@ApiModel(value = "预算执行细项")
@Data
public class BudgetExecutionDetail extends BaseSortEntity
{
    @ApiModelProperty(value="预算执行id.")
    private String budgetExecutionId;

    @ApiModelProperty(value="科目编号.")
    private String code;

    @ApiModelProperty(value="预算项目名称.")
    private String projectName;

    @ApiModelProperty(value="上报预算.")
    private BigDecimal reportBudget = new BigDecimal("0.00");

    @ApiModelProperty(value="调整金额.")
    private BigDecimal adjustAmount = new BigDecimal("0.00");

    @ApiModelProperty(value="调整后金额.")
    private BigDecimal afterAdjustAmount = new BigDecimal("0.00");

    @ApiModelProperty(value="乙方名称.")
    private String partybName;

    @ApiModelProperty(value="完成情况.")
    private BigDecimal completeSituation = new BigDecimal("0.00");

    @ApiModelProperty(value="完成比例.")
    private BigDecimal completePercent = new BigDecimal("0.00");

    @ApiModelProperty(value="1月计划.")
    private BigDecimal janPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="1月调整后.")
    private BigDecimal janAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="1月执行.")
    private BigDecimal janDo = new BigDecimal("0.00");

    @ApiModelProperty(value="2月计划.")
    private BigDecimal febPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="2月调整后.")
    private BigDecimal febAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="2月执行.")
    private BigDecimal febDo = new BigDecimal("0.00");

    @ApiModelProperty(value="3月计划.")
    private BigDecimal marPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="3月调整后.")
    private BigDecimal marAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="3月执行.")
    private BigDecimal marDo = new BigDecimal("0.00");

    @ApiModelProperty(value="4月计划.")
    private BigDecimal aprPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="4月调整后.")
    private BigDecimal aprAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="4月执行.")
    private BigDecimal aprDo = new BigDecimal("0.00");

    @ApiModelProperty(value="5月计划.")
    private BigDecimal mayPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="5月调整后.")
    private BigDecimal mayAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="5月执行.")
    private BigDecimal mayDo = new BigDecimal("0.00");

    @ApiModelProperty(value="6月计划.")
    private BigDecimal junPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="6月调整后.")
    private BigDecimal junAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="6月执行.")
    private BigDecimal junDo = new BigDecimal("0.00");

    @ApiModelProperty(value="7月计划.")
    private BigDecimal julPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="7月调整后.")
    private BigDecimal julAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="7月执行.")
    private BigDecimal julDo = new BigDecimal("0.00");

    @ApiModelProperty(value="8月计划.")
    private BigDecimal augPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="8月调整后.")
    private BigDecimal augAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="8月执行.")
    private BigDecimal augDo = new BigDecimal("0.00");

    @ApiModelProperty(value="9月计划.")
    private BigDecimal sepPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="9月调整后.")
    private BigDecimal sepAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="9月执行.")
    private BigDecimal sepDo = new BigDecimal("0.00");

    @ApiModelProperty(value="10月计划.")
    private BigDecimal octPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="10月调整后.")
    private BigDecimal octAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="10月执行.")
    private BigDecimal octDo = new BigDecimal("0.00");

    @ApiModelProperty(value="11月计划.")
    private BigDecimal novPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="11月调整后.")
    private BigDecimal novAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="11月执行.")
    private BigDecimal novDo = new BigDecimal("0.00");

    @ApiModelProperty(value="12月计划.")
    private BigDecimal decPlan = new BigDecimal("0.00");

    @ApiModelProperty(value="12月调整后.")
    private BigDecimal decAdjust = new BigDecimal("0.00");

    @ApiModelProperty(value="12月执行.")
    private BigDecimal decDo = new BigDecimal("0.00");

    @ApiModelProperty(value="是否为最低层，0-否，1-是")
    private String isBottom = Constant.entity.YES;

    @ApiModelProperty(value="是否为合计行，0-否，1-是")
    private String isTotal = Constant.entity.NO;

    @ApiModelProperty(value="是否为新增科目")
    private String isNew = Constant.entity.NO;

    @ApiModelProperty(value="预算执行细项")
    private List<BudgetExecutionDetail> budgetExecutionDetailList;
}