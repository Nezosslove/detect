package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.SdkStructure;
/**
 * @description 速度限制
 * @author 119178
 * @date 2021/3/11
 */
public class NET_SPEED_LIMIT extends SdkStructure{
	/**
	 * 速度上限
	 */
	public int							nSpeedUpperLimit;	
	/**
	 * 速度下限
	 */
	public int							nSpeedLowerLimit;						
}
