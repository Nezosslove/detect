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

    //失败原因：名称为空
    public static final String FAIL_REASON_NAME_EMPTY = "名称为空";
    //失败原因：编号为空
    public static final String FAIL_REASON_CODE_EMPTY = "编号为空";
    //失败原因：编号为空
    public static final String FAIL_REASON_CODE_REPEAT = "编号重复";
}
