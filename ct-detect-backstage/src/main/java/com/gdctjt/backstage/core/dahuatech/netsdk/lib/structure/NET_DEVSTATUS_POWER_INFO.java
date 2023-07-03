package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description   电源电池相关信息 
* @date 2022/09/01 15:11:24
*/
public class NET_DEVSTATUS_POWER_INFO extends DHNetSDK.SdkStructure {
/** 
电池电量百分比,0~100
*/
public			int					nBatteryPercent;
/** 
供电类型 {@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.NET_EM_POWER_TYPE}
*/
public			int					emPowerType;

public NET_DEVSTATUS_POWER_INFO(){
}
}