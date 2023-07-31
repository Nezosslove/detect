package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 卡号数组信息
 * @date 2021/2/22
 */
public class NET_CARDNOARRAY_INFO extends DHNetSDK.SdkStructure {
  /** 卡号个数 */
  public int nCardNum;
  /** 卡号信息 */
  public byte[] szCardInfo = new byte[5 * 64];
  /** 保留字节 */
  public byte[] byReserved = new byte[1024];
}
