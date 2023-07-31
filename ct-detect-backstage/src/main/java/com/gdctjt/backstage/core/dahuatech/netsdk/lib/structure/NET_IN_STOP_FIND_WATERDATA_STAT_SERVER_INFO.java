package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  CLIENT_StopFindWaterDataStatServer 输入参数 
* @date 2022/08/23 10:33:46
*/
public class NET_IN_STOP_FIND_WATERDATA_STAT_SERVER_INFO extends DHNetSDK.SdkStructure {
/** 
此结构体大小,必须赋值
*/
public			int					dwSize;
/** 
查询令牌
*/
public			int					nToken;

public NET_IN_STOP_FIND_WATERDATA_STAT_SERVER_INFO(){
		this.dwSize=this.size();
}
}