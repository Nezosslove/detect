package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 字符串字节数组对象(长度16)
 * @date 2021/01/13
 */
public class StringByteArrSixteen extends DHNetSDK.SdkStructure{
	/**
	 * 二维数组内字符串对应字节数组
	 */
	public byte[] data = new byte[DHNetSDK.CFG_COMMON_STRING_16];
}
