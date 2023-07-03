package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.SdkStructure;
/**
 * 
 * @author 119178
 * CLIENT_StartBackupTaskSession 接口输入参数
 * {@link DHNetSDK#CLIENT_StartBackupTaskSession}
 */
public class NET_IN_START_BACKUP_TASK_SESSION extends SdkStructure{
	public int               dwSize;
	public int               nGroupID;                         // 任务组ID，0表示不属于任何任务组
	
	public NET_IN_START_BACKUP_TASK_SESSION(){
        this.dwSize = this.size();
    }	
}
