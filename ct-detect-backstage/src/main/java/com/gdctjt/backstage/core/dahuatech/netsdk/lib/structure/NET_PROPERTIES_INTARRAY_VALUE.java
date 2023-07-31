package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description int+Array值
 * @date 2022/04/20 11:31:59
 */
public class NET_PROPERTIES_INTARRAY_VALUE extends DHNetSDK.SdkStructure {
    /**
     * Value：1,2,3
     */
    public int nValue;
    /**
     * 预留字节
     */
    public byte[] szReserved = new byte[32];
}