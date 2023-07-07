package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description  网络模式字符串对应字节数组
 * @date 2021/09/17
 */
public class SupportedModeByteArr extends DHNetSDK.SdkStructure{
	/**
	 *  网络模式字符串对应字节数组
	 */
	public byte[] supportedModeByteArr = new byte[DHNetSDK.NET_MAX_MODE_LEN];
}
