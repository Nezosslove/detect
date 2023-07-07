package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  图片信息 
* @date 2022/08/31 14:44:17
*/
public class NET_WPAN_ACCESSORY_IMAGE_INFO extends DHNetSDK.SdkStructure {
/** 
分辨率 {@link com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration.CAPTURE_SIZE}
*/
public			int					emResolution;
/** 
抓图数量
*/
public			int					nSnapshotNumber;
/** 
抓图次数
*/
public			int					nSnapshotTimes;
/** 
预留字段
*/
public			byte[]					byReserved=new byte[32];

public			NET_WPAN_ACCESSORY_IMAGE_INFO(){
}
}