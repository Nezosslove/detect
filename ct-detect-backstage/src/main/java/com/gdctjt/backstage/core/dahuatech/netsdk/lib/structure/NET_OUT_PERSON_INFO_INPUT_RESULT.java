package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
CLIENT_SetPersonInfoInputResult 输出参数
*/
public class NET_OUT_PERSON_INFO_INPUT_RESULT extends DHNetSDK.SdkStructure {
/** 
结构体大小
*/
public			int					dwSize;

public NET_OUT_PERSON_INFO_INPUT_RESULT(){
    this.dwSize=this.size();
}
}