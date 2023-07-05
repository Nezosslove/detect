package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 算法sdk信息
 * @date 2021/2/20
 */
public class NET_ALGORITHM_SDK_INFO extends DHNetSDK.SdkStructure {
  /** 算法 api 头文件版本 */
  public int nApiVersion;
  /** 编译平台代号 */
  public int nCompiler;
  /** 算法sdk名称 */
  public byte[] szSdkName = new byte[128];
  /** 算法sdk版本信息 */
  public byte[] szSdkVersion = new byte[64];
  /** 保留字节 */
  public byte[] byReserved = new byte[1024];
}
