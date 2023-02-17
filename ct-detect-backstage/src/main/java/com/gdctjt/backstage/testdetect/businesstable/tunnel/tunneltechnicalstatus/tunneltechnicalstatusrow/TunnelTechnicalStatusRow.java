package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.backstage.core.entity.BaseRowEntity;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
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
import java.math.BigDecimal;

/**
 * 隧道技术状况试验检测记录表行数据
 * @author houxiaohui
 * @date 2022/6/17 16:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_tb_tunnel_technical_status_row")
@EqualsAndHashCode(callSuper = true)
@JsonInclude
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@SQLDelete(sql = "update bs_tb_tunnel_technical_status_row set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_tunnel_technical_status_row set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "TunnelTechnicalStatusRow", name = "隧道技术状况试验检测记录表行数据")
public class TunnelTechnicalStatusRow extends BaseRowEntity
{
    @ApiModelProperty(value="部件名称")
    @Column(columnDefinition = ("text COMMENT '部件名称'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"部件名称", "第1列"})
    private String partName;

    @ApiModelProperty(value="里程桩号")
    @Column(columnDefinition = ("varchar(255) COMMENT '里程桩号'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"里程桩号", "第2列"})
    private String mileage;

    @ApiModelProperty(value="病害位置及描述")
    @Column(columnDefinition = ("text COMMENT '病害位置及描述'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害位置及描述", "第3列"})
    private String position;

    @ApiModelProperty(value="病害类型")
    @Column(columnDefinition = ("varchar(255) COMMENT '病害类型'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害类型", "第4列"})
    private String diseaseType;

    @ApiModelProperty(value="病害数量")
    @Column(columnDefinition = ("decimal(6,2) COMMENT '病害数量'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"病害数量", "第5列"})
    private BigDecimal diseaseNum;

    @ApiModelProperty(value="特征参数1")
    @Column(columnDefinition = ("varchar(255) COMMENT '特征参数1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"特征参数", "第6列"})
    private String featureOne;

    @ApiModelProperty(value="值1")
    @Column(columnDefinition = ("varchar(255) COMMENT '值1'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"值", "第7列"})
    private String valueOne;

    @ApiModelProperty(value="特征参数2")
    @Column(columnDefinition = ("varchar(255) COMMENT '特征参数2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"特征参数", "第8列"})
    private String featureTwo;

    @ApiModelProperty(value="值2")
    @Column(columnDefinition = ("varchar(255) COMMENT '值2'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"值2", "第9列"})
    private String valueTwo;

    @ApiModelProperty(value="重要性")
    @Column(columnDefinition = ("varchar(255) COMMENT '重要性'"))
    private String importance;

    @ApiModelProperty(value="标度")
    @Column(columnDefinition = ("varchar(255) COMMENT '标度'"))
    private String scale;

    @ApiModelProperty(value="趋势")
    @Column(columnDefinition = ("varchar(255) COMMENT '趋势'"))
    private String trend;

    @ApiModelProperty(value="是否新增")
    @Column(columnDefinition = ("varchar(64) COMMENT '是否新增'"))
    private String isAdd;

    @ApiModelProperty(value="照片编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '照片编号'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片编号", "第10列"})
    private String photoCode;

    @ApiModelProperty(value="照片附件")
    @Column(columnDefinition = ("varchar(64) COMMENT '照片附件'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"照片附件", "第10列"})
    private String photoSessionId;

    @ApiModelProperty(value="图片编号")
    @Column(columnDefinition = ("varchar(255) COMMENT '图片编号'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片编号", "第11列"})
    private String imgCode;

    @ApiModelProperty(value="图片附件")
    @Column(columnDefinition = ("varchar(64) COMMENT '图片附件'"))
    @FieldMetadataAnno(keys = {"字段名称", "单元格位置"}, values = {"图片附件", "第11列"})
    private String imgSessionId;

    @Transient
    private String type = "TunnelTechnicalStatusRow";
}
