package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 260611
 * @description 图片中校准点的像素坐标
 * @date 2022/08/04 10:13:32
 */
public class NET_RADAR_PIXELPOINT extends DHNetSDK.SdkStructure {
    /**
     * X像素坐标区间[0,8191]
     */
    public int nPixelPointX;
    /**
     * Y像素坐标区间[0,8191]
     */
    public int nPixelPointY;

    public NET_RADAR_PIXELPOINT() {
    }
}