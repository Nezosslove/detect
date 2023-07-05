package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description EM_MSGROUP_OPERATE_SLAVE_POSITION_TO_MASTER 出参
 * @date 2022/09/14 14:09:33
 */
public class NET_OUT_MSGROUP_SLAVE_POSITION_TO_MASTER_INFO extends DHNetSDK.SdkStructure {
	/**
	 * 结构体大小
	 */
	public int dwSize;
	/**
	 * 从机画面上的物体坐标在主机画面上的位置，8192坐标系
	 */
	public DHNetSDK.NET_RECT stuRect = new DHNetSDK.NET_RECT();

	public NET_OUT_MSGROUP_SLAVE_POSITION_TO_MASTER_INFO() {
		this.dwSize = this.size();
	}
}