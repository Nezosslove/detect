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
@ConfigurationProperties(prefix = "wvpapiconfig")
public class WvpConfigPropertier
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
     * 根据应用名和流id获取播放地址
     * mediaServerId：媒体服务器id（ZLMediaKit配置文件config.ini）
     * app：应用名
     * stream：流id
     */
    private String videoAddressApi;
    /* 拉流代理 */
    /**
     * 创建拉流代理
     */
    private String saveApi;
    /**
     * 停用拉流代理
     */
    private String stopApi;
    /**
     * 启用拉流代理
     */
    private String startApi;
    /**
     * 删除拉流代理
     */
    private String delApi;
    /**
     * 查询拉流代理列表
     */
    private String listApi;
}
