package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 修改停车记录信息 入参
 * 接口 {@link DHNetSDK#CLIENT_ModifyParkingRecord}
 * 出参 {@link NET_OUT_MODIFY_PARKINGRECORD_INFO}
 *
 * @author 47040
 * @since Created in 2020/11/18 14:04
 */
public class NET_IN_MODIFY_PARKINGRECORD_INFO extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;
    /**
     * 老的记录
     */
    public NET_PARKINGRECORD_INFO stuOld;
    /**
     * 新的记录
     */
    public NET_PARKINGRECORD_INFO stuNew;

    public NET_IN_MODIFY_PARKINGRECORD_INFO() {
        dwSize = this.size();
    }
}
