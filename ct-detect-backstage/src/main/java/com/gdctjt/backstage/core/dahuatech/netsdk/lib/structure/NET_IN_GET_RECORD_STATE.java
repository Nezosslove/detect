package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 获取录像状态 入参 {@link DHNetSDK#CLIENT_GetRecordState}
 *
 * @author ： 47040
 * @since ： Created in 2020/10/13 20:26
 */
public class NET_IN_GET_RECORD_STATE extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;
    /**
     * 通道号
     */
    public int nChannel;

    public NET_IN_GET_RECORD_STATE() {
        this.dwSize = size();
    }
}
