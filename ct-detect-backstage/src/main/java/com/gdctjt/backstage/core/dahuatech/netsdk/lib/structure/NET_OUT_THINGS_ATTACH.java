package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description CLIENT_AttachThingsInfo接口输出参数
 * @date 2022/04/20 10:16:57
 */
public class NET_OUT_THINGS_ATTACH extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小, 调用者必须初始化该字段
     */
    public int dwSize;

    public NET_OUT_THINGS_ATTACH() {
        this.dwSize = this.size();
    }
}