package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  接口(CLIENT_DoFindFluxStat)输出参数 
* @date 2022/05/07 10:04:12
*/
public class NET_OUT_TRAFFICDOFINDSTAT extends DHNetSDK.SdkStructure {
/** 
此结构体大小
*/
public			int					dwSize;
/** 
统计信息指针
*/
public			DH_TRAFFICFLOWSTAT_OUT					stStatInfo=new DH_TRAFFICFLOWSTAT_OUT();

public NET_OUT_TRAFFICDOFINDSTAT(){
		this.dwSize=this.size();
}
}