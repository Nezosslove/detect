package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
获取角度
*/
public class NET_CAMERA_PTZ_INFO extends DHNetSDK.SdkStructure {
/** 
预置点的坐标和放大倍数
*/
public PTZ_SPACE_UNIT stuPosition=new PTZ_SPACE_UNIT();
/** 
热成像横向视场角,单位度,实际角度乘以100
*/
public			int					nAngelH;
/** 
热成像纵向视场角,单位度,实际角度乘以100
*/
public			int					nAngelV;
/** 
预留字段
*/
public			byte[]					szreserved=new byte[60];
}