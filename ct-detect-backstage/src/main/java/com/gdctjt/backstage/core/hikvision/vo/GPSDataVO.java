package com.gdctjt.backstage.core.hikvision.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @ClassName: GPSDataVO
 * @Description: 摄像机GPS定位数据实体
 * @author durenniu
 * @date 2023-05-22 10:40:15
 */
@Data
@ApiModel
@AllArgsConstructor
public class GPSDataVO
{
    @ApiModelProperty(value="设备IP.")
    private String ipAddress;

    @ApiModelProperty(value="时间")
    private String dateTime;

    @ApiModelProperty(value="设备标识")
    private String deviceId;

    @ApiModelProperty(value="设备通道")
    private String channelId;
    
    @ApiModelProperty(value="经度")
    private String longitude;
    
    @ApiModelProperty(value="经度方位")
    private String divisionEW;
    
    @ApiModelProperty(value="纬度")
    private String latitude;
    
    @ApiModelProperty(value="纬度方位")
    private String divisionNS;
    
    
}