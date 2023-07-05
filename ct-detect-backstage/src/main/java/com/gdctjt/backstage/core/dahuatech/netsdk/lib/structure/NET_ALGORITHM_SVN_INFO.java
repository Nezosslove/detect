package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * @author 47081
 * @version 1.0
 * @description 算法构建svn信息
 * @date 2021/2/20
 */
public class NET_ALGORITHM_SVN_INFO extends DHNetSDK.SdkStructure {
  /** svn地址 */
  public byte[] szAddr = new byte[512];
  /** svn版本号 */
  public int nRevision;
  /** 保留字节 */
  public byte[] byReserved = new byte[1020];
}
