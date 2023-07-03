package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

import static com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.NET_TSCHE_SEC_NUM;

/**
 * 拆分自{@link MONITORWALL_COLLECTION_SCHEDULE}
 *
 * @author ： 47040
 * @since ： Created in 2020/10/19 9:43
 */
public class NET_TSECT_DAY extends DHNetSDK.SdkStructure {
    /**
     * 时间段结构
     */
    public DHNetSDK.NET_TSECT[] stuSchedule = new DHNetSDK.NET_TSECT[NET_TSCHE_SEC_NUM];

    public NET_TSECT_DAY() {
        for (int i = 0; i < stuSchedule.length; i++) {
            stuSchedule[i] = new DHNetSDK.NET_TSECT();
        }
    }
}
