package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 设置预案时间表 出参 {@link DHNetSDK#CLIENT_OperateMonitorWall}
 *
 * @author ： 47040
 * @since ： Created in 2020/10/19 10:42
 */
public class NET_OUT_MONITORWALL_SET_COLL_SCHD extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_MONITORWALL_SET_COLL_SCHD() {
        dwSize = this.size();
    }
}
