package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
/**
 * @author 251823
 * @version 1.0
 * @description {@link DHNetSDK#CLIENT_SetCameraCfg}的出参
 * @date 2020/11/06
 */
public class NET_OUT_SET_CAMERA_CFG extends DHNetSDK.SdkStructure{
	
	// 结构体大小
	public int dwSize;	   

    public NET_OUT_SET_CAMERA_CFG() {
	   this.dwSize = this.size();
	}

}
