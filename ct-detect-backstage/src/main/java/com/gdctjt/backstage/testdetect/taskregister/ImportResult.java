package com.gdctjt.backstage.testdetect.taskregister;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yekuncai
 * @date 2023/2/23 16:32
 */
@Data
@ApiModel("导入结果")
public class ImportResult
{
    @ApiModelProperty(value="第几行")
    private int lineNo;

    @ApiModelProperty(value="失败原因")
    private String failReason;

    // 是
    public static final String YES = "是";
    // 否
    public static final String NO = "否";
    // 未完成
    public static final String TASK_REGISTER_STATUS_NOTCOMPLETE = "未完成";
    // 已完成
    public static final String TASK_REGISTER_STATUS_COMPLETED = "已完成";

    //失败原因：必填项不能为空
    public static final String FAIL_REASON_EMPTY = "必填项不能为空";
    //失败原因：是否桥梁检测格式不符
    public static final String FAIL_REASON_IS_NOT_BRIDGE_DETECT = "是否桥梁检测格式不符";
    //失败原因：XXX在系统中不存在（用户姓名）
    public static final String FAIL_REASON_USER_NAME_NOT_EXIST = "在系统中不存在";
    //失败原因：任务日期格式不符
    public static final String FAIL_REASON_TASK_DATE = "任务日期格式不符";
    //失败原因：任务完成状态格式不符
    public static final String FAIL_REASON_STATUS = "任务完成状态格式不符";
}
