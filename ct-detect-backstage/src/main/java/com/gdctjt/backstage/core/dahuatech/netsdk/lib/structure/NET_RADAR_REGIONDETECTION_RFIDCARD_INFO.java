package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 雷达区域检测事件的RFID卡片信息
 * @date 2021/07/21
 */
public class NET_RADAR_REGIONDETECTION_RFIDCARD_INFO extends DHNetSDK.SdkStructure{
	/**
     *  卡片ID
     */
    public byte[] szCardID = new byte[24];

    /**
     *  保留字节
     */
    public byte[] byReserved = new byte[256];

}
