package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 人员过滤信息
 * @date 2021/02/22
 */
public class ANATOMY_TEMP_DETECT_PERSON_FILTER extends DHNetSDK.SdkStructure{
	 /**
     *  姓名 
     */
    public byte[] szName = new byte[64];

    /**
     *  保留字节
     */
    public byte[] byReserved = new byte[1024];
}
