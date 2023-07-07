package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 查询课程 入参 {@link DHNetSDK#CLIENT_QueryCourse}
 *
 * @author ： 47040
 * @since ： Created in 2020/9/17 21:08
 */
public class NET_IN_QUERY_COURSE extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;
    /**
     * 查询句柄号
     */
    public int nFindID;
    /**
     * 开始查询偏移
     */
    public int nOffset;
    /**
     * 需要查询的个数
     */
    public int nCount;

    public NET_IN_QUERY_COURSE() {
        dwSize = this.size();
    }
}
