package com.gdctjt.feign.backstage.originalrecordexport;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;
import java.time.LocalDateTime;

/**
 * @author linjianhui
 * @date 2022-06-21 13:52:16
 */
@Data
@ApiModel(value = "修改痕迹DTO")
public class ReviseRecordVO
{
    @ApiModelProperty(value = "序号")
    String sort;

    @ApiModelProperty(value = "第几页")
    Integer pageNo;

    @ApiModelProperty(value = "记录编号")
    String recordCode;

    @ApiModelProperty(value = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    LocalDateTime reviseDate;

    @ApiModelProperty(value = "字段名称(中文)")
    private String fieldChineseName;

    @ApiModelProperty(value = "字段名称")
    String fieldName;

    @ApiModelProperty(value = "单元格位置")
    String fieldValue;

    @ApiModelProperty(value = "修改前内容")
    String reviseBefore;

    @ApiModelProperty(value = "修改后内容")
    String reviseAfter;

    @ApiModelProperty(value = "修改人")
    String reviseUserName;

    @ApiModelProperty(value = "签名sessionId")
    String signSessionId;
}
