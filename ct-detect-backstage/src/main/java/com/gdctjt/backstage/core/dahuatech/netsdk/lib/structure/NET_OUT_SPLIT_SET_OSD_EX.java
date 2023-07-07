package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description CLIENT_SetSplitOSDEx 接口输出参数(设置解码窗口输出OSD信息)
 * @date 2022/06/22 09:56:20
 */
public class NET_OUT_SPLIT_SET_OSD_EX extends DHNetSDK.SdkStructure {

    public int dwSize;

    public NET_OUT_SPLIT_SET_OSD_EX() {
        this.dwSize = this.size();
    }
}