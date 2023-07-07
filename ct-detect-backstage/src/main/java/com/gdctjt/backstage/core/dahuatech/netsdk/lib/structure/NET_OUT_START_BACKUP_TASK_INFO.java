package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.SdkStructure;
/**
 * 
 * @author 119178
 * CLIENT_StartBackupTask接口输入参数
 * {@link DHNetSDK#CLIENT_StartBackupTask}
 */
public class NET_OUT_START_BACKUP_TASK_INFO extends SdkStructure{
	
	public int               dwSize;
	
	public NET_OUT_START_BACKUP_TASK_INFO(){
        this.dwSize = this.size();
    }
}
