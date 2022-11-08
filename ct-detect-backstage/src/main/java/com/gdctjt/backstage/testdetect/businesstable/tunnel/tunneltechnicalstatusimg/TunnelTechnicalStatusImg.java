package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;

/**
 * @author houxiaohui
 * @date 2022/6/17 16:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_tunnel_technical_status_img")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@SQLDelete(sql = "update bs_tb_tunnel_technical_status_img set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_tunnel_technical_status_img set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "TunnelTechnicalStatusImg", name = "隧道技术状况试验检测记录表（附图）")
public class TunnelTechnicalStatusImg extends BackEntity
{
    @ApiModelProperty(value="试验检测实体id")
    @Column(columnDefinition = ("varchar(64) COMMENT '试验检测实体id'"))
    private String recordReviewId;

    @Range(min = 1)
    @ApiModelProperty(value="第几页")
    @Column(columnDefinition = ("integer(2) COMMENT '第几页'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"第几页"})
    private Integer pageNo;

    @Range(min = 1)
    @ApiModelProperty(value="总页数")
    @Column(columnDefinition = ("integer(2) COMMENT '总页数'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"总页数"})
    private Integer totalPage;

    @ApiModelProperty(value="表编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '表编号'"))
    private String tableCodes;

    @ApiModelProperty(value="检测单位")
    @Column(columnDefinition = ("varchar(255) COMMENT '检测单位'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测单位"})
    private String deptName;

    @ApiModelProperty(value="记录编号")
    @Column(columnDefinition = ("varchar(100) COMMENT '记录编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"记录编号"})
    private String recordCode;

    @ApiModelProperty(value="隧道名称")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '隧道名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"隧道名称"})
    private String tunnelName;

    @ApiModelProperty(value="路线名称")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '路线名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"路线名称"})
    private String lineName;

    @ApiModelProperty(value="构件名称")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '构件名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"构件名称"})
    private String componentName;

    @ApiModelProperty(value="照片/图编号")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(100) COMMENT '照片/图编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"照片/图编号"})
    private String photoCode;

    @ApiModelProperty(value="病害位置及数量")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(100) COMMENT '病害位置及数量'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"病害位置及数量"})
    private String diseaseLocation;

    @ApiModelProperty(value="检测日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("varchar(100) COMMENT '检测日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测日期"})
    private String detectDate;

    @ApiModelProperty(value="构件编号1")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '构件编号1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"构件编号", "第1列"})
    private String componentCode1;

    @ApiModelProperty(value="病害类型1")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第1列"})
    private String diseaseType1;

    @ApiModelProperty(value="图片编号1")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第1列"})
    private String imgCode1;

    @ApiModelProperty(value="病害记录页码1")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害记录页码1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害记录页码", "第1列"})
    private String diseasePage1;

    @ApiModelProperty(value="构件编号2")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '构件编号2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"构件编号", "第2列"})
    private String componentCode2;

    @ApiModelProperty(value="病害类型2")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第2列"})
    private String diseaseType2;

    @ApiModelProperty(value="图片编号2")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第2列"})
    private String imgCode2;

    @ApiModelProperty(value="病害记录页码2")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害记录页码2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害记录页码", "第2列"})
    private String diseasePage2;

    @ApiModelProperty(value="构件编号3")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '构件编号3'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"构件编号", "第3列"})
    private String componentCode3;

    @ApiModelProperty(value="病害类型3")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型3'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第3列"})
    private String diseaseType3;

    @ApiModelProperty(value="图片编号3")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号3'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第3列"})
    private String imgCode3;

    @ApiModelProperty(value="病害记录页码3")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害记录页码3'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害记录页码", "第3列"})
    private String diseasePage3;

    @ApiModelProperty(value="构件编号4")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '构件编号4'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"构件编号", "第4列"})
    private String componentCode4;

    @ApiModelProperty(value="病害类型4")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型4'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第4列"})
    private String diseaseType4;

    @ApiModelProperty(value="图片编号4")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号4'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第4列"})
    private String imgCode4;

    @ApiModelProperty(value="病害记录页码4")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害记录页码4'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害记录页码", "第4列"})
    private String diseasePage4;

    @ApiModelProperty(value="示意图1")
    @Length(max = 255)
    @Column(columnDefinition = ("varchar(255) COMMENT '示意图1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"示意图", "第1列"})
    private String imgSessionId1;

    @ApiModelProperty(value="示意图2")
    @Length(max = 255)
    @Column(columnDefinition = ("varchar(255) COMMENT '示意图2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"示意图", "第2列"})
    private String imgSessionId2;

    @ApiModelProperty(value="示意图3")
    @Length(max = 255)
    @Column(columnDefinition = ("varchar(255) COMMENT '示意图3'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"示意图", "第3列"})
    private String imgSessionId3;

    @ApiModelProperty(value="示意图4")
    @Length(max = 255)
    @Column(columnDefinition = ("varchar(255) COMMENT '示意图4'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"示意图", "第4列"})
    private String imgSessionId4;

    @ApiModelProperty(value="记录日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '记录日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"日期"})
    private Date recordDate;

    @ApiModelProperty(value="检测人姓名")
    @Column(columnDefinition = ("varchar(1000) COMMENT '检测人姓名'"))
    private String detectUserNames;

    @ApiModelProperty(value="检测人ids")
    @Column(columnDefinition = ("varchar(1000) COMMENT '检测人ids'"))
    private String detectUserIds;

    @Transient
    private String type = "TunnelTechnicalStatusImg";
}
