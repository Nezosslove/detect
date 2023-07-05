package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description 设备状态数据
 * @date 2022/04/20 10:50:24
 */
public class NET_THINGS_SERVICE_CURRENTSTATUSGET_STATUS extends DHNetSDK.SdkStructure {
    /**
     * 设备ID
     */
    public byte[] szDeviceID = new byte[64];
    /**
     * 报警状态 {@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.EM_THINGS_CURRENTSTATUSGET_STATUS}
     */
    public int emStatus;
    /**
     * 保留字节
     */
    public byte[] szReserve = new byte[512];
}