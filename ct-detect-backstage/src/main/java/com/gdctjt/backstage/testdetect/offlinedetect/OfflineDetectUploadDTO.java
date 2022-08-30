package com.gdctjt.backstage.testdetect.offlinedetect;

import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import lombok.Data;

import java.util.List;

/**
 * 离线检测上传数据DTO
 * @author leiyunhong
 * @date 2022-08-30 09:55:41
 */
@Data
public class OfflineDetectUploadDTO
{
    /**
     * 实验检测
     */
    private RecordReview recordReview;
    /**
     * 记录表
     */
    private List<Object> tableList;
    /**
     * 记录人
     */
    private List<RecordUser> recordUserList;
    /**
     * 检测人
     */
    private List<DetectUser> detectUserList;
    /**
     * 复核人
     */
    private List<ReviewUser> reviewUserList;
}
