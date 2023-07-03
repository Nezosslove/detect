package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

import static com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.MAX_PATH;

/**
 * @author 47081
 * @version 1.0
 * @description
 * @date 2021/2/22
 */
public class ObjectUrl extends DHNetSDK.SdkStructure {
    public byte[] objectUrl=new byte[MAX_PATH];
}
