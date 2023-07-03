package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 智能交通外接雷达信息入参
 * @date 2020/12/14
 */
public class NET_IN_TRAFFIC_SNAP_RADAR_INFO extends DHNetSDK.SdkStructure{
	
	/**
	 * 结构体大小
	 * */
	public int dwSize;
	   
	/**
	 * 通道号
	 * */ 
	public int nChannel;
		
	public NET_IN_TRAFFIC_SNAP_RADAR_INFO() {
	  this.dwSize = this.size();
	}

}
