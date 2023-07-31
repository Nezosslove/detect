package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_GetRtscGlobalParam 接口输出参数
 * @date 2021/09/28
 */
public class NET_OUT_GET_GLOBAL_PARAMETER extends DHNetSDK.SdkStructure{
	 /**
     *  结构体大小
     */
    public int dwSize;

    /**
     *  全局信息
     */
    public GLOBAL_INFO stuGlobalInfo;

    public NET_OUT_GET_GLOBAL_PARAMETER(){
        this.dwSize = this.size();
    }
}
