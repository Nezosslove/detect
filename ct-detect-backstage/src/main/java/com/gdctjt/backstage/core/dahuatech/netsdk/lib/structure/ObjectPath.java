package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
/**
 * @author 251823
 * @description 图路径对象
 * @date 2021/02/23
 */
public class ObjectPath extends DHNetSDK.SdkStructure {
	/**
	 *  路径字节数组
	 */
	public byte[] objectPath = new byte[DHNetSDK.MAX_PATH];

}
