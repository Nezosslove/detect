package com.gdctjt.backstage.core.dahuatech.netsdk.lib.enumeration;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;


/**
 * 是否打伞
 * 
 * @author ： 260611
 * @since ： Created in 2021/10/19 19:35
 */
public class EM_HAS_UMBRELLA extends DHNetSDK.SdkStructure {

    /**
     *  未知
     */
    public static final int					EM_HAS_UMBRELLA_UNKNOWN = 0;
    /**
     *  未打伞
     */
    public static final int					EM_HAS_UMBRELLA_NO = 1;
    /**
     *  打伞
     */
    public static final int					EM_HAS_UMBRELLA_YES = 2;
}