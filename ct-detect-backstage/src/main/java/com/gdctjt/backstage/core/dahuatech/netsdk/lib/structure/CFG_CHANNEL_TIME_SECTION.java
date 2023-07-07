package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 网络存储服务器配置
 * @date 2022/09/08 19:33:10
 */
public class CFG_CHANNEL_TIME_SECTION extends DHNetSDK.SdkStructure {
	/**
	 * 存储时间段
	 */
	public DHNetSDK.CFG_TIME_SECTION[] stuTimeSection = new DHNetSDK.CFG_TIME_SECTION[7 * 2];

	public CFG_CHANNEL_TIME_SECTION() {
		for (int i = 0; i < stuTimeSection.length; i++) {
			stuTimeSection[i] = new DHNetSDK.CFG_TIME_SECTION();
		}
	}
}