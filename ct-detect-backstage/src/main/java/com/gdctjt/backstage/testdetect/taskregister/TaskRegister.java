package com.gdctjt.backstage.testdetect.taskregister;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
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
}
