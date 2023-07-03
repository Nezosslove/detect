package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_QueryDevInfo NET_QUERY_PTZ_CURRENT_FOV_VALUE 类型接口输入参数
 * @date 2022/09/22 15:28:44
 */
public class NET_IN_PTZ_CURRENT_FOV_VALUE extends DHNetSDK.SdkStructure {
	/**
	 * 结构体大小
	 */
	public int dwSize;
	/**
	 * 通道号
	 */
	public int nChannel;

	public NET_IN_PTZ_CURRENT_FOV_VALUE() {
		this.dwSize = this.size();
	}
}