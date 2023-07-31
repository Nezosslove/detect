package com.gdctjt.backstage.testdata.detectmdbdata;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 实验检测图表数据
 * @author leiyunhong
 */
@Data
@Document(collection = "detectMdbData")
public class DetectMdbData implements Serializable
{
    /**
     * 设备编号
     */
    private String instrumentCode;
    /**
     * 试验数据回传记录id
     */
    private String dataReturnRecordId;
    /**
     * 曲线编号
     */
    private String testNo;
    /**
     * x轴数据
     */
    private BigDecimal xData;
    /**
     * y轴数据
     */
    private BigDecimal yData;
}
