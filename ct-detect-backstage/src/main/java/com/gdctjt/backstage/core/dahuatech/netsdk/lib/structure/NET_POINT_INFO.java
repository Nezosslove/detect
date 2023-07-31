package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;


/**
 *
 * 
 * @author ： 260611
 * @since ： Created in 2021/10/19 19:35
 */
public class NET_POINT_INFO extends DHNetSDK.SdkStructure {

    /**
     *  主相机标定点
     */
    public DHNetSDK.DH_POINT stuMasterPoint = new DHNetSDK.DH_POINT();

    /**
     *  从相机(球机)标定点
     */
    public DHNetSDK.DH_POINT stuSlavePoint = new DHNetSDK.DH_POINT();

    /**
     *  保留字段
     */
    public byte					byReserved[] = new byte[256];

}