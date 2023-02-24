package com.gdctjt.backstage.testdetect.taskregister;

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

    //失败原因：导入格式有误，请按【项目管理】模块【导出任务】的表格格式进行导入
    public static final String FAIL_MSG_ERROR = "导入格式有误，请按【项目管理】模块【导出任务】的表格格式进行导入";
    //失败原因：导入文件中有重复的任务名称
    public static final String FAIL_MSG_TASK_EXIST = "导入文件中有重复的任务名称";
}
