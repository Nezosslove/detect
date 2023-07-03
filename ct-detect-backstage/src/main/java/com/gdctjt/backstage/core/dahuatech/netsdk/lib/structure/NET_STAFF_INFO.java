package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.DH_POINT;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.SdkStructure;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.NET_EM_STAFF_TYPE;
/**
 * @description  标尺信息
 * @author 119178
 * @date 2021/3/16
 */
public class NET_STAFF_INFO extends SdkStructure{
	/**
	 * 起始坐标点
	 */
	public DH_POINT            stuStartLocation;  
	/**
	 * 终止坐标点
	 */
	public DH_POINT            stuEndLocation;   
	/**
	 * 实际长度,单位米
	 */
	public float               nLenth;
	/**
	 * 标尺类型
	 * {@link NET_EM_STAFF_TYPE}
	 */
	public int                 emType;                
}
