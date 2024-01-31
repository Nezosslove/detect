package com.gdctjt.backstage.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * WVP网络平台API配置类
 * @author leiyunhong
 * @date 2022-10-13 11:28:42
 */
@Data
@Component
@ConfigurationProperties(prefix = "easycvrconfig")
public class EasycvrPropertier
{
    /**
     * 地址
     */
    private String address;
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码（需要32位md5加密）
     */
    private String password;
    /**
     * 媒体服务器id
     */
    private String mediaServerId;
    /**
     * 媒体服务器内网地址
     */
    private String mediaServerIntranetAddress;
    /**
     * 媒体服务器公网地址
     */
    private String mediaServerPublicAddress;
    /**
     * 登录api
     */
    private String loginApi;
    /**
     * 获取设备列表
     */
    private String devicesconfigApi;
    /**
     * 获取通道列表
     */
    private String channelsconfigApi;
    /**
     * 获取设备通道直播链接
     */
    private String channelstreamApi;
    /**
     * 分组列表
     */
    private String labellistApi;
    /**
     * 分组下设备包含的通道
     */
    private String labeldeviceowninfoApi;
    /**
     * 分组包含的下级分组和设备
     */
    private String labelowninfoApi;
    /**
     * 按日查询通道录像（云端/设备）
     */
    private String querydailyApi;
    /**
     * 获取设备录像回看流地址
     */
    private String playbackApi;
    /**
     * 获取通道Gps信息
     */
    private String gpsApi;
    /**
     * 获取搜索树信息
     */
    private String searchApi;
    /**
     * 关闭
     */
    private String stopchannelstreamApi;
    /**
     * 云台控制
     */
    private String ptzcontrolstreamApi;
    /**
     * 获取预置位列表
     */
    private String onvifgetpresetlistApi;
    /**
     * 跳转到预置位
     */
    private String onvifgotopresetApi;
    /**
     * 语音喊话
     */
    private String talkApi;
    /**
     * 获取通道快照地址
     */
    private String getsnapurlApi;
    /**
     * 下载设备录像文件
     */
    private String downloaddevicerecordApi;
    /**
     * 录像回看控制
     */
    private String playbackControlApi;
}
