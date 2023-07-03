package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 组合通道信息更新到time出参 {@link DHNetSDK#CLIENT_OperateCourseCompositeChannel}
 *
 * @author ： 47040
 * @since ： Created in 2020/9/28 21:02
 */
public class NET_OUT_COURSECOMPOSITE_UPDATE_INFO extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_COURSECOMPOSITE_UPDATE_INFO() {
        dwSize = this.size();
    }
}
