package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 车位信息
 * @date 2022/07/22 14:43:48
 */
public class CFG_SPACE_MODE_INFO extends DHNetSDK.SdkStructure {
	/**
	 * 车位编号
	 */
	public byte[] szParkNo = new byte[32];
	/**
	 * 车位中心点坐标
	 */
	public DHNetSDK.CFG_POLYGON stuCoordinate = new DHNetSDK.CFG_POLYGON();
	/**
	 * 车位类型: 0:未知, 1:小车车位, 2:大车车位, 3:危化品车位, 4:货车车位, 5:小客车车位, 6:大客车车位
	 */
	public int nSpaceType;
	/**
	 * 保留字节
	 */
	public byte[] szReserved = new byte[60];

	public CFG_SPACE_MODE_INFO() {
	}
}