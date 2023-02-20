package com.gdctjt.backstage.testdetect.instrument;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/**
 * @author houxiaohui
 * @date 2022/6/29 15:38
 */
@Data
public class InstrumentExcelForm implements Serializable
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "仪器编号(必填)", width = 20)
    private String code;

    @Excel(name = "仪器名称(必填)", width = 20)
    private String name;

    @Excel(name = "管理部门(必填)", width = 30)
    private String deptName;
}
