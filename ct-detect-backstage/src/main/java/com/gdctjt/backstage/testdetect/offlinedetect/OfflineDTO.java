package com.gdctjt.backstage.testdetect.offlinedetect;

import lombok.Data;

import java.util.List;

/**
 * 离线上传数据DTO
 * @author leiyunhong
 * @date 2022-10-20 09:48:04
 */
@Data
public class OfflineDTO
{
    private String appSystemType;
    private String outIp;
    private String appVersionCode;
    List<OfflineDetectUploadDTO> listJsonSaveList;
}
