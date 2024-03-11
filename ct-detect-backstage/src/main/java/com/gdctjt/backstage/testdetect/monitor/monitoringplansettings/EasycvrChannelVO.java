
package com.gdctjt.backstage.testdetect.monitor.monitoringplansettings;

import java.util.List;

import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 设备名称
 * @author: xiaoqiang
 * @date: 2024年1月26日 上午10:19:11
 */
@Data
public class EasycvrChannelVO
{
    @ApiModelProperty(value="所属设备id")
    private String parentDeviceID;
    
    @ApiModelProperty(value="所属设备名称")
    private String parentDeviceName;
    
    /**
     * 通道
     */
    private List<Channel> channelList;
}
