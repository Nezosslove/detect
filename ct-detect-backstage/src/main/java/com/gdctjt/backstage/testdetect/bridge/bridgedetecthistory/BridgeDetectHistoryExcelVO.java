package com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 桥梁检测评定历史-ExcelVO
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Data
@ApiModel
public class BridgeDetectHistoryExcelVO
{
    @ApiModelProperty(value="序号")
    private Integer index;

    @ApiModelProperty(value="评定时间")
    public String evaluateDate;

    @ApiModelProperty(value="检测类别")
    private String detectType;

    @ApiModelProperty(value="桥梁技术状况评定结果/特殊检查结论")
    private String bridgeEvaluateResult;

    @ApiModelProperty(value="处治对策")
    private String treatmentStrategy;

    @ApiModelProperty(value="下次检测时间")
    public String nextDetectDate;

    @ApiModelProperty(value="空白单元格")
    private String empty = "/";

}
