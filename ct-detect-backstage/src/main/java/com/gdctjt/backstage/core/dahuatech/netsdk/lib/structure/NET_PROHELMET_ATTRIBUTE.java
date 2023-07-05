package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 防护面罩相关属性状态信息
 * @date 2022/07/22 10:58:03
 */
public class NET_PROHELMET_ATTRIBUTE extends DHNetSDK.SdkStructure {
	/**
	 * 是否有戴防护面罩 {@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.EM_WEARING_STATE}
	 */
	public int emHasHat;
	/**
	 * 帽子颜色 {@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.EM_CLOTHES_COLOR}
	 */
	public int emHatColor;
	/**
	 * 预留字节
	 */
	public byte[] szReserved = new byte[128];

	public NET_PROHELMET_ATTRIBUTE() {
	}
}