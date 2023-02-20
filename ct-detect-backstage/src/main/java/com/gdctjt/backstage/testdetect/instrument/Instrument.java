package com.gdctjt.backstage.testdetect.instrument;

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
    @ApiModelProperty(value="管理部门id")
    @Column(columnDefinition = ("varchar(64) COMMENT '管理部门id'"))
    private String deptId;

    @Transient
    @ApiModelProperty(value = "所属机构名称")
    private String deptName;
}
