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

    @Excel(name = "序号", width= 6)
    private String serialNumber;

    @Excel(name = "编号")
    private String code;

    @Excel(name = "名称")
    private String name;
}
