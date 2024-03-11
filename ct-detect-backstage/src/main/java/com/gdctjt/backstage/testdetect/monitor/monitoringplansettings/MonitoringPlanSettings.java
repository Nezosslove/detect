
package com.gdctjt.backstage.testdetect.monitor.monitoringplansettings;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.model.BackEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName: MonitoringPlanSettings
 * @Description: 监控平面图设置
 * @author durenniu
 * @date 2023-05-17 04:32:57
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("监控平面图设置")
@Table(name = "bs_monitoring_plan_settings")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_monitoring_plan_settings set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_monitoring_plan_settings set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class MonitoringPlanSettings extends BackEntity
{

	@ApiModelProperty(value = "场所id")
    @Column(columnDefinition = ("varchar(36) COMMENT '场所id'"))
    private String laboratoryManagerId;
	
	@ApiModelProperty(value = "楼层区域id")
    @Column(columnDefinition = ("varchar(36) COMMENT '楼层区域id'"))
    private String floorAreaSettingId;
	
    @ApiModelProperty(value = "录像机管理id")
    @Column(columnDefinition = ("varchar(36) COMMENT '录像机管理id'"))
    private String videoRecorderManagerId;
    
    @ApiModelProperty(value = "录像机名称")
    @Transient
    private String videoRecorderManagerName;
	
    @ApiModelProperty(value = "录像机通道id")
    @Column(columnDefinition = ("varchar(36) COMMENT '录像机通道id'"))
    private String channelId;
    
    @ApiModelProperty(value = "easyCVR通道id")
    @Column(columnDefinition = ("varchar(64) COMMENT 'easyCVR通道id'"))
    private String easycvrChannelId;
    
    @ApiModelProperty(value = "录像机通道名称/easyCVR通道名称")
    @Transient
    private String channelName;
    
	@ApiModelProperty(value = "x坐标值")
	@Column(name = "x", columnDefinition = ("varchar(255) COMMENT 'x坐标值'"))
	private String x;
	
	@ApiModelProperty(value = "y坐标值")
	@Column(name = "y", columnDefinition = ("varchar(255) COMMENT 'y坐标值'"))
	private String y;
	
	@ApiModelProperty(value = "是否在线，1是0否")
	@Transient
    private String isOnline;
    
	@ApiModelProperty(value = "通道管理")
	@Transient
	private ChannelManager channelManager;
	
	@ApiModelProperty(value = "esaycvr通道")
	@Transient
	private Channel easycvrChannel;
	
}
