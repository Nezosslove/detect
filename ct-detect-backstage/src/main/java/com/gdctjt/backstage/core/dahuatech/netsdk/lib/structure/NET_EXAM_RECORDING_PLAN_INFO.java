package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  考试计划 
* @date 2022/05/16 20:41:47
*/
public class NET_EXAM_RECORDING_PLAN_INFO extends DHNetSDK.SdkStructure {
/** 
考生姓名，采用UTF8编码
*/
public			byte[]					szName=new byte[64];
/** 
考号
*/
public			byte[]					szNumber=new byte[64];
/** 
摄像头IP个数
*/
public			int					nCameraIPNum;
/** 
摄像头IP数组
*/
public			byte[]					szCameraIP=new byte[8*32];
/** 
开始时间
*/
public DHNetSDK.NET_TIME stuStartTime=new DHNetSDK.NET_TIME();
/** 
结束时间
*/
public DHNetSDK.NET_TIME stuEndTime=new DHNetSDK.NET_TIME();
/** 
保留字节
*/
public			byte[]					szResvered=new byte[256];

public NET_EXAM_RECORDING_PLAN_INFO(){
}
}