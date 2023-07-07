package com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;


/**
 * 斜视状态
 * 
 * @author ： 260611
 * @since ： Created in 2021/10/19 20:21
 */
public class EM_STRABISMUS_TYPE extends DHNetSDK.SdkStructure {

    /**
     *  未知
     */
    public static final int					EM_STRABISMUS_UNKNOWN = 0;
    /**
     *  正常
     */
    public static final int					EM_STRABISMUS_NORMAL = 1;
    /**
     *  斜视
     */
    public static final int					EM_STRABISMUS_YES = 2;
}