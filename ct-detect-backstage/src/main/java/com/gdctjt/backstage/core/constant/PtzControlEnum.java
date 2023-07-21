package com.gdctjt.backstage.core.constant;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.hikvision.netsdk.HCNetSDK;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 云台控制枚举
 * @author leiyunhong
 * @date 2023-07-11 12:12:22
 */
public enum PtzControlEnum
{
    UP("上", HCNetSDK.TILT_UP, DHNetSDK.NET_PTZ_ControlType.NET_PTZ_UP_CONTROL),
    DOWN("下", HCNetSDK.TILT_DOWN, DHNetSDK.NET_PTZ_ControlType.NET_PTZ_DOWN_CONTROL),
    LEFT("左", HCNetSDK.PAN_LEFT, DHNetSDK.NET_PTZ_ControlType.NET_PTZ_LEFT_CONTROL),
    RIGHT("右", HCNetSDK.PAN_RIGHT, DHNetSDK.NET_PTZ_ControlType.NET_PTZ_RIGHT_CONTROL),
    UP_LEFT("左上", HCNetSDK.UP_LEFT, DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_LEFTTOP),
    UP_RIGHT("右上", HCNetSDK.UP_RIGHT, DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_RIGHTTOP),
    DOWN_LEFT("左下", HCNetSDK.DOWN_LEFT, DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_LEFTDOWN),
    DOWN_RIGHT("右下", HCNetSDK.DOWN_RIGHT, DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_RIGHTDOWN),
    AUTO("自动", HCNetSDK.PAN_AUTO, DHNetSDK.NET_EXTPTZ_ControlType.NET_EXTPTZ_STARTPANCRUISE)
    ;

    PtzControlEnum(String value, Integer hkCommand, Integer dhCommand)
    {
        this.value = value;
        this.hkCommand = hkCommand;
        this.dhCommand = dhCommand;
    }

    private String value;
    private Integer hkCommand;
    private Integer dhCommand;

    /**
     * 查询云台控制指令
     * @author leiyunhong
     * @date 2023-07-11 14:04:20
     * @param type 设备类型
     * @param value 操作
     */
    public static Integer getCommand(String type, String value)
    {
        Map<String, PtzControlEnum> enumMap = Arrays.stream(PtzControlEnum.values()).collect(Collectors.toMap(PtzControlEnum::getValue, a -> a));
        if (enumMap.containsKey(value))
        {
            if (VideoRecorderManagerConstant.DIC_BRAND_MODEL_DH.equals(type))
            {
                return enumMap.get(value).getDhCommand();
            }
            else
            {
                return enumMap.get(value).getHkCommand();
            }
        }
        return null;
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String value)
    {
        this.value = value;
    }

    public Integer getHkCommand()
    {
        return hkCommand;
    }

    public void setHkCommand(Integer hkCommand)
    {
        this.hkCommand = hkCommand;
    }

    public Integer getDhCommand()
    {
        return dhCommand;
    }

    public void setDhCommand(Integer dhCommand)
    {
        this.dhCommand = dhCommand;
    }
}
