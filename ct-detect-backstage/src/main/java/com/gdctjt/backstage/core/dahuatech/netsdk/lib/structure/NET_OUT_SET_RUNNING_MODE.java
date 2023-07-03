package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description CLIENT_SetRtscRunningMode 接口输出参数
 * @date 2021/09/28
 */
public class NET_OUT_SET_RUNNING_MODE extends DHNetSDK.SdkStructure{
	/**
     *  结构体大小
     */
    public int dwSize;

    public NET_OUT_SET_RUNNING_MODE(){
        this.dwSize = this.size();
    }
}
