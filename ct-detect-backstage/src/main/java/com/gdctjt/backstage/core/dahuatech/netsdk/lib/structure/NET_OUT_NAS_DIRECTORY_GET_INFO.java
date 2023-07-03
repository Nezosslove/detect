package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  CLIENT_NASDirectoryGetInfo接口出参 
* @date 2022/09/22 17:28:03
*/
public class NET_OUT_NAS_DIRECTORY_GET_INFO extends DHNetSDK.SdkStructure {
/** 
此结构体大小,必须赋值
*/
public			int					dwSize;
/** 
剩余空间, 单位MB
*/
public			int					nFreeSpace;
/** 
总空间, 单位MB
*/
public			int					nTotalSpace;
/** 
NAS状态 {@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.EM_NAS_STATE_TYPE}
*/
public			int					emState;

public NET_OUT_NAS_DIRECTORY_GET_INFO(){
		this.dwSize=this.size();
}
}