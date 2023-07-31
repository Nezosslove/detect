package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * NET_VEHICLE_OBJECT szDrivingDirection 的拆解字段
 * {@link NET_VEHICLE_OBJECT#szDrivingDirection}
 *
 * @author ： 47040
 * @since ： Created in 2020/12/17 13:42
 */
public class NET_VEHICLE_DRIVING_DIRECTION_INFO extends DHNetSDK.SdkStructure {
    /**
     * 参数细节
     */
    public byte[] info = new byte[32];
}
