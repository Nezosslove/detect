package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 停车位记录信息
 *
 * @author 47040
 * @since Created in 2020/11/18 14:17
 */
public class NET_PARKINGRECORD_INFO extends DHNetSDK.SdkStructure {
    /**
     * 通道号
     */
    public int nChannel;
    /**
     * 车牌号码
     */
    public byte[] szPlateNumber = new byte[64];
    /**
     * 车位号
     */
    public byte[] szParkingNo = new byte[32];
    /**
     * 保留字节
     */
    public byte[] byReserverd = new byte[512];
}
