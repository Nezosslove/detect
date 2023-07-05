package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 拥挤人群列表
 * @date 2022/01/07
 */
public class NET_GETSUMMARY_CROWD_LIST_INFO extends DHNetSDK.SdkStructure{
    /**
     *  拥挤人群中心点坐标
     */
    public DHNetSDK.NET_POINT stuCenter;

    /**
     *  半径
     */
    public int nRadius;

    /**
     *  保留字节
     */
    public byte[] szReserved = new byte[1024];
}
