package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_GetDeviceAllInfo 输入结构体
 * @date 2021/01/20
 */
public class NET_IN_GET_DEVICE_AII_INFO extends DHNetSDK.SdkStructure{
	/**
     * 赋值为结构体大小
     */
    public int dwSize;
    
    public NET_IN_GET_DEVICE_AII_INFO(){
        this.dwSize=size();
    }

}
