package com.gdctjt.backstage.testdetect.recordreview;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author houxiaohui
 * @date 2022/6/29 16:32
 */
@Data
@ApiModel("导入结果")
public class ImportResult
{
    @ApiModelProperty(value="第几行")
    private int lineNo;

    @ApiModelProperty(value="失败原因")
    private String failReason;

    //失败原因：必填项长度限50字内
    public static final String FAIL_REASON_LENGTH = "必填项长度限50字内";
    //失败原因：必填项不能为空
    public static final String FAIL_REASON_EMPTY = "必填项不能为空";
    //失败原因：部门不存在
    public static final String FAIL_REASON_DEPT_NOT_EXIST = "管理部门名称在系统中不存在";
}
