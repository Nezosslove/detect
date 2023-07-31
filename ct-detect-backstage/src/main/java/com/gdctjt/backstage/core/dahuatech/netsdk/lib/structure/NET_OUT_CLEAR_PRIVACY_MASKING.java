package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_ClearPrivacyMasking 输出参数
 * @date 2022/07/21 17:20:52
 */
public class NET_OUT_CLEAR_PRIVACY_MASKING extends DHNetSDK.SdkStructure {
	/**
	 * 结构体大小
	 */
	public int dwSize;

	public NET_OUT_CLEAR_PRIVACY_MASKING() {
		this.dwSize = this.size();
	}
}