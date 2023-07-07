package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
/**
 * @author 251823
 * @version 1.0
 * @description {@link DHNetSDK#CLIENT_GetCameraCfg}的出参
 * @date 2020/11/06
 */
public class NET_OUT_GET_CAMERA_CFG extends DHNetSDK.SdkStructure {

	// 结构体大小
	public int dwSize;

	// 相机编号
	public int nCameraNo;

	// 相机的信息
	public NET_CAMERA_CFG_INFO stuCameraInfo;

	public NET_OUT_GET_CAMERA_CFG() {
		this.dwSize = this.size();
	}

}
