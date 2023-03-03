package com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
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
import java.math.BigDecimal;
import java.util.Date;

/**
 * 桥梁养护处治记录
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_bridge_maintenance_record")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_bridge_detect_history set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_bridge_detect_history set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BridgeMaintenanceRecord extends DetectEntity
{
    @ApiModelProperty(value="桥梁基本信息id")
    @Column(name = "bridgeInfoId", columnDefinition = ("varchar(64) COMMENT '桥梁基本信息id'"))
    private String bridgeInfoId;

    @ApiModelProperty(value="评定时间")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(name = "evaluateDate", columnDefinition = ("datetime COMMENT '评定时间'"))
    public Date evaluateDate;

    @ApiModelProperty(value="处治类别（维修、加固、改造）")
    @Column(name = "treatmentType", columnDefinition = ("varchar(64) COMMENT '处治类别（维修、加固、改造）'"))
    private String treatmentType;

    @ApiModelProperty(value="处治原因")
    @Column(name = "treatmentReason", columnDefinition = ("varchar(64) COMMENT '处治原因'"))
    private String treatmentReason;

    @ApiModelProperty(value="处治范围")
    @Column(name = "treatmentScope", columnDefinition = ("varchar(64) COMMENT '处治范围'"))
    private String treatmentScope;

    @ApiModelProperty(value="工程费用（万元）")
    @Column(name = "projectCost", columnDefinition = ("decimal(6,2) COMMENT '工程费用（万元）'"))
    private BigDecimal projectCost;

    @ApiModelProperty(value="经费来源")
    @Column(name = "fundSource", columnDefinition = ("varchar(64) COMMENT '经费来源'"))
    private String fundSource;

    @ApiModelProperty(value="处治质量评定")
    @Column(name = "treatmentQualityEvaluation", columnDefinition = ("varchar(64) COMMENT '处治质量评定'"))
    private String treatmentQualityEvaluation;

    @ApiModelProperty(value="建设单位")
    @Column(name = "buildUnit", columnDefinition = ("varchar(64) COMMENT '建设单位'"))
    private String buildUnit;

    @ApiModelProperty(value="设计单位")
    @Column(name = "designUnit", columnDefinition = ("varchar(64) COMMENT '设计单位'"))
    private String designUnit;

    @ApiModelProperty(value="施工单位")
    @Column(name = "constructionUnit", columnDefinition = ("varchar(64) COMMENT '施工单位'"))
    private String constructionUnit;

    @ApiModelProperty(value="监理单位")
    @Column(name = "supervisionUnit", columnDefinition = ("varchar(64) COMMENT '监理单位'"))
    private String supervisionUnit;

    @Override
    public Object toVO() {
        return null;
    }

}
