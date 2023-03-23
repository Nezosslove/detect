package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow.TunnelTechnicalStatusRow;
import com.gdctjt.core.annotation.Dict;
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

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 隧道技术状况试验检测记录表
 * @author houxiaohui
 * @date 2022/6/17 16:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_tunnel_technical_status")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@SQLDelete(sql = "update bs_tb_tunnel_technical_status set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_tunnel_technical_status set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "TunnelTechnicalStatus", name = "隧道技术状况试验检测记录表")
public class TunnelTechnicalStatus extends BackEntity
{
    @ApiModelProperty(value="试验检测实体id")
    @Column(columnDefinition = ("varchar(64) COMMENT '试验检测实体id'"))
    private String recordReviewId;

    @ApiModelProperty(value="总页数")
    @Column(columnDefinition = ("integer(2) COMMENT '总页数'"))
    private Integer totalPage;

    @ApiModelProperty(value="表编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '表编号'"))
    private String tableCodes;

    @ApiModelProperty(value="检测单位")
    @Column(columnDefinition = ("varchar(255) COMMENT '检测单位'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测单位"})
    private String deptName;

    @ApiModelProperty(value="记录编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"记录编号"})
    private String recordCode;

    @ApiModelProperty(value="隧道名称")
    @Column(columnDefinition = ("text COMMENT '隧道名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"隧道名称"})
    private String tunnelName;

    @ApiModelProperty(value="路线名称")
    @Column(columnDefinition = ("text COMMENT '路线名称'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"路线名称"})
    private String lineName;

    @ApiModelProperty(value="委托/任务编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '委托/任务编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"委托/任务编号"})
    private String taskCode;

    @ApiModelProperty(value="仪器名称及编号")
    @Column(columnDefinition = ("text COMMENT '仪器名称及编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"仪器名称及编号"})
    private String instrumentCode;

    @ApiModelProperty(value="检测环境")
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测环境"})
    @Column(columnDefinition = ("text COMMENT '检测环境'"))
    private String detectInstrument;

    @Dict("JCYJ")
    @ApiModelProperty(value="检测依据")
    @Column(columnDefinition = ("text COMMENT '检测依据'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测依据"})
    private String detectBasis;

    @ApiModelProperty(value="检测日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '检测日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测日期"})
    private Date detectDate;

    @ApiModelProperty(value="检测人姓名")
    @Column(columnDefinition = ("text COMMENT '检测人姓名'"))
    private String detectUserNames;

    @ApiModelProperty(value="检测人ids")
    @Column(columnDefinition = ("text COMMENT '检测人ids'"))
    private String detectUserIds;

    @ApiModelProperty(value="记录日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '记录日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"日期"})
    private Date recordDate;

    @Transient
    @ApiModelProperty(value="行数据")
    private List<TunnelTechnicalStatusRow> rowList = new ArrayList<>();

    @Transient
    @ApiModelProperty(value="第几页")
    private Integer pageNo;

    @Transient
    private String type = "TunnelTechnicalStatus";
}
