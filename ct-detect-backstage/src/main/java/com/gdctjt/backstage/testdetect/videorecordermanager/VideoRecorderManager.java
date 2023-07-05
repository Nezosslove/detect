package com.gdctjt.backstage.testdetect.videorecordermanager;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BackEntity;
import com.gdctjt.core.model.ZtreeEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("录像机管理")
@Table(name = "bs_video_recorder_manager")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_video_recorder_manager set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_video_recorder_manager set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class VideoRecorderManager extends BackEntity
{
	@NotBlank
    @ApiModelProperty(value = "场所id")
    @Column(columnDefinition = ("varchar(64) COMMENT '场所id'"))
    private String laboratoryManagerId;

	@NotBlank
    @ApiModelProperty(value = "场所名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '场所名称'"))
    private String laboratoryManagerName;

	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "录像机名称")
    @Column(columnDefinition = ("varchar(50) COMMENT '录像机名称'"))
    private String name;

	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "ip地址")
    @Column(columnDefinition = ("varchar(50) COMMENT 'ip地址'"))
    private String ip;

	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "RTSP端口")
    @Column(columnDefinition = ("varchar(50) COMMENT 'RTSP端口'"))
    private String rtspPort;
	
	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "http端口")
    @Column(columnDefinition = ("varchar(50) COMMENT 'http端口'"))
    private String port;
	
	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "TCP端口")
    @Column(columnDefinition = ("varchar(50) COMMENT 'TCP端口'"))
    private String devicePort;
    
	@NotBlank
    @Dict(value = "codeStream")
    @ApiModelProperty(value = "码流")
    @Column(columnDefinition = ("varchar(2) COMMENT '码流'"))
    private String codeStream;
    
	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "用户名")
    @Column(columnDefinition = ("varchar(50) COMMENT '用户名'"))
    private String userName;
    
	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "密码")
    @Column(columnDefinition = ("varchar(50) COMMENT '密码'"))
    private String password;
	
	@Dict(value = "brandModel")
    @Length(max = 50)
    @ApiModelProperty(value = "品牌:海康，大华")
    @Column(columnDefinition = ("varchar(50) COMMENT '品牌:海康，大华'"))
    private String brandModel;
    
    @Length(max = 50)
    @ApiModelProperty(value = "型号")
    @Column(columnDefinition = ("varchar(50) COMMENT '型号'"))
    private String modelNumber;
    
    @Length(max = 50)
    @ApiModelProperty(value = "设备序列号")
    @Column(columnDefinition = ("varchar(50) COMMENT '设备序列号'"))
    private String equipmentSerialNumber;
    
	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '购买日期'"))
	@ApiModelProperty(value="购买日期")
	public LocalDate buyDate;
	
	@NotBlank
    @ApiModelProperty(value = "用于外业监控,1开0关，默认0")
    @Column(columnDefinition = ("varchar(1) COMMENT '用于外业监控,1开0关，默认0'"))
    private String isOutMonitor = Constant.entity.NO;
	
    @ApiModelProperty(value = "是否在线，1是0否")
	@Column(columnDefinition = ("varchar(1) COMMENT '是否在线，1是0否'"))
    private String isOnline;
	
	@Transient
    @ApiModelProperty(value = "总的通道数")
    private Integer channelNum;
	
	@Transient
    @ApiModelProperty(value = "通道在线数")
    private Integer channelOlineNum;
	
	@Transient
    @ApiModelProperty(value = "监控对象id")
	private List<ChannelManager> channelManagerList;
	
	
	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(Constant.operate.ROOT);
		ztree.setParentIds(Constant.operate.ROOT);
		ztree.setText(getName());
		ztree.setIconSkin("id card");
		ztree.setType("VideoRecorderManager");
		return ztree;
	}
}
