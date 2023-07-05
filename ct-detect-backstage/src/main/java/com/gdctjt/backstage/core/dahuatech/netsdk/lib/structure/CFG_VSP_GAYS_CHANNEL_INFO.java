package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.SdkStructure;
/**
 * @author 119178
 * @description 通道相关信息
 * @date 2021/4/21
 */
public class CFG_VSP_GAYS_CHANNEL_INFO extends SdkStructure{
	public byte[]                            szId = new byte[DHNetSDK.CFG_COMMON_STRING_64];             // 通道编号	字符串（24位）
	public int                             nAlarmLevel;                            // 报警级别[1,6]	整型
}
