package com.gdctjt.backstage.testdetect.instrument;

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

    //失败原因：设备名称长度限50字内
    public static final String FAIL_REASON_NAME_LENGTH = "设备名称长度限50字内";
    //失败原因：设备编号长度限50字内
    public static final String FAIL_REASON_CODE_LENGTH = "设备编号长度限50字内";
    //失败原因：品牌型号长度限50字内
    public static final String FAIL_REASON_BRAND_MODEL_LENGTH = "品牌型号长度限50字内";
    //失败原因：试验类型长度限20字内
    public static final String FAIL_REASON_TEST_TYPE_LENGTH = "试验类型长度限20字内";
    //失败原因：日期格式必须为yyyy-MM-dd
    public static final String FAIL_REASON_DATE_FORMAT = "日期格式必须为yyyy-MM-dd";
    //失败原因：必填项不能为空
    public static final String FAIL_REASON_EMPTY = "必填项不能为空";
    //失败原因：所属机构不存在
    public static final String FAIL_REASON_DEPT_NOT_EXIST = "所属机构在系统中不存在";
}
