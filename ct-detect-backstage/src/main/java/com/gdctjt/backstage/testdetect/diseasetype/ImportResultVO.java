package com.gdctjt.backstage.testdetect.diseasetype;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 病害类型导入结果汇总
 * @author yeguanhong
 * @date 2022-09-09 15:39:42
 */
@Data
@ApiModel("导入结果汇总")
public class ImportResultVO
{

    @ApiModelProperty(value="成功数")
    int successNum = 0;

    @ApiModelProperty(value="失败数")
    int failNum = 0;

    @ApiModelProperty(value="导入失败行列号、数据值和原因列表")
    List<ImportResult> importResultList;
}
