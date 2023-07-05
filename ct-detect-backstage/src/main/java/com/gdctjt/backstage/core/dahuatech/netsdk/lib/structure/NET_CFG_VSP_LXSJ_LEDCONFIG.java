 package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;
 import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

 /**LED屏幕配置  */
 public class NET_CFG_VSP_LXSJ_LEDCONFIG extends DHNetSDK.SdkStructure {
/** 车位个数*/
public			int					nParkingNum;
/** 车位配置*/
public			NET_CFG_VSP_LXSJ_PARKING[]					stuParking=(NET_CFG_VSP_LXSJ_PARKING[])new NET_CFG_VSP_LXSJ_PARKING().toArray(256);
}