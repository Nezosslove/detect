package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 结束查询课程 入参 {@link DHNetSDK#CLIENT_QueryCourseClose}
 *
 * @author ： 47040
 * @since ： Created in 2020/9/17 21:27
 */
public class NET_IN_QUERY_COURSE_CLOSE extends DHNetSDK.SdkStructure {
    /**
     * 结构体大小
     */
    public int dwSize;
    /**
     * 课程数量
     */
    public int nFindID;

    public NET_IN_QUERY_COURSE_CLOSE() {
        dwSize = this.size();
    }
}
