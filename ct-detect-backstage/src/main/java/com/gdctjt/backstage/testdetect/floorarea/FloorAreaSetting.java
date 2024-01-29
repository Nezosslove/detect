package com.gdctjt.backstage.testdetect.floorarea;

import java.util.List;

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
import com.gdctjt.core.model.ZtreeEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 楼层区域设置
 * @author liuxuxin
 * @date 2023-05-09 08:43:46
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("楼层区域设置")
@Table(name = "bs_floor_area_setting")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_floor_area_setting set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_floor_area_setting set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class FloorAreaSetting extends BackEntity
{
    @ApiModelProperty(value = "场所id")
    @Column(columnDefinition = ("varchar(36) COMMENT '场所id'"))
    private String laboratoryManagerId;

    @ApiModelProperty(value = "场所名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '场所名称'"))
    private String laboratoryManagerName;

    @ApiModelProperty(value = "楼层区域")
    @Column(columnDefinition = ("varchar(255) COMMENT '楼层区域'"))
    private String floorArea;

    @ApiModelProperty(value = "平面图附件id")
    @Column(columnDefinition=("varchar(255) COMMENT '平面图附件id'"))
    private String sessionId;
    
    @ApiModelProperty(value = "通道Id集合")
    @Transient
    private List<String> channelIdList;
    
    @ApiModelProperty(value = "摄像机")
    @Transient
    private List<ChannelManager> channelManagerList;
    
    @ApiModelProperty(value = "esaycvr通道")
    @Transient
    private List<Channel> channelList;
    
    public ZtreeEntity toZtree()
  	{
  		ZtreeEntity ztree = new ZtreeEntity();
  		ztree.setId(getId());
  		ztree.setParentId(getLaboratoryManagerId());
  		ztree.setParentIds(getLaboratoryManagerId());
  		ztree.setText(getFloorArea());
  		ztree.setSourceId(getSessionId());
  		ztree.setIconSkin("id card");
  		ztree.setType("FloorAreaSetting");
  		return ztree;
  	}
}
