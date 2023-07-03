package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 锁定和解锁组合通道和逻辑通道出参 {@link DHNetSDK#CLIENT_OperateCourseCompositeChannel}
 *
 * @author ： 47040
 * @since ： Created in 2020/9/28 19:57
 */
public class NET_OUT_COURSECOMPOSITE_LOCK_CONTROL extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;

    public NET_OUT_COURSECOMPOSITE_LOCK_CONTROL() {
        dwSize = this.size();
    }
}
