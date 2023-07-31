package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 设置逻辑通道号和真实通道号的绑定关系出参 ，对应接口{@link DHNetSDK#CLIENT_SetBlindRealChannel}
 *
 * @author ： 47040
 * @since ： Created in 2020/9/28 15:12
 */
public class NET_OUT_SET_BLIND_REAL_CHANNEL extends DHNetSDK.SdkStructure {
    public int dwSize;

    public NET_OUT_SET_BLIND_REAL_CHANNEL() {
        dwSize = this.size();
    }
}
