package com.gdctjt.backstage.testdetect.offlinedetect;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.feign.common.vo.BaseEntityVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;
import java.util.Date;
import java.util.List;

/**
 * 离线检测上传数据DTO
 * @author leiyunhong
 * @date 2022-08-30 09:55:41
 */
@Data
public class OfflineDetectUploadDTO extends BaseEntityVO
{
    @ApiModelProperty(value="创建人")
    public String createBy;

    @ApiModelProperty(value="更新人")
    public String updateBy;

    /* 实验检测 */
    @ApiModelProperty(value="任务登记id")
    private String taskRegisterId;

    @ApiModelProperty(value="工程名称")
    private String projectName;

    @ApiModelProperty(value="任务登记名称")
    public String taskRegisterName;

    @ApiModelProperty(value="工程id")
    public String projectId;

    @ApiModelProperty(value="记录编号")
    private String recordCode;

    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @ApiModelProperty(value="记录日期")
    private Date recordDate;

    @ApiModelProperty(value="记录表配置id")
    private String recordChartConfigId;

    @ApiModelProperty(value="全表名称（带编号）")
    private String fullTableName;

    @ApiModelProperty(value="表名称")
    private String tableName;

    //前端据此进行跳转到对应的表
    @ApiModelProperty(value="模板")
    private String template;

    @ApiModelProperty(value = "状态")
    private String status;

    @ApiModelProperty(value = "创建人用户Id")
    private String createUserId;

    @ApiModelProperty(value = "主要仪器")
    private String instrumentCode;

    @ApiModelProperty(value="记录")
    @Column(columnDefinition = ("text COMMENT '记录'"))
    private String recordUserName;

    @ApiModelProperty(value = "记录人id")
    private String recordUserId;

    @ApiModelProperty(value = "检测人")
    private String userNames;

    @ApiModelProperty(value = "检测人ids")
    private String userIds;

    @ApiModelProperty(value="复核")
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"复核"})
    private String reviewUserName;

    @ApiModelProperty(value = "复核id")
    private String reviewUserId;

    @ApiModelProperty(value = "页id排序")
    private String tableRealId;
    /**
     * 记录表
     */
    private List<Object> pageSaveList;
    /**
     * 记录人
     */
    private List<RecordUser> signRecordSaveList;
    /**
     * 记录人签名删除列表
     */
    private List<RecordUser> signRecordRemoveList;
    /**
     * 检测人
     */
    private List<DetectUser> signDetectSaveList;
    /**
     * 检测人签名删除列表
     */
    private List<DetectUser> signDetectRemoveList;
    /**
     * 复核人
     */
    private List<ReviewUser> signReviewSaveList;
    /**
     * 复核人签名删除列表
     */
    private List<ReviewUser> signReviewRemoveList;
    /**
     * 页面作废列表
     */
    private List<OfflineTrialCheckTableCancelDTO> pageCancelList;

    @Data
    public static class OfflineTrialCheckTableCancelDTO
    {
        public String id;
        public String recordReviewId;
        public String updateBy;
        public String updateDate;

    }
}
