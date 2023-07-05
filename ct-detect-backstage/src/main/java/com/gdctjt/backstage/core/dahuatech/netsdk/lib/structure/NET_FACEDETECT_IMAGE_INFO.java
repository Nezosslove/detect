package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 人脸检测记录大图信息
 * @date 2021/2/22
 */
public class NET_FACEDETECT_IMAGE_INFO extends DHNetSDK.SdkStructure {
  /** 文件大小 */
  public int nLength;
  /** 文件路径 */
  public byte[] szFilePath = new byte[260];
  /** 保留字段 */
  public byte[] byReserved = new byte[128];
}
