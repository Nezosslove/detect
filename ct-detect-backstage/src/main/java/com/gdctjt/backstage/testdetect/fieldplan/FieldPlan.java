package com.gdctjt.backstage.testdetect.fieldplan;

import java.util.Date;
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
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.model.BackEntity;

import cn.hutool.core.collection.CollectionUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName: FieldPlan
 * @Description: 外业计划
 * @author durenniu
 * @date 2023-05-17 11:28:04
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("外业计划")
@Table(name = "bs_field_plan")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_field_plan set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_field_plan set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class FieldPlan extends BackEntity
{

	@NotBlank
    @Length(max = 50)
    @ApiModelProperty(value = "外检项目名称")
    @Column(columnDefinition = ("varchar(50) COMMENT '外检项目名称'"))
    private String name;
	
	@NotBlank
    @ApiModelProperty(value = "所属机构Id")
    @Column(columnDefinition = ("varchar(36) COMMENT '所属机构Id'"))
    private String deptId;

	@NotBlank
    @ApiModelProperty(value = "所属机构名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '所属机构名称'"))
    private String deptName;
	
	@NotBlank
	@Length(max = 50)
    @ApiModelProperty(value = "负责人")
    @Column(columnDefinition = ("varchar(50) COMMENT '负责人'"))
    private String principal;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm")
    @Column(columnDefinition = ("datetime COMMENT '计划开始时间'"))
    @ApiModelProperty(value="计划开始时间")
    public Date planStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm")
    @Column(columnDefinition = ("datetime COMMENT '计划截止时间'"))
    @ApiModelProperty(value="计划截止时间")
    public Date planEndDate;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm")
    @Column(columnDefinition = ("datetime COMMENT '实际开始时间'"))
    @ApiModelProperty(value="实际开始时间")
    public Date realStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm")
    @Column(columnDefinition = ("datetime COMMENT '实际截止时间'"))
    @ApiModelProperty(value="实际截止时间")
    public Date realEndDate;
    
    @ApiModelProperty(value = "使用的监控名称")
    @Column(columnDefinition = ("varchar(500) COMMENT '使用的监控名称'"))
    private String channelName;
    
    @ApiModelProperty(value = "作业地点")
    @Column(columnDefinition = ("varchar(255) COMMENT '作业地点'"))
    private String place;
    
	@ApiModelProperty(value = "地点经度")
	@Column(name = "longitude", columnDefinition = ("varchar(255) COMMENT '地点经度'"))
	private String longitude;
	
	@ApiModelProperty(value = "地点纬度")
	@Column(name = "latitude", columnDefinition = ("varchar(255) COMMENT '地点纬度'"))
	private String latitude;
    
    @ApiModelProperty(value = "附件")
    @Column(columnDefinition = ("varchar(64) COMMENT '附件'"))
    private String sessionId;
    
    @Transient
    private String channelId;
    
    @Transient
    private String channelSize;
    
    @ApiModelProperty(value = "通道Id集合")
    @Transient
    private List<String> channelIdList;
    
    @ApiModelProperty(value = "摄像机")
    @Transient
    private List<ChannelManager> channelManagerList;
    
    @ApiModelProperty(value = "easycvr通道")
    @Transient
    private List<Channel> easycvrChannelList;

	public String getChannelId()
	{
		if(CollectionUtil.isNotEmpty(getChannelIdList())) 
		{
			this.channelId = CollectionUtil.join(getChannelIdList(), ",");
		}
		return channelId;
	}

	public void setChannelId(String channelId)
	{
		if(CollectionUtil.isNotEmpty(getChannelIdList())) 
		{
			channelId = CollectionUtil.join(getChannelIdList(), ",");
		}
		this.channelId = channelId;
	}
}
