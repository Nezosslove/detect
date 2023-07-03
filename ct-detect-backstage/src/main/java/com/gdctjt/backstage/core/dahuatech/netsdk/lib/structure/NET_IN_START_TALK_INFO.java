package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.fAudioDataCallBackEx;
import com.sun.jna.Pointer;

/**
 * @author 251823
 * @version 1.0
 * @description CLIENT_StartTalkByDataType接口 入参
 * @date 2021/12/29
 */
public class NET_IN_START_TALK_INFO extends DHNetSDK.SdkStructure{
	/**
     *  结构体大小
     */
    public int dwSize;

    /**
     *  音频数据回调函数,实现时使用{ @link fAudioDataCallBackEx }
     */
    public fAudioDataCallBackEx pfAudioDataCallBackEx;

    /**
     *  pfAudioDataCallBackEx回调对应的用户指针
     */
    public Pointer dwUser;

    public NET_IN_START_TALK_INFO(){
        this.dwSize = this.size();
    }
}
