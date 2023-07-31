package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description CLIENT_SmokeRemoteReboot 入参
 * @date 2022/07/26 10:52:50
 */
public class NET_IN_SMOKE_REMOTE_REBOOT_INFO extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;
    /**
     * 通道号
     */
    public int nChannel;

    public NET_IN_SMOKE_REMOTE_REBOOT_INFO() {
        this.dwSize = this.size();
    }
}