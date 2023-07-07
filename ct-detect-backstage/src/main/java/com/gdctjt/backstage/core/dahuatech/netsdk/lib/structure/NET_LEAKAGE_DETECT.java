package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  渗漏检测结果 
* @date 2022/06/28 19:44:55
*/
public class NET_LEAKAGE_DETECT extends DHNetSDK.SdkStructure {
/** 
包围盒
*/
public NET_RECT stuBoundingBox=new NET_RECT();

public NET_LEAKAGE_DETECT(){
}
}