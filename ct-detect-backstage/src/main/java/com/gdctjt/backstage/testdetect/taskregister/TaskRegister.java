package com.gdctjt.backstage.testdetect.taskregister;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.entity.BackEntity;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.constants.Constant;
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
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * @author houxiaohui
 * @date 2022/8/16 12:03
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_task_register")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_task_register set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_task_register set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class TaskRegister extends BackEntity
{
    @ApiModelProperty(value="项目登记Id")
    @Column(columnDefinition = ("varchar(64) COMMENT '项目登记Id'"))
    private String projectId;

    @ApiModelProperty(value="项目登记的工程名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '工程名称'"))
    private String projectName;

    @NotBlank
    @ApiModelProperty(value="任务名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '任务名称'"))
    private String taskRegisterName;

    @ApiModelProperty(value = "任务数量")
    @Transient
    private Integer taskRegisterNum;

    /**T023144 新增字段**/
    @NotBlank
    @Dict("taskRegisterStatus")
    @ApiModelProperty(value="任务完成状态")
    @Column(columnDefinition = ("varchar(64) COMMENT '任务完成状态'"))
    private String status = DetectConstant.TASK_REGISTER_STATUS_NOTCOMPLETE;

    @NotBlank
    @Dict("isBridgeDetect")
    @ApiModelProperty(value="是否桥梁检测，0-否，1-是")
    @Column(columnDefinition = ("varchar(1) COMMENT '是否桥梁检测，0-否，1-是'"))
    private String isBridgeDetect = Constant.operate.YES;

    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '任务日期起始日期'"))
    @ApiModelProperty(value="任务日期起始日期")
    public Date taskDateStart;

    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '任务日期截止日期'"))
    @ApiModelProperty(value="任务日期截止日期")
    public Date taskDateEnd;

    @ApiModelProperty(value="指派记录人id")
    @Column(columnDefinition = ("varchar(64) COMMENT '指派记录人id'"))
    private String recordUserId;

    @ApiModelProperty(value="指派记录人姓名")
    @Column(columnDefinition = ("varchar(64) COMMENT '指派记录人姓名'"))
    private String recordUserName;

    @ApiModelProperty(value="指派复核人id")
    @Column(columnDefinition = ("varchar(64) COMMENT '指派复核人id'"))
    private String reviewUserId;

    @ApiModelProperty(value="指派复核人姓名")
    @Column(columnDefinition = ("varchar(64) COMMENT '指派复核人姓名'"))
    private String reviewUserName;

    @NotBlank
    @ApiModelProperty(value = "指派检测人ids")
    @Column(columnDefinition = ("text COMMENT '指派检测人ids'"))
    private String userIds;

    @NotBlank
    @ApiModelProperty(value = "指派检测人姓名")
    @Column(columnDefinition = ("text COMMENT '指派检测人姓名'"))
    private String userNames;

    @Transient
    @ApiModelProperty(value = "桥梁基本信息VO")
    BridgeInfoVO bridgeInfoVO;
    /*******************/
}
