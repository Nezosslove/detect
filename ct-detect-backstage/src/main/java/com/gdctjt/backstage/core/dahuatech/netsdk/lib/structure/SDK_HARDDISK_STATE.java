package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 设备硬盘信息
 * @date 2021/1/27
 */
public class SDK_HARDDISK_STATE extends DHNetSDK.SdkStructure {
  /** 个数 */
  public int dwDiskNum;
  /** 硬盘或分区信息 */
  public DHNetSDK.NET_DEV_DISKSTATE[] stDisks =
      (DHNetSDK.NET_DEV_DISKSTATE[]) new DHNetSDK.NET_DEV_DISKSTATE().toArray(256);
}
