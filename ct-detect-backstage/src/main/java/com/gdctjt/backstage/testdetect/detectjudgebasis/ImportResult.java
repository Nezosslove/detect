package com.gdctjt.backstage.testdetect.detectjudgebasis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author liuxuxin
 * @date 2023-02-17 09:00:50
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
    //失败原因：文号为空
    public static final String FAIL_REASON_DOCUMENT_NO_EMPTY = "文号为空";
    //失败原因：文号重复
    public static final String FAIL_REASON_DOCUMENT_NO_REPEAT = "文号重复";
}
