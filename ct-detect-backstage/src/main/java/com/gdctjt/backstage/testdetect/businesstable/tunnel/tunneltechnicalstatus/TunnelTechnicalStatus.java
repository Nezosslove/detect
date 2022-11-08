package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import com.gdctjt.core.model.BackEntity;
import com.gdctjt.core.model.BigDecimalSerializer;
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
import java.math.BigDecimal;
import java.util.Date;

/**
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

    @ApiModelProperty(value="委托/任务编号")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(20) COMMENT '委托/任务编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"委托/任务编号"})
    private String taskCode;

    @ApiModelProperty(value="仪器名称及编号")
    @Length(max = 100)
    @Column(columnDefinition = ("varchar(100) COMMENT '仪器名称及编号'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"仪器名称及编号"})
    private String instrumentCode;

    @ApiModelProperty(value="检测环境")
    @Length(max = 20)
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测环境"})
    @Column(columnDefinition = ("varchar(20) COMMENT '检测环境'"))
    private String detectInstrument;

    @ApiModelProperty(value="检测依据")
    @Length(max = 100)
    @Column(columnDefinition = ("varchar(100) COMMENT '检测依据'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测依据"})
    private String detectBasis;

    @ApiModelProperty(value="检测日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("varchar(100) COMMENT '检测日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"检测日期"})
    private String detectDate;

    @ApiModelProperty(value="部件名称第1行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第1行"})
    private String partNameRow1;

    @ApiModelProperty(value="部件名称第2行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第2行"})
    private String partNameRow2;

    @ApiModelProperty(value="部件名称第3行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第3行"})
    private String partNameRow3;

    @ApiModelProperty(value="部件名称第4行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第4行"})
    private String partNameRow4;

    @ApiModelProperty(value="部件名称第5行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第5行"})
    private String partNameRow5;

    @ApiModelProperty(value="部件名称第6行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第6行"})
    private String partNameRow6;

    @ApiModelProperty(value="部件名称第7行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第7行"})
    private String partNameRow7;

    @ApiModelProperty(value="部件名称第8行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第8行"})
    private String partNameRow8;

    @ApiModelProperty(value="部件名称第9行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第9行"})
    private String partNameRow9;

    @ApiModelProperty(value="部件名称第10行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第10行"})
    private String partNameRow10;

    @ApiModelProperty(value="部件名称第11行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第11行"})
    private String partNameRow11;

    @ApiModelProperty(value="部件名称第12行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第12行"})
    private String partNameRow12;

    @ApiModelProperty(value="部件名称第13行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第13行"})
    private String partNameRow13;

    @ApiModelProperty(value="部件名称第14行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第14行"})
    private String partNameRow14;

    @ApiModelProperty(value="部件名称第15行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第15行"})
    private String partNameRow15;

    @ApiModelProperty(value="部件名称第16行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第16行"})
    private String partNameRow16;

    @ApiModelProperty(value="部件名称第17行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '部件名称第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第17行"})
    private String partNameRow17;

    @ApiModelProperty(value="里程桩号第1行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第1行"})
    private String mileageRow1;

    @ApiModelProperty(value="里程桩号第2行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第2行"})
    private String mileageRow2;

    @ApiModelProperty(value="里程桩号第3行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第3行"})
    private String mileageRow3;

    @ApiModelProperty(value="里程桩号第4行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第4行"})
    private String mileageRow4;

    @ApiModelProperty(value="里程桩号第5行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第5行"})
    private String mileageRow5;

    @ApiModelProperty(value="里程桩号第6行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第6行"})
    private String mileageRow6;

    @ApiModelProperty(value="里程桩号第7行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第7行"})
    private String mileageRow7;

    @ApiModelProperty(value="里程桩号第8行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第8行"})
    private String mileageRow8;

    @ApiModelProperty(value="里程桩号第9行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第9行"})
    private String mileageRow9;

    @ApiModelProperty(value="里程桩号第10行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第10行"})
    private String mileageRow10;

    @ApiModelProperty(value="里程桩号第11行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第11行"})
    private String mileageRow11;

    @ApiModelProperty(value="里程桩号第12行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第12行"})
    private String mileageRow12;

    @ApiModelProperty(value="里程桩号第13行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第13行"})
    private String mileageRow13;

    @ApiModelProperty(value="里程桩号第14行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第14行"})
    private String mileageRow14;

    @ApiModelProperty(value="里程桩号第15行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第15行"})
    private String mileageRow15;

    @ApiModelProperty(value="里程桩号第16行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第16行"})
    private String mileageRow16;

    @ApiModelProperty(value="里程桩号第17行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '里程桩号第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第17行"})
    private String mileageRow17;

    @ApiModelProperty(value="位置第1行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第1行"})
    private String positionRow1;

    @ApiModelProperty(value="位置第2行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第2行"})
    private String positionRow2;

    @ApiModelProperty(value="位置第3行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第3行"})
    private String positionRow3;

    @ApiModelProperty(value="位置第4行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第4行"})
    private String positionRow4;

    @ApiModelProperty(value="位置第5行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第5行"})
    private String positionRow5;

    @ApiModelProperty(value="位置第6行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第6行"})
    private String positionRow6;

    @ApiModelProperty(value="位置第7行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第7行"})
    private String positionRow7;

    @ApiModelProperty(value="位置第8行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第8行"})
    private String positionRow8;

    @ApiModelProperty(value="位置第9行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第9行"})
    private String positionRow9;

    @ApiModelProperty(value="位置第10行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第10行"})
    private String positionRow10;

    @ApiModelProperty(value="位置第11行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第11行"})
    private String positionRow11;

    @ApiModelProperty(value="位置第12行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第12行"})
    private String positionRow12;

    @ApiModelProperty(value="位置第13行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第13行"})
    private String positionRow13;

    @ApiModelProperty(value="位置第14行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第14行"})
    private String positionRow14;

    @ApiModelProperty(value="位置第15行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第15行"})
    private String positionRow15;

    @ApiModelProperty(value="位置第16行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第16行"})
    private String positionRow16;

    @ApiModelProperty(value="位置第17行")
    @Length(max = 50)
    @Column(columnDefinition = ("varchar(50) COMMENT '位置第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"位置", "第17行"})
    private String positionRow17;

    @ApiModelProperty(value="病害类型第1行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第1行"})
    private String diseaseTypeRow1;

    @ApiModelProperty(value="病害类型第2行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第2行"})
    private String diseaseTypeRow2;

    @ApiModelProperty(value="病害类型第3行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第3行"})
    private String diseaseTypeRow3;

    @ApiModelProperty(value="病害类型第4行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第4行"})
    private String diseaseTypeRow4;

    @ApiModelProperty(value="病害类型第5行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第5行"})
    private String diseaseTypeRow5;

    @ApiModelProperty(value="病害类型第6行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第6行"})
    private String diseaseTypeRow6;

    @ApiModelProperty(value="病害类型第7行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第7行"})
    private String diseaseTypeRow7;

    @ApiModelProperty(value="病害类型第8行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第8行"})
    private String diseaseTypeRow8;

    @ApiModelProperty(value="病害类型第9行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第9行"})
    private String diseaseTypeRow9;

    @ApiModelProperty(value="病害类型第10行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第10行"})
    private String diseaseTypeRow10;

    @ApiModelProperty(value="病害类型第11行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第11行"})
    private String diseaseTypeRow11;

    @ApiModelProperty(value="病害类型第12行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第12行"})
    private String diseaseTypeRow12;

    @ApiModelProperty(value="病害类型第13行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第13行"})
    private String diseaseTypeRow13;

    @ApiModelProperty(value="病害类型第14行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第14行"})
    private String diseaseTypeRow14;

    @ApiModelProperty(value="病害类型第15行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第15行"})
    private String diseaseTypeRow15;

    @ApiModelProperty(value="病害类型第16行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第16行"})
    private String diseaseTypeRow16;

    @ApiModelProperty(value="病害类型第17行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '病害类型第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第17行"})
    private String diseaseTypeRow17;

    @ApiModelProperty(value="病害数量第1行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第1行"})
    private BigDecimal diseaseNumRow1;

    @ApiModelProperty(value="病害数量第2行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第2行"})
    private BigDecimal diseaseNumRow2;

    @ApiModelProperty(value="病害数量第3行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第3行"})
    private BigDecimal diseaseNumRow3;

    @ApiModelProperty(value="病害数量第4行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第4行"})
    private BigDecimal diseaseNumRow4;

    @ApiModelProperty(value="病害数量第5行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第5行"})
    private BigDecimal diseaseNumRow5;

    @ApiModelProperty(value="病害数量第6行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第6行"})
    private BigDecimal diseaseNumRow6;

    @ApiModelProperty(value="病害数量第7行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第7行"})
    private BigDecimal diseaseNumRow7;

    @ApiModelProperty(value="病害数量第8行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第8行"})
    private BigDecimal diseaseNumRow8;

    @ApiModelProperty(value="病害数量第9行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第9行"})
    private BigDecimal diseaseNumRow9;

    @ApiModelProperty(value="病害数量第10行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第10行"})
    private BigDecimal diseaseNumRow10;

    @ApiModelProperty(value="病害数量第11行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第11行"})
    private BigDecimal diseaseNumRow11;

    @ApiModelProperty(value="病害数量第12行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第12行"})
    private BigDecimal diseaseNumRow12;

    @ApiModelProperty(value="病害数量第13行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第13行"})
    private BigDecimal diseaseNumRow13;

    @ApiModelProperty(value="病害数量第14行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第14行"})
    private BigDecimal diseaseNumRow14;

    @ApiModelProperty(value="病害数量第15行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第15行"})
    private BigDecimal diseaseNumRow15;

    @ApiModelProperty(value="病害数量第16行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第16行"})
    private BigDecimal diseaseNumRow16;

    @ApiModelProperty(value="病害数量第17行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第17行"})
    private BigDecimal diseaseNumRow17;

    @ApiModelProperty(value="面积第1行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第1行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow1;

    @ApiModelProperty(value="面积第2行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第2行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow2;

    @ApiModelProperty(value="面积第3行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第3行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow3;

    @ApiModelProperty(value="面积第4行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第4行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow4;

    @ApiModelProperty(value="面积第5行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第5行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow5;

    @ApiModelProperty(value="面积第6行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第6行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow6;

    @ApiModelProperty(value="面积第7行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第7行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow7;

    @ApiModelProperty(value="面积第8行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第8行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow8;

    @ApiModelProperty(value="面积第9行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第9行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow9;

    @ApiModelProperty(value="面积第10行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第10行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow10;

    @ApiModelProperty(value="面积第11行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第11行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow11;

    @ApiModelProperty(value="面积第12行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第12行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow12;

    @ApiModelProperty(value="面积第13行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第13行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow13;

    @ApiModelProperty(value="面积第14行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第14行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow14;

    @ApiModelProperty(value="面积第15行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第15行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow15;

    @ApiModelProperty(value="面积第16行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第16行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow16;

    @ApiModelProperty(value="面积第17行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '面积第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"面积", "第17行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal areaRow17;

    @ApiModelProperty(value="长度第1行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第1行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow1;

    @ApiModelProperty(value="长度第2行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第2行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow2;

    @ApiModelProperty(value="长度第3行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第3行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow3;

    @ApiModelProperty(value="长度第4行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第4行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow4;

    @ApiModelProperty(value="长度第5行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第5行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow5;

    @ApiModelProperty(value="长度第6行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第6行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow6;

    @ApiModelProperty(value="长度第7行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第7行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow7;

    @ApiModelProperty(value="长度第8行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第8行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow8;

    @ApiModelProperty(value="长度第9行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第9行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow9;

    @ApiModelProperty(value="长度第10行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第10行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow10;

    @ApiModelProperty(value="长度第11行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第11行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow11;

    @ApiModelProperty(value="长度第12行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第12行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow12;

    @ApiModelProperty(value="长度第13行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第13行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow13;

    @ApiModelProperty(value="长度第14行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第14行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow14;

    @ApiModelProperty(value="长度第15行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第15行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow15;

    @ApiModelProperty(value="长度第16行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第16行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow16;

    @ApiModelProperty(value="长度第17行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '长度第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"长度", "第17行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal lengthRow17;

    @ApiModelProperty(value="宽度第1行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第1行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow1;

    @ApiModelProperty(value="宽度第2行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第2行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow2;

    @ApiModelProperty(value="宽度第3行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第3行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow3;

    @ApiModelProperty(value="宽度第4行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第4行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow4;

    @ApiModelProperty(value="宽度第5行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第5行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow5;

    @ApiModelProperty(value="宽度第6行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第6行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow6;

    @ApiModelProperty(value="宽度第7行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第7行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow7;

    @ApiModelProperty(value="宽度第8行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第8行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow8;

    @ApiModelProperty(value="宽度第9行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第9行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow9;

    @ApiModelProperty(value="宽度第10行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第10行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow10;

    @ApiModelProperty(value="宽度第11行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第11行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow11;

    @ApiModelProperty(value="宽度第12行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第12行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow12;

    @ApiModelProperty(value="宽度第13行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第13行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow13;

    @ApiModelProperty(value="宽度第14行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第14行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow14;

    @ApiModelProperty(value="宽度第15行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第15行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow15;

    @ApiModelProperty(value="宽度第16行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第16行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow16;

    @ApiModelProperty(value="宽度第17行")
    @Range(min = 0)
    @Column(columnDefinition = ("decimal(6,2) COMMENT '宽度第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"宽度", "第17行"})
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal widthRow17;

    @ApiModelProperty(value="照片编号第1行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第1行"})
    private String photoCodeRow1;

    @ApiModelProperty(value="照片编号第2行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第2行"})
    private String photoCodeRow2;

    @ApiModelProperty(value="照片编号第3行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第3行"})
    private String photoCodeRow3;

    @ApiModelProperty(value="照片编号第4行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第4行"})
    private String photoCodeRow4;

    @ApiModelProperty(value="照片编号第5行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第5行"})
    private String photoCodeRow5;

    @ApiModelProperty(value="照片编号第6行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第6行"})
    private String photoCodeRow6;

    @ApiModelProperty(value="照片编号第7行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第7行"})
    private String photoCodeRow7;

    @ApiModelProperty(value="照片编号第8行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第8行"})
    private String photoCodeRow8;

    @ApiModelProperty(value="照片编号第9行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第9行"})
    private String photoCodeRow9;

    @ApiModelProperty(value="照片编号第10行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第10行"})
    private String photoCodeRow10;

    @ApiModelProperty(value="照片编号第11行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第11行"})
    private String photoCodeRow11;

    @ApiModelProperty(value="照片编号第12行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第12行"})
    private String photoCodeRow12;

    @ApiModelProperty(value="照片编号第13行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第13行"})
    private String photoCodeRow13;

    @ApiModelProperty(value="照片编号第14行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第14行"})
    private String photoCodeRow14;

    @ApiModelProperty(value="照片编号第15行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第15行"})
    private String photoCodeRow15;

    @ApiModelProperty(value="照片编号第16行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第16行"})
    private String photoCodeRow16;

    @ApiModelProperty(value="照片编号第17行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '照片编号第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第17行"})
    private String photoCodeRow17;

    @ApiModelProperty(value="照片附件第1行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第1行"})
    private String photoSessionIdRow1;

    @ApiModelProperty(value="照片附件第2行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第2行"})
    private String photoSessionIdRow2;

    @ApiModelProperty(value="照片附件第3行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第3行"})
    private String photoSessionIdRow3;

    @ApiModelProperty(value="照片附件第4行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第4行"})
    private String photoSessionIdRow4;

    @ApiModelProperty(value="照片附件第5行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第5行"})
    private String photoSessionIdRow5;

    @ApiModelProperty(value="照片附件第6行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第6行"})
    private String photoSessionIdRow6;

    @ApiModelProperty(value="照片附件第7行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第7行"})
    private String photoSessionIdRow7;

    @ApiModelProperty(value="照片附件第8行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第8行"})
    private String photoSessionIdRow8;

    @ApiModelProperty(value="照片附件第9行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第9行"})
    private String photoSessionIdRow9;

    @ApiModelProperty(value="照片附件第10行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第10行"})
    private String photoSessionIdRow10;

    @ApiModelProperty(value="照片附件第11行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第11行"})
    private String photoSessionIdRow11;

    @ApiModelProperty(value="照片附件第12行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第12行"})
    private String photoSessionIdRow12;

    @ApiModelProperty(value="照片附件第13行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第13行"})
    private String photoSessionIdRow13;

    @ApiModelProperty(value="照片附件第14行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第14行"})
    private String photoSessionIdRow14;

    @ApiModelProperty(value="照片附件第15行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第15行"})
    private String photoSessionIdRow15;

    @ApiModelProperty(value="照片附件第16行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第16行"})
    private String photoSessionIdRow16;

    @ApiModelProperty(value="照片附件第17行")
    @Column(columnDefinition = ("varchar(50) COMMENT '照片附件第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第17行"})
    private String photoSessionIdRow17;

    @ApiModelProperty(value="图片编号第1行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第1行"})
    private String imgCodeRow1;

    @ApiModelProperty(value="图片编号第2行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第2行"})
    private String imgCodeRow2;

    @ApiModelProperty(value="图片编号第3行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第3行"})
    private String imgCodeRow3;

    @ApiModelProperty(value="图片编号第4行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第4行"})
    private String imgCodeRow4;

    @ApiModelProperty(value="图片编号第5行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第5行"})
    private String imgCodeRow5;

    @ApiModelProperty(value="图片编号第6行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第6行"})
    private String imgCodeRow6;

    @ApiModelProperty(value="图片编号第7行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第7行"})
    private String imgCodeRow7;

    @ApiModelProperty(value="图片编号第8行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第8行"})
    private String imgCodeRow8;

    @ApiModelProperty(value="图片编号第9行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第9行"})
    private String imgCodeRow9;

    @ApiModelProperty(value="图片编号第10行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第10行"})
    private String imgCodeRow10;

    @ApiModelProperty(value="图片编号第11行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第11行"})
    private String imgCodeRow11;

    @ApiModelProperty(value="图片编号第12行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第12行"})
    private String imgCodeRow12;

    @ApiModelProperty(value="图片编号第13行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第13行"})
    private String imgCodeRow13;

    @ApiModelProperty(value="图片编号第14行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第14行"})
    private String imgCodeRow14;

    @ApiModelProperty(value="图片编号第15行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第15行"})
    private String imgCodeRow15;

    @ApiModelProperty(value="图片编号第16行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第16行"})
    private String imgCodeRow16;

    @ApiModelProperty(value="图片编号第17行")
    @Length(max = 20)
    @Column(columnDefinition = ("varchar(50) COMMENT '图片编号第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第17行"})
    private String imgCodeRow17;

    @ApiModelProperty(value="图片附件第1行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第1行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第1行"})
    private String imgSessionIdRow1;

    @ApiModelProperty(value="图片附件第2行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第2行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第2行"})
    private String imgSessionIdRow2;

    @ApiModelProperty(value="图片附件第3行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第3行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第3行"})
    private String imgSessionIdRow3;

    @ApiModelProperty(value="图片附件第4行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第4行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第4行"})
    private String imgSessionIdRow4;

    @ApiModelProperty(value="图片附件第5行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第5行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第5行"})
    private String imgSessionIdRow5;

    @ApiModelProperty(value="图片附件第6行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第6行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第6行"})
    private String imgSessionIdRow6;

    @ApiModelProperty(value="图片附件第7行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第7行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第7行"})
    private String imgSessionIdRow7;

    @ApiModelProperty(value="图片附件第8行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第8行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第8行"})
    private String imgSessionIdRow8;

    @ApiModelProperty(value="图片附件第9行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第9行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第9行"})
    private String imgSessionIdRow9;

    @ApiModelProperty(value="图片附件第10行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第10行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第10行"})
    private String imgSessionIdRow10;

    @ApiModelProperty(value="图片附件第11行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第11行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第11行"})
    private String imgSessionIdRow11;

    @ApiModelProperty(value="图片附件第12行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第12行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第12行"})
    private String imgSessionIdRow12;

    @ApiModelProperty(value="图片附件第13行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第13行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第13行"})
    private String imgSessionIdRow13;

    @ApiModelProperty(value="图片附件第14行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第14行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第14行"})
    private String imgSessionIdRow14;

    @ApiModelProperty(value="图片附件第15行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第15行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第15行"})
    private String imgSessionIdRow15;

    @ApiModelProperty(value="图片附件第16行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第16行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第16行"})
    private String imgSessionIdRow16;

    @ApiModelProperty(value="图片附件第17行")
    @Column(columnDefinition = ("varchar(50) COMMENT '图片附件第17行'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第17行"})
    private String imgSessionIdRow17;

    @ApiModelProperty(value="检测人姓名")
    @Column(columnDefinition = ("varchar(1000) COMMENT '检测人姓名'"))
    private String detectUserNames;

    @ApiModelProperty(value="检测人ids")
    @Column(columnDefinition = ("varchar(1000) COMMENT '检测人ids'"))
    private String detectUserIds;

    @ApiModelProperty(value="记录日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '记录日期'"))
    @FieldMetadataAnno(keys = {"字段名称"}, values = {"日期"})
    private Date recordDate;

    @Transient
    private String type = "TunnelTechnicalStatus";
}
