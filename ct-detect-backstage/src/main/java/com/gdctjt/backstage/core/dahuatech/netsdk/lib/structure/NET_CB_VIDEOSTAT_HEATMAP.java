package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 热度图数据信息
 * @date 2020/9/21
 */
public class NET_CB_VIDEOSTAT_HEATMAP extends DHNetSDK.SdkStructure {
    public int nToken;
    /**
     * 热度图类型,对应枚举类型{@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.EM_HEATMAP_TYPE}
     */
    public int emHeatMapType;
    /**
     * 保留字节
     */
    public byte[] byReserved = new byte[1024];
}
