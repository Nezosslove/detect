package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 人群分布图的标定线段相关能力 
 * @date 2021/01/11
 */
public class CROWD_CALIBRATION extends DHNetSDK.SdkStructure{
	
	/**
	 * 水平线段数量
	 */
	public int nHorizontalLines;
	
	/**
	 * 垂直线段数量
	 */
	public int nVerticalLines;	

}
