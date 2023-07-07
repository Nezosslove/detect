package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description 设置源边框高亮使能开关输出参数
 * @date 2022/06/22 09:56:20
 */
public class NET_OUT_SPLIT_SET_HIGHLIGHT extends DHNetSDK.SdkStructure {

    public int dwSize;

    public NET_OUT_SPLIT_SET_HIGHLIGHT() {
        this.dwSize = this.size();
    }
}