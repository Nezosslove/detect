package com.gdctjt.backstage.testdetect.monitormanager;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BackEntity;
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
 * 监控设备管理
 * @author leiyunhong
 * @date 2023-02-21 09:10:16
 */
@Entity
@Data
@ApiModel("监控设备管理")
@Table(name = "bs_monitor_manager")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_monitor_manager set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_monitor_manager set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class MonitorManager extends BackEntity
{
    @ApiModelProperty(value = "机构Id")
    @Column(columnDefinition = ("varchar(36) COMMENT '机构Id'"))
    private String deptId;

    @ApiModelProperty(value = "机构名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '机构名称'"))
    private String deptName;

    @ApiModelProperty(value = "设备名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '设备名称'"))
    private String name;

    @ApiModelProperty(value = "设备编码")
    @Column(columnDefinition = ("varchar(255) COMMENT '设备编码'"))
    private String code;

    @ApiModelProperty(value = "设备连接地址")
    @Column(columnDefinition = ("varchar(255) COMMENT '设备连接地址'"))
    private String location;
}
