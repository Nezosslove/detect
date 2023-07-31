package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BackEntity;
import com.gdctjt.core.model.ZtreeEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;

/**
 * 通道管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("通道管理")
@Table(name = "bs_channel_manager")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_channel_manager set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_channel_manager set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class ChannelManager extends BackEntity
{
	@NotBlank
    @ApiModelProperty(value = "录像机管理id")
    @Column(columnDefinition = ("varchar(36) COMMENT '录像机管理id'"))
    private String videoRecorderManagerId;
	
	@NotBlank
	@Length(max = 36)
    @ApiModelProperty(value = "通道号")
    @Column(columnDefinition = ("varchar(36) COMMENT '通道号'"))
    private String channelCode;

	@NotBlank
	@Length(max = 50)
    @ApiModelProperty(value = "通道名称")
    @Column(columnDefinition = ("varchar(50) COMMENT '通道名称'"))
    private String channelName;
	
	@Length(max = 50)
    @ApiModelProperty(value = "摄像机前端设备号")
    @Column(columnDefinition = ("varchar(50) COMMENT '摄像机前端设备号'"))
    private String deviceId;
	
	@Length(max = 50)
    @ApiModelProperty(value = "摄像机ip地址")
    @Column(columnDefinition = ("varchar(50) COMMENT '摄像机ip地址'"))
    private String ipAddress;
	
	@Length(max = 50)
    @ApiModelProperty(value = "摄像机用户名")
    @Column(columnDefinition = ("varchar(50) COMMENT '摄像机用户名'"))
    private String channelUserName;
    
	@Length(max = 50)
    @ApiModelProperty(value = "摄像机密码")
    @Column(columnDefinition = ("varchar(50) COMMENT '摄像机密码'"))
    private String channelPassword;
    
    @ApiModelProperty(value = "是否在线，1是0否")
	@Column(columnDefinition = ("varchar(1) COMMENT '是否在线，1是0否'"))
    private String isOnline;
    
    @ApiModelProperty(value="经度")
    @Column(columnDefinition = ("varchar(36) COMMENT '经度'"))
    private String longitude;
    
    @ApiModelProperty(value="经度方位")
    @Column(columnDefinition = ("varchar(36) COMMENT '经度方位'"))
    private String divisionEW;
    
    @ApiModelProperty(value="纬度")
    @Column(columnDefinition = ("varchar(36) COMMENT '纬度'"))
    private String latitude;
    
    @ApiModelProperty(value="纬度方位")
    @Column(columnDefinition = ("varchar(36) COMMENT '纬度方位'"))
    private String divisionNS;
	
	@Transient
    @ApiModelProperty(value = "监控对象id")
	private List<String> instrumentIdList;
	
	@Transient
    @ApiModelProperty(value = "监控对象，用于列表显示")
    private String instrumentName;
	
	@Transient
    @ApiModelProperty(value = "通道名称")
    private String videoName;
	
	@Transient
    @ApiModelProperty(value = "ip地址")
    private String ip;

	@Transient
    @ApiModelProperty(value = "RTSP端口")
    private String rtspPort;
	
	@Transient
    @ApiModelProperty(value = "http端口")
    private String port;
	
	@Transient
    @ApiModelProperty(value = "tcp端口")
    private String devicePort;
    
	@Transient
    @ApiModelProperty(value = "码流")
    private String codeStream;
    
	@Transient
    @ApiModelProperty(value = "用户名")
    private String userName;
    
	@Transient
    @ApiModelProperty(value = "密码")
    private String password;
	
	@Transient
    @ApiModelProperty(value = "是否被使用，1是0否")
    private String isUsed = Constant.operate.No;
	
	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getVideoRecorderManagerId());
		ztree.setParentIds(getVideoRecorderManagerId());
		ztree.setText(getChannelName());
		ztree.setCode(getChannelCode());
		ztree.setIconSkin("id card");
		ztree.setType("ChannelManager");
		return ztree;
	}
}
