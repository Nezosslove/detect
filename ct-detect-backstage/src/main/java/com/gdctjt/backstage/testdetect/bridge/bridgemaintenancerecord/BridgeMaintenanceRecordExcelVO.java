package com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord;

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
 * 桥梁养护处治记录
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Data
@ApiModel
public class BridgeMaintenanceRecordExcelVO
{
    @ApiModelProperty(value="序号")
    private Integer index;

    @ApiModelProperty(value="评定时间")
    public String evaluateDate;

    @ApiModelProperty(value="处治类别（维修、加固、改造）")
    private String treatmentType;

    @ApiModelProperty(value="处治原因")
    private String treatmentReason;

    @ApiModelProperty(value="处治范围")
    private String treatmentScope;

    @ApiModelProperty(value="工程费用（万元）")
    private String projectCost;

    @ApiModelProperty(value="经费来源")
    private String fundSource;

    @ApiModelProperty(value="处治质量评定")
    private String treatmentQualityEvaluation;

    @ApiModelProperty(value="建设单位")
    private String buildUnit;

    @ApiModelProperty(value="设计单位")
    private String designUnit;

    @ApiModelProperty(value="施工单位")
    private String constructionUnit;

    @ApiModelProperty(value="监理单位")
    private String supervisionUnit;

}
