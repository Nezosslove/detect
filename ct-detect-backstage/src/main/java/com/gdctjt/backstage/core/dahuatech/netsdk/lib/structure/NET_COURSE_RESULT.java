package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/**
 * 课程信息和ID
 *
 * @author ： 47040
 * @since ： Created in 2020/9/17 21:13
 */
public class NET_COURSE_RESULT extends DHNetSDK.SdkStructure {
    /**
     * 课程信息
     */
    public NET_COURSE stuCourseInfo;
    /**
     * 课程 ID
     */
    public int nId;
    /**
     * 保留字节
     */
    public byte[] byReserved = new byte[4];
}
