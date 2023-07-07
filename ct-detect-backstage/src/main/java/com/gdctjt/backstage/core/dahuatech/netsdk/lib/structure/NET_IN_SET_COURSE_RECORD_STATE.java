package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 开启/关闭指定通道录像入参 {@link DHNetSDK#CLIENT_SetCourseRecordState}
 *
 * @author ： 47040
 * @since ： Created in 2020/9/28 16:13
 */
public class NET_IN_SET_COURSE_RECORD_STATE extends DHNetSDK.SdkStructure {
    /**
     * 该结构体大小
     */
    public int dwSize;
    /**
     * 通道号
     */
    public int nChannel;
    /**
     * 0:开启, 1:关闭
     */
    public int nAction;

    public NET_IN_SET_COURSE_RECORD_STATE() {
        dwSize = this.size();
    }
}
