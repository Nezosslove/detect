package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.sun.jna.Pointer;

/**
 * @author 47081
 * @version 1.0
 * @description {@link DHNetSDK#CLIENT_Set2DCode(DHNetSDK.LLong, Pointer, Pointer, int)}的出参
 * @date 2020/9/10
 */
public class NET_OUT_SET_2DCODE extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_SET_2DCODE() {
        this.dwSize = this.size();
    }
}
