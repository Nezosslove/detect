package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 获取录像状态 出参 {@link DHNetSDK#CLIENT_GetRecordState}
 *
 * @author ： 47040
 * @since ： Created in 2020/10/13 20:32
 */
public class NET_OUT_GET_RECORD_STATE extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;
    /**
     * 是否在录像 0 否 1 是
     */
    public int bState;

    public NET_OUT_GET_RECORD_STATE() {
        dwSize = this.size();
    }
}
