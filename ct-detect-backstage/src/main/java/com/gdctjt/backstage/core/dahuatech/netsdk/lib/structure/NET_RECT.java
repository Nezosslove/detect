package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;


/**
 * 
 * 
 * @author ： 260611
 * @since ： Created in 2021/10/19 19:35
 */
public class NET_RECT extends DHNetSDK.SdkStructure {

    /**
     *    int             nLeft;
     */
    public int					nLeft;
    /**
     *    int             nTop;
     */
    public int					nTop;
    /**
     *    int             nRight;
     */
    public int					nRight;
    /**
     *    int             nBottom;
     */
    public int					nBottom;

    @Override
    public String toString() {
        return "NET_RECT{" +
                "nLeft=" + nLeft +
                ", nTop=" + nTop +
                ", nRight=" + nRight +
                ", nBottom=" + nBottom +
                '}';
    }
}