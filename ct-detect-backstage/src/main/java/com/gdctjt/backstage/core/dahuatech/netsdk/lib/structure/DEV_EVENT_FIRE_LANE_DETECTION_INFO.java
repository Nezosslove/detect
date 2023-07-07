package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 251823
 * @description 事件类型EVENT_IVS_FIRE_LANE_DETECTION (消防占道检测事件)对应的数据块描述信息
 * @date 2021/03/12
 */
public class DEV_EVENT_FIRE_LANE_DETECTION_INFO extends DHNetSDK.SdkStructure {
	 /**
     *  通道号
     */
    public int nChannelID;

    /**
     *  1:开始，2:停止
     */
    public int nAction;

    /**
     *  事件名称
     */
    public byte[] szName = new byte[128];

    /**
     *  时间戳(单位是毫秒)
     */
    public double PTS;

    /**
     *  事件发生的时间
     */
    public NET_TIME_EX UTC;

    /**
     *  事件ID
     */
    public int nEventID;

    /**
     *  帧序号
     */
    public int nSequence;

    /**
     *  规则编号
     */
    public int nRuleID;

    /**
     *  检测到的物体个数
     */
    public int nObjectNum;

    /**
     *  检测到的物体
     */
    public DHNetSDK.NET_MSG_OBJECT[] stuObjects = (DHNetSDK.NET_MSG_OBJECT[]) new DHNetSDK.NET_MSG_OBJECT().toArray(64);
    /**
     *  事件对应文件信息
     */
    public DHNetSDK.NET_EVENT_FILE_INFO stuFileInfo;

    /**
     *  stuSceneImage 是否有效
     */
    public int bSceneImage;

    /**
     *  全景广角图
     */
    public DHNetSDK.SCENE_IMAGE_INFO_EX stuSceneImage;

    /**
     *  表示物体进入还是离开
     */
    public int					emMoveState;

    /**
     *  表示加油口盖标示牌状态
     */
    public int					emOilCapState;

    /**
     *  检测到的车辆信息
     */
    public DHNetSDK.DH_MSG_OBJECT stuVehicle = new DHNetSDK.DH_MSG_OBJECT();

    /**
     *  图片信息数组
     */
    public NET_IMAGE_INFO_EX2					stuImageInfo[] = new NET_IMAGE_INFO_EX2[32];

    /**
     *  图片信息个数
     */
    public int					nImageInfoNum;
    /**
     *  是否有非机动车信息
     */
    public int					bNonMotorInfo;
    /**
     *  非机动车信息
     */
    public DHNetSDK.VA_OBJECT_NONMOTOR stuNonMotor = new DHNetSDK.VA_OBJECT_NONMOTOR();
    /**
     * 事件公共扩展字段结构体
     */
    public NET_EVENT_INFO_EXTEND   stuEventInfoEx = new NET_EVENT_INFO_EXTEND();

    /**
     *  预留字段
     */
    public byte					byReserved[] = new byte[1024];

}
