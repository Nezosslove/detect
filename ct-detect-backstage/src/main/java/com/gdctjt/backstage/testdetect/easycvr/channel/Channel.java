package com.gdctjt.backstage.testdetect.easycvr.channel;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
import com.gdctjt.core.annotation.Dict;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

/**
 * easycvr通道信息
 * @author qianxinghui
 * @date 2023/3/2 12:03
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_easycvr_channel")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_easycvr_channel set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_easycvr_channel set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class Channel extends BackEntity
{

    /**
     * 通道号
     */
    @ApiModelProperty(value="通道号")
    @Column(name = "channelID", columnDefinition = ("varchar(200) COMMENT '通道号'"))
    private String channelID;
    /**
     * 通道接入类型
     */
    @ApiModelProperty(value="通道接入类型")
    @Column(name = "channelType", columnDefinition = ("varchar(50) COMMENT '通道接入类型'"))
    private String channelType;
    /**
     * 是否启用
     */
    @ApiModelProperty(value="是否启用")
    @Column(name = "enable", columnDefinition = ("varchar(50) COMMENT '是否启用'"))
    private String enable;
    /**
     * 按需直播
     */
    @ApiModelProperty(value="按需直播")
    @Column(name = "onDemand", columnDefinition = ("varchar(50) COMMENT '按需直播'"))
    private String onDemand;
    /**
     * 通道名称
     */
    @ApiModelProperty(value="通道名称")
    @Column(name = "name", columnDefinition = ("varchar(200) COMMENT '通道名称'"))
    private String name;
    /**
     * 通道IP
     */
    @ApiModelProperty(value="通道IP")
    @Column(name = "ip", columnDefinition = ("varchar(100) COMMENT '通道IP'"))
    private String ip;
    /**
     * 通道端口
     */
    @ApiModelProperty(value="通道端口")
    @Column(name = "port", columnDefinition = ("varchar(50) COMMENT '通道端口'"))
    private String port;
    /**
     * 用户名
     */
    @ApiModelProperty(value="用户名")
    @Column(name = "userName", columnDefinition = ("varchar(200) COMMENT '用户名'"))
    private String userName;
    /**
     * 密码
     */
    @ApiModelProperty(value="密码")
    @Column(name = "password", columnDefinition = ("varchar(200) COMMENT '密码'"))
    private String password;
    /**
     * 国标设备id
     */
    @ApiModelProperty(value="国标设备id")
    @Column(name = "gBDeviceID", columnDefinition = ("varchar(200) COMMENT '国标设备id'"))
    private String gBDeviceID;
    /**
     * 国标通道id
     */
    @ApiModelProperty(value="国标通道id")
    @Column(name = "gBChannelID", columnDefinition = ("varchar(200) COMMENT '国标通道id'"))
    private String gBChannelID;
    /**
     * 自定义经度
     */
    @ApiModelProperty(value="自定义经度")
    @Column(name = "gpsLongitude", columnDefinition = ("varchar(200) COMMENT '自定义经度'"))
    private String gpsLongitude;
    /**
     * 自定义纬度
     */
    @ApiModelProperty(value="自定义纬度")
    @Column(name = "gpsLatitude", columnDefinition = ("varchar(200) COMMENT '自定义纬度'"))
    private String gpsLatitude;
    /**
     * GB设备上报经度
     */
    @ApiModelProperty(value="GB设备上报经度")
    @Column(name = "longitude", columnDefinition = ("varchar(200) COMMENT 'GB设备上报经度'"))
    private String longitude;
    /**
     * GB设备上报纬度
     */
    @ApiModelProperty(value="GB设备上报纬度")
    @Column(name = "latitude", columnDefinition = ("varchar(200) COMMENT 'GB设备上报纬度'"))
    private String latitude;
    /**
     * 快照地址
     */
    @ApiModelProperty(value="快照地址")
    @Column(name = "snapUrl", columnDefinition = ("varchar(500) COMMENT '快照地址'"))
    private String snapUrl;
    /**
     * rtsp协议接入的地址
     */
    @ApiModelProperty(value="rtsp协议接入的地址")
    @Column(name = "rtspUrl", columnDefinition = ("varchar(500) COMMENT 'rtsp协议接入的地址'"))
    private String rtspUrl;
    /**
     * 传输协议
     */
    @ApiModelProperty(value="传输协议")
    @Column(name = "transport", columnDefinition = ("varchar(100) COMMENT '传输协议'"))
    private String transport;
    /**
     * 开启录像
     */
    @ApiModelProperty(value="开启录像")
    @Column(name = "enableRecord", columnDefinition = ("varchar(50) COMMENT '开启录像'"))
    private String enableRecord;
    /**
     * 开启音频
     */
    @ApiModelProperty(value="开启音频")
    @Column(name = "enableAudio", columnDefinition = ("varchar(50) COMMENT '开启音频'"))
    private String enableAudio;
    /**
     * 开启cdn
     */
    @ApiModelProperty(value="开启cdn")
    @Column(name = "enableCdn", columnDefinition = ("varchar(50) COMMENT '开启cdn'"))
    private String enableCdn;
    /**
     * 所属设备id
     */
    @ApiModelProperty(value="所属设备id")
    @Column(name = "parentDeviceID", columnDefinition = ("varchar(255) COMMENT '所属设备id'"))
    private String parentDeviceID;
    /**
     * 所属设备id
     */
    @ApiModelProperty(value="所属设备名称")
    @Column(name = "parentDeviceName", columnDefinition = ("varchar(255) COMMENT '所属设备名称'"))
    private String parentDeviceName;
    /**
     * 是否在线
     */
    @Dict("online")
    @ApiModelProperty(value="是否在线")
    @Column(name = "online", columnDefinition = ("varchar(255) COMMENT '是否在线'"))
    private String online;
    /**
     * 是否外业监控
     */
    @Dict("isField")
    @ApiModelProperty(value="是否外业监控")
    @Column(name = "isField", columnDefinition = ("varchar(255) COMMENT '是否外业监控'"))
    private String isField;
    /**
     * 监控对象
     */
    @ApiModelProperty(value="监控对象")
    @Column(name = "monitorObject", columnDefinition = ("text COMMENT '监控对象'"))
    private String monitorObject;

    /**
     * 监控对象
     */
    @ApiModelProperty(value="监控对象")
    @Column(name = "monitorObjectId", columnDefinition = ("text COMMENT '监控对象id'"))
    private String monitorObjectId;

    @Column(name = "exitBy", columnDefinition = ("varchar(255) COMMENT '编辑人'"))
    @ApiModelProperty(value="编辑人")
    public String exitBy;

    /**
     * 创建日期.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "exitDate", columnDefinition = ("datetime COMMENT '编辑人.'"))
    public Date exitDate;
    /**
     * 通道号ID，用于排序
     */
    @Transient
    private Long sortChannelId;
    /**
     * 设备ID，用于排序
     */
    @Transient
    private Long sortParentDeviceId;
    
    /**
     * 是否被使用
     */
    @Transient
    private String isUsed;

}
