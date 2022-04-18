package com.gdctjt.backstage.basicdata.companyinfo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseEntity;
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
 * @author houxiaohui
 * @date 2022/3/23 9:54
 */
@Entity
@Table(name = "dt_company_info")
@Data
@EqualsAndHashCode(callSuper = false)
@SQLDelete(sql = "update dt_company_info set del_flag = '0' where id=?")
@SQLDeleteAll(sql = "update dt_company_info set del_flag = '0' where id=?")
@Where(clause = "del_flag = '1' ")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
@ApiModel(value = "公司基本信息")
public class CompanyInfo extends BaseEntity
{
    @ApiModelProperty(value = "公司名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '公司名称'"))
    @NotBlank
    private String companyName;
}
