package com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory;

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
import java.util.Date;

/**
 * 桥梁检测评定历史
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_bridge_detect_history")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_bridge_detect_history set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_bridge_detect_history set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BridgeDetectHistory extends DetectEntity
{
    @ApiModelProperty(value="桥梁基本信息id")
    @Column(name = "bridgeInfoId", columnDefinition = ("varchar(64) COMMENT '桥梁基本信息id'"))
    private String bridgeInfoId;

    @ApiModelProperty(value="评定时间")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(name = "evaluateDate", columnDefinition = ("datetime COMMENT '评定时间'"))
    public Date evaluateDate;

    @ApiModelProperty(value="检测类别")
    @Column(name = "detectType", columnDefinition = ("varchar(64) COMMENT '检测类别'"))
    private String detectType;

    @ApiModelProperty(value="桥梁技术状况评定结果/特殊检查结论")
    @Column(name = "bridgeEvaluateResult", columnDefinition = ("varchar(64) COMMENT '桥梁技术状况评定结果/特殊检查结论'"))
    private String bridgeEvaluateResult;

    @ApiModelProperty(value="处治对策")
    @Column(name = "treatmentStrategy", columnDefinition = ("varchar(64) COMMENT '处治对策'"))
    private String treatmentStrategy;

    @ApiModelProperty(value="下次检测时间")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(name = "nextDetectDate", columnDefinition = ("datetime COMMENT '下次检测时间'"))
    public Date nextDetectDate;

    @Override
    public Object toVO() {
        return null;
    }

}
