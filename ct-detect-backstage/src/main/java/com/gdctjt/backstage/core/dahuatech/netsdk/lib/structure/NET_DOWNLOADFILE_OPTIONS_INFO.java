package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 文件方式下载选项
 *
 * @author ： 47040
 * @since ： Created in 2020/12/28 16:09
 */
public class NET_DOWNLOADFILE_OPTIONS_INFO extends DHNetSDK.SdkStructure {

    /**
     * 通道号
     */
    public int nChannel;
    /**
     * 预留字段
     */
    public byte[] byReserved = new byte[508];

}
