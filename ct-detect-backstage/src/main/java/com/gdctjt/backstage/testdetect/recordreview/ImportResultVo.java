package com.gdctjt.backstage.testdetect.recordreview;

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

    @ApiModelProperty(value="错误提示")
    private String failMsg;

    // 错误提示：该表不支持导入
    public static final String FAIL_MSG_NOT_SUPPORT = "该表不支持导入";
    // 错误提示：导入格式有误，请按【记录表查询】模块【导出数据】的表格格式进行导入
    public static final String FAIL_MSG_FORMAT_ERROR = "导入格式有误，请按【记录表查询】模块【导出数据】的表格格式进行导入";
}
