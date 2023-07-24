package com.gdctjt.backstage.core.netsdkcommon;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 录像文件信息
 * @author leiyunhong
 * @date 2023-07-11 10:57:10
 */
@Data
public class FileData
{
    /**
     * 录像文件名称
     */
    private String filename;
    /**
     * 文件大小
     */
    private Integer size;
    /**
     * 文件开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    private Date startDate;
    /**
     * 文件结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    private Date stopDate;
}
