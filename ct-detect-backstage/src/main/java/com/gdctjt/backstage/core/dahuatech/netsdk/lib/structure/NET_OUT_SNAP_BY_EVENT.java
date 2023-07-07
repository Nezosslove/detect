package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 按照事件类型抓图 出参
 * 接口 {@link DHNetSDK#CLIENT_SnapPictureByEvent}
 * 入参 {@link NET_IN_SNAP_BY_EVENT}
 *
 * @author 47040
 * @since Created in 2020/11/18 17:29
 */
public class NET_OUT_SNAP_BY_EVENT extends DHNetSDK.SdkStructure {
    /**
     * 本结构体大小, 初始化时必须填写
     */
    public int dwSize;

    public NET_OUT_SNAP_BY_EVENT() {
        dwSize = this.size();
    }
}
