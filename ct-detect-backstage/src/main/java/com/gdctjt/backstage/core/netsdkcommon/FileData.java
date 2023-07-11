package com.gdctjt.backstage.core.netsdkcommon;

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
    private Date startDate;
    /**
     * 文件结束时间
     */
    private Date stopDate;
}
