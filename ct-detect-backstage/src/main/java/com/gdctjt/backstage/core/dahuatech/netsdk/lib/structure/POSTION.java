package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * PTZ 绝对坐标
 *
 * @author ： 47040
 * @since ： Created in 2020/10/26 15:56
 */
public class POSTION extends DHNetSDK.SdkStructure {
    /**
     * 水平角度
     */
    public int nHorizontalAngle;
    /**
     * 垂直角度
     */
    public int nVerticalAngle;
    /**
     * 放大倍数
     */
    public int nMagnification;
}
