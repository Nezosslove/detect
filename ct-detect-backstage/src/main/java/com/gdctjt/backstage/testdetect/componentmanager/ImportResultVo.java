package com.gdctjt.backstage.testdetect.componentmanager;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 导入结果
 * @author leiyunhong
 * @date 2022-09-07 10:16:03
 */
@Data
@ApiModel("导入结果汇总")
public class ImportResultVo
{

    @ApiModelProperty(value="成功数")
    int successNum = 0;

    @ApiModelProperty(value="失败数")
    int failNum = 0;

    @ApiModelProperty(value="导入失败行列号、数据值和原因列表")
    List<ImportResult> importResultList;
}
