package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  超温报警 
* @date 2022/08/31 14:44:17
*/
public class NET_WPAN_OVER_TEMPERATURE_ALARM_INFO extends DHNetSDK.SdkStructure {
/** 
超温报警使能开关
*/
public			int					bEnable;
/** 
超温报警下限温度值
*/
public			double					dbLowerLimit;
/** 
超温报警上限温度值
*/
public			double					dbUpperLimit;
/** 
预留字段
*/
public			byte[]					byReserved=new byte[32];

public			NET_WPAN_OVER_TEMPERATURE_ALARM_INFO(){
}
}