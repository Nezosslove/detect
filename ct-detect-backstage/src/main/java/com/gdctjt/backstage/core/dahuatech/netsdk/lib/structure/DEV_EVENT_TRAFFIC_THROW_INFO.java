package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

import static com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.NET_EVENT_NAME_LEN;

/**
 * @author ： 260611
 * @description ： 事件类型 EVENT_IVS_TRAFFIC_THROW(交通抛洒物品事件)对应数据块描述信息
 * @since ： Created in 2022/01/18 14:34
 */

public class DEV_EVENT_TRAFFIC_THROW_INFO extends DHNetSDK.SdkStructure {
    /**
     * 通道号
     */
    public int nChannelID;
    /**
     * 事件名称
     */
    public byte[] szName = new byte[NET_EVENT_NAME_LEN];
    /**
     * 字节对齐
     */
    public byte[] bReserved1 = new byte[8];
    /**
     * 时间戳(单位是毫秒)
     */
    public int PTS;
    /**
     * 事件发生的时间
     */
    public NET_TIME_EX UTC = new NET_TIME_EX();
    /**
     * 事件ID
     */
    public int nEventID;
    /**
     * 事件对应文件信息
     */
    public DHNetSDK.NET_EVENT_FILE_INFO stuFileInfo = new DHNetSDK.NET_EVENT_FILE_INFO();
    /**
     * 对应图片的分辨率
     */
    public DHNetSDK.NET_RESOLUTION_INFO stuResolution = new DHNetSDK.NET_RESOLUTION_INFO();
    /**
     * 抓图标志(按位),0位:"*",1位:"Timing",2位:"Manual",3位:"Marked",4位:"Event",5位:"Mosaic",6位:"Cutout"
     */
    public int dwSnapFlagMask;
    /**
     * 事件动作,0表示脉冲事件,1表示持续性事件开始,2表示持续性事件结束;
     */
    public byte bEventAction;
    /**
     *
     */
    public byte[] bReserved2 = new byte[2];
    /**
     * 图片的序号, 同一时间内(精确到秒)可能有多张图片, 从0开始
     */
    public byte byImageIndex;
    /**
     * 对应车道号
     */
    public int nLane;
    /**
     * 检测到的物体
     */
    public DHNetSDK.NET_MSG_OBJECT stuObject = new DHNetSDK.NET_MSG_OBJECT();
    /**
     * 智能事件公共信息
     */
    public DHNetSDK.EVENT_INTELLI_COMM_INFO stuIntelliCommInfo = new DHNetSDK.EVENT_INTELLI_COMM_INFO();
    /**
     * 交通车辆部分信息
     */
    public DHNetSDK.EVENT_TRAFFIC_CAR_PART_INFO stuTrafficCarPartInfo = new DHNetSDK.EVENT_TRAFFIC_CAR_PART_INFO();
    /**
     * GPS信息 车载定制
     */
    public DHNetSDK.NET_GPS_INFO stuGPSInfo = new DHNetSDK.NET_GPS_INFO();
    /**
     * 保留字节
     */
    public byte[] bReserved = new byte[340];
    /**
     * 公共信息
     */
    public DHNetSDK.EVENT_COMM_INFO stCommInfo = new DHNetSDK.EVENT_COMM_INFO();
}