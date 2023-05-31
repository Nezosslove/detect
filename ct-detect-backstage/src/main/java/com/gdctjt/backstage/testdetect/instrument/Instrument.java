package com.gdctjt.backstage.testdetect.instrument;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 仪器设备
 * @author houxiaohui
 * @date 2022/6/28 15:54
 */
@Entity
@Data
@ApiModel("仪器设备")
@Table(name = "td_instrument")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_instrument set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_instrument set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class Instrument extends BackEntity
{
    @NotBlank
    @Length(max = 50)
    @ApiModelProperty(value="名称")
    @Column(columnDefinition = ("varchar(64) COMMENT '名称'"))
    private String name;

    @NotBlank
    @Length(max = 50)
    @ApiModelProperty(value="编号")
    @Column(columnDefinition = ("varchar(64) COMMENT '编号'"))
    private String code;

    @NotBlank
    @ApiModelProperty(value="所属机构id")
    @Column(columnDefinition = ("varchar(64) COMMENT '所属机构id'"))
    private String deptId;

    @ApiModelProperty(value="品牌型号")
    @Column(columnDefinition = ("varchar(255) COMMENT '品牌型号'"))
    private String brandModel;

    @ApiModelProperty(value="购买日期")
    @JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd")
    @Column(columnDefinition = ("datetime COMMENT '购买日期'"))
    private Date purchasingDate;

    @ApiModelProperty(value="试验类型")
    @Column(columnDefinition = ("varchar(255) COMMENT '试验类型'"))
    private String testType;

    @ApiModelProperty(value="型号字典")
    @Column(columnDefinition = ("varchar(255) COMMENT '型号字典'"))
    private String instrumentType;

    @Transient
    @ApiModelProperty(value = "所属机构名称")
    private String deptName;
}
