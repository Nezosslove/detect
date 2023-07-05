package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.sun.jna.Pointer;

/** 
* @author 291189
* @description  接口(CLIENT_DoFindFluxStat)输入参数 
* @date 2022/05/07 10:04:12
*/
public class DH_TRAFFICFLOWSTAT_OUT extends DHNetSDK.SdkStructure {
/** 
此结构体大小
*/
public			int					dwSize;
/** 
统计信息个数
*/
public			int					nStatInfo;
/** 
统计信息指针,由用户申请内存，大小为sizeof(DH_TRAFFICFLOWSTAT)*nStatInfo
*/
public Pointer pStatInfo;

public DH_TRAFFICFLOWSTAT_OUT(){
		this.dwSize=this.size();
}
}