package com.gdctjt.backstage.testdetect.instrumentpassword;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * 设备VO
 * @author leiyunhong
 */
@Data
@ApiModel("仪器设备VO")
public class InstrumentVO
{
    @ApiModelProperty(value="id")
    private String id;

    @ApiModelProperty(value="编号")
    private String code;

    @ApiModelProperty(value="名称")
    private String name;

    @ApiModelProperty(value="品牌型号")
    private String brandModel;

    @ApiModelProperty(value="所属机构id")
    private String deptId;

    @ApiModelProperty(value = "所属机构名称")
    private String deptName;

    @ApiModelProperty(value="型号字典")
    private String instrumentType;

    @ApiModelProperty(value = "密码数量")
    private Long passwordNumber;

    @ApiModelProperty(value="创建人")
    private String createBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value="创建时间")
    private Date createDate;

    @ApiModelProperty(value="更新人")
    private String updateBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value="更新时间")
    private Date updateDate;

    @ApiModelProperty(value="设备密码管理列表")
    List<InstrumentPassword> instrumentPasswordList;

    @ApiModelProperty(value="待删除的设备密码ids")
    List<String> removeIds;
}
