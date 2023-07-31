package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 设置停车车位状态 出参
 * 接口 {@link DHNetSDK#CLIENT_SetParkingSpaceState}
 * 入参 {@link NET_IN_SET_PARKINGSPACE_STATE_INFO}
 *
 * @author 47040
 * @since Created in 2020/11/18 13:34
 */
public class NET_OUT_SET_PARKINGSPACE_STATE_INFO extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_SET_PARKINGSPACE_STATE_INFO() {
        dwSize = this.size();
    }
}
