package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 以景物标注点为中心，进行三维定位的 出参
 * 入参 {@link NET_IN_SCENICSPOT_TURNTOPOINT_INFO}
 * 接口 {@link DHNetSDK#CLIENT_ScenicSpotTurnToPoint}
 *
 * @author ： 47040
 * @since ： Created in 2020/10/26 17:29
 */
public class NET_OUT_SCENICSPOT_TURNTOPOINT_INFO extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_SCENICSPOT_TURNTOPOINT_INFO() {
        dwSize = this.size();
    }
}
