package com.gdctjt.backstage.testdetect.diseasetype;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 病害类型导入结果
 * @author yeguanhong
 * @date 2022-09-09 15:37:57
 */
@Data
@ApiModel("病害类型导入结果")
public class ImportResult
{
    @ApiModelProperty(value="第几列")
    private int colNo;

    @ApiModelProperty(value="第几行")
    private int lineNo;

    @ApiModelProperty(value="数据值")
    private String data;

    @ApiModelProperty(value="失败原因")
    private String failReason;

    //失败原因：名称为空
    public static final String FAIL_REASON_NAME_REPEAT = "数据已存在";

    //失败原因：上级类型为空
    public static final String FAIL_REASON_NAME_PREBLANK = "上级类型为空";
}
