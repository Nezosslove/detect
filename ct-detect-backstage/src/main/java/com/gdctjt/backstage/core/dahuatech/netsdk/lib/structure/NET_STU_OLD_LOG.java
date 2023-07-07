package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 旧的日志结构体,为了和新的对齐
 * @author 47081
 */
public class NET_STU_OLD_LOG extends DHNetSDK.SdkStructure {
    /**
     * 旧的日志结构体
     */
    public SDK_LOG_ITEM stuLog;
    /**
     * 保留
     */
    public byte[]          bReserved=new byte[48];
}
