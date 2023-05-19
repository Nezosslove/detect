package com.gdctjt.backstage.testdetect.instrumentpassword;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
import javax.validation.constraints.NotBlank;

/**
 * 设备密码 实体
 * @author leiyunhong
 */
@Entity
@Data
@ApiModel("设备密码")
@Table(name = "td_instrument_password")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_instrument_password set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_instrument_password set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class InstrumentPassword extends BackEntity
{
    @NotBlank
    @ApiModelProperty(value="设备编号")
    @Column(columnDefinition = ("varchar(64) COMMENT '设备编号'"))
    private String instrumentCode;

    @NotBlank
    @ApiModelProperty(value="密码")
    @Column(columnDefinition = ("varchar(64) COMMENT '密码'"))
    private String password;

    /**
     * 排序.
     */
    @Column(name = "sort", columnDefinition = ("int(5) COMMENT '排序'"))
    private Integer sort;
}
