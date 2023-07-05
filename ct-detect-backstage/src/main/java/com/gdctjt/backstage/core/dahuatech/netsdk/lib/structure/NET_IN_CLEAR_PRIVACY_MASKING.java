package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_ClearPrivacyMasking 输入参数
 * @date 2022/07/21 17:20:39
 */
public class NET_IN_CLEAR_PRIVACY_MASKING extends DHNetSDK.SdkStructure {
	/**
	 * 结构体大小
	 */
	public int dwSize;
	/**
	 * 通道号
	 */
	public int nChannel;

	public NET_IN_CLEAR_PRIVACY_MASKING() {
		this.dwSize = this.size();
	}
}