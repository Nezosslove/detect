package com.gdctjt.backstage.core.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Excel替换内容存储对象
 * @author yekuncai
 * @date 2023/02/07 13:40
 */
@Data
@ApiModel
public class ExcelReplaceDataVO
{
    @ApiModelProperty(value="Excel单元格行")
    private int row;

    @ApiModelProperty(value="Excel单元格列")
    private int column;

    @ApiModelProperty(value="替换的关键字")
    private String key;

    @ApiModelProperty(value="替换的文本")
    private String value;
}