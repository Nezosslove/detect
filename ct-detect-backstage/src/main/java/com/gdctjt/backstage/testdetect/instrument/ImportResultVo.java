package com.gdctjt.backstage.testdetect.instrument;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/29 15:30
 */
@Data
@ApiModel("导入结果汇总")
public class ImportResultVo
{
    @ApiModelProperty(value="更新数")
    int addNum = 0;

    @ApiModelProperty(value="更新数")
    int updateNum = 0;

    @ApiModelProperty(value="失败数")
    int failNum = 0;

    @ApiModelProperty(value="导入失败行号和原因列表")
    List<ImportResult> importResultList;
}
