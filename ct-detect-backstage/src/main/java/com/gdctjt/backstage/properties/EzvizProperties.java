package com.gdctjt.backstage.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 萤石对接接口配置类
 * @author yeguanhong
 * @date 2022-05-18 14:09:51
 */
@Data
@Component
@ConfigurationProperties(prefix = "ezviz")
public class EzvizProperties {

    /**
     * 获取海康摄像头accessToken参数：appKey
     */
    private String appKey;

    /**
     * 获取海康摄像头accessToken参数：appSecret
     */
    private String appSecret;

    /**
     * 获取accessToken接口url
     */
    private String tokenUrl;

    /**
     * 获取摄像头播放地址接口url
     */
    private String cameraLiveUrl;

}
