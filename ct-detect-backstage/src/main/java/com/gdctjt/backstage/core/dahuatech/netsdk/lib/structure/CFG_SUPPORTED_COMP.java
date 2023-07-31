package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 场景组合
 * @date 2021/01/11
 */
public class CFG_SUPPORTED_COMP extends DHNetSDK.SdkStructure{
	
	/**
	 * 场景组合项下支持的场景个数
	 */
	public int nSupportedData;
	
	/**
	 * 场景组合项下支持的场景列表
	 */
	 public StringByteArrSixteen[] szSupportedData = (StringByteArrSixteen[])new StringByteArrSixteen().toArray(DHNetSDK.MAX_SUPPORTED_COMP_DATA);
	 
	 public CFG_SUPPORTED_COMP() {
		 for (int i = 0; i < szSupportedData.length; i++) {
			 szSupportedData[i] = new StringByteArrSixteen();
			}
	 }
}
