package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;

import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;
import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK.SdkStructure;
/**
 * 
 * @author 119178
 * CLIENT_AttachBackupTaskState接口输入参数
 * {@link DHNetSDK#CLIENT_AttachBackupTaskState}
 */
public class NET_OUT_ATTACH_BACKUP_STATE extends SdkStructure{
	public int                   dwSize;
	
	public NET_OUT_ATTACH_BACKUP_STATE(){
        this.dwSize = this.size();
    }
}
