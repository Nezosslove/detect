package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  平台下发轮询配置出参 
* @date 2022/07/04 10:58:54
*/
public class NET_OUT_SET_POLLING_CONFIG extends DHNetSDK.SdkStructure {
/** 
结构体大小
*/
public			int					dwSize;

public NET_OUT_SET_POLLING_CONFIG(){
		this.dwSize=this.size();
}
}