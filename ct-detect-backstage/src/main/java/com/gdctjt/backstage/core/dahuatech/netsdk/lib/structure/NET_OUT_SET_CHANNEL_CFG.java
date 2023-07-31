package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @version 1.0
 * @description {@link DHNetSDK#CLIENT_SetChannelCfg}的出参
 * @date 2020/11/07
 */
public class NET_OUT_SET_CHANNEL_CFG extends DHNetSDK.SdkStructure {

	// 结构体大小
	public int dwSize;

	public NET_OUT_SET_CHANNEL_CFG() {
		this.dwSize = this.size();
	}

}
