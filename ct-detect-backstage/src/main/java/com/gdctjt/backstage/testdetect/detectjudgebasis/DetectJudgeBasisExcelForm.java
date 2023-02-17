package com.gdctjt.backstage.testdetect.detectjudgebasis;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/**
 * @author liuxuxin
 * @date 2023-02-16 17:17:38
 */
@Data
public class DetectJudgeBasisExcelForm implements Serializable
{
    private static final long serialVersionUID = 1L;

    @Excel(name = "编号")
    private String code;

    @Excel(name = "文号")
    private String documentNo;
}
