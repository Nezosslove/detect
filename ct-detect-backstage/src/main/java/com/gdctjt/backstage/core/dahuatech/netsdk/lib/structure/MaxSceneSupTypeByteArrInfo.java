package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
/**
 * @author 251823
 * @description 场景子类型字符串字节数组对象
 * @date 2021/01/13
 */
public class MaxSceneSupTypeByteArrInfo extends DHNetSDK.SdkStructure{
	/**
	 * 二维数组内字符串对应字节数组
	 */
	public byte[] sceneSupType = new byte[DHNetSDK.MAX_SCENE_SUBTYPE_LEN];
}
