package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  接口(CLIENT_StartFindFluxStat)输出参数 
* @date 2022/05/07 10:00:48
*/
public class NET_OUT_TRAFFICSTARTFINDSTAT extends DHNetSDK.SdkStructure {
/** 
此结构体大小
*/
public			int					dwSize;
/** 
符合此次查询条件的结果总条数
*/
public			int					dwTotalCount;

public NET_OUT_TRAFFICSTARTFINDSTAT(){
		this.dwSize=this.size();
}
}