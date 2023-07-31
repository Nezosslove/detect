package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_GetDeviceEthBandInfo 接口入参
 * @date 2022/05/30 14:45:46
 */
public class NET_IN_GET_DEVICE_ETH_BAND_INFO extends DHNetSDK.SdkStructure {
	/**
	 * 结构体大小
	 */
	public int dwSize;

	public NET_IN_GET_DEVICE_ETH_BAND_INFO() {
		this.dwSize = this.size();
	}
}