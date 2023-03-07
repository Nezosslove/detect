package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yekuncai
 * @date 2023/2/23 16:32
 */
@Data
@ApiModel("导入结果汇总")
public class ImportResultVo
{
    @ApiModelProperty(value="新增数")
    int addNum = 0;

    @ApiModelProperty(value="更新数")
    int updateNum = 0;

    @ApiModelProperty(value="失败数")
    int failNum = 0;

    @ApiModelProperty(value="导入失败行号和原因列表")
    List<ImportResult> importResultList;

    @ApiModelProperty(value="失败原因")
    private String failMsg;

    //如果导入的内容格式与导入模板不符，则不导入，提示：导入格式有误，请按【导出】的表格格式进行导入
    public static final String FAIL_MSG_ERROR = "导入格式有误，请按【导出】的表格格式进行导入";
}
