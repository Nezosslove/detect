package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author ： 260611
 * @description ： CLIENT_SetRadarRFIDMode接口出参
 * @since ： Created in 2022/02/11 10:22
 */

public class NET_OUT_RADAR_SET_RFID_MODE extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_RADAR_SET_RFID_MODE() {
        this.dwSize = this.size();
    }
}