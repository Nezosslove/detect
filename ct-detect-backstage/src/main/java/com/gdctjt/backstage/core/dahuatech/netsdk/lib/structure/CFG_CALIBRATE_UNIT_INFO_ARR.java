package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 标定信息单元数组
 * @date 2021/02/02
 */
public class CFG_CALIBRATE_UNIT_INFO_ARR extends DHNetSDK.SdkStructure{
	
	/**
	 * 标定信息单元
	 */
	public CFG_CALIBRATE_UNIT_INFO[] unitArr = new CFG_CALIBRATE_UNIT_INFO[2];
	
	public CFG_CALIBRATE_UNIT_INFO_ARR() {
		for (int i = 0; i < unitArr.length; i++) {
			unitArr[i] = new CFG_CALIBRATE_UNIT_INFO();
		}
	}

}
