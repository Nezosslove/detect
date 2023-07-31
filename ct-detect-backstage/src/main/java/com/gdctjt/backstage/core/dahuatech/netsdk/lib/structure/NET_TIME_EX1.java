package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 时间拓展结构体
 * @date 2020/9/10
 */
public class NET_TIME_EX1 extends DHNetSDK.SdkStructure {
    /**
     * 时
     */
    public int dwHour;
    /**
     * 分
     */
    public int dwMinute;
    /**
     * 秒
     */
    public int dwSecond;

    public String toTime() {
        return dwHour + ":" + dwMinute + ":" + dwSecond;
    }
}
