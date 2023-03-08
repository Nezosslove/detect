package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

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
}
