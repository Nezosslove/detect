package com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject;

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
import javax.persistence.Transient;

/**
 * 通道管理关联的监控对象
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("通道管理关联的监控对象")
@Table(name = "bs_monitoring_object")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_monitoring_object set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_monitoring_object set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class MonitoringObject extends BackEntity
{
    @ApiModelProperty(value = "通道管理id")
    @Column(columnDefinition = ("varchar(36) COMMENT '通道管理id'"))
    private String channelManagerId;

    @Transient
    @ApiModelProperty(value = "监控对象名称")
    private String instrumentName;
	
    @ApiModelProperty(value = "监控对象id")
    @Column(columnDefinition = ("varchar(36) COMMENT '监控对象id'"))
    private String instrumentId;
}
