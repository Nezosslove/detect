package com.gdctjt.backstage.testdetect.taskregister;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/**
 * @author liuxuxin
 * @date 2023-02-15 16:06:52
 */
@Data
public class TaskRegisterExcelForm implements Serializable
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "任务名称(必填)", width = 25)
    private String taskRegisterName;

    @Excel(name = "是否桥梁检测(必填)", width = 25)
    private String isBridgeDetect;

    @Excel(name = "任务日期(必填)", width = 30)
    public String taskDate;

    @Excel(name = "指派的检测人(必填)", width = 25)
    private String userNames;

    @Excel(name = "指派的记录人", width = 25)
    private String recordUserName;

    @Excel(name = "指派的复核人", width = 25)
    private String reviewUserName;

    @Excel(name = "任务完成状态(必填)", width = 25)
    private String status;
}
