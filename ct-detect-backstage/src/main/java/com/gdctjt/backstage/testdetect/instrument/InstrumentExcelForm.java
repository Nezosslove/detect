package com.gdctjt.backstage.testdetect.instrument;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author houxiaohui
 * @date 2022/6/29 15:38
 */
@Data
public class InstrumentExcelForm implements Serializable
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "仪器设备名称(必填)", width = 20)
    private String name;

    @Excel(name = "仪器设备编号(必填)", width = 20)
    private String code;

    @Excel(name = "所属机构(必填)", width = 30)
    private String deptName;

    @Excel(name = "品牌型号", width = 30)
    private String brandModel;

    @Excel(name = "购买日期", width = 30, format = "yyyy-MM-dd")
    private Date purchasingDate;

    @Excel(name = "试验类型", width = 30)
    private String testType;
}
