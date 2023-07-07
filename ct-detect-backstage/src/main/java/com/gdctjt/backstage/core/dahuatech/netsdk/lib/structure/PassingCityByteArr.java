package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description  城市名字符串对应字节数组
 * @date 2021/08/15
 */
public class PassingCityByteArr extends DHNetSDK.SdkStructure{
	/**
	 *  城市名字符串对应字节数组
	 */
	public byte[] passingCityByteArr = new byte[128];

}
