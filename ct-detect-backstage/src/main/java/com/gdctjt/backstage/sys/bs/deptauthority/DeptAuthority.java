package com.gdctjt.backstage.sys.bs.deptauthority;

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

/**
 * @author houxiaohui
 * @date 2022/3/31 8:53
 */
@Entity
@Table(name = "ct_sys_dept_authority")
@Data
@EqualsAndHashCode(callSuper = false)
@SQLDelete(sql = "update ct_sys_dept_authority set del_flag = '0' where id=?")
@SQLDeleteAll(sql = "update ct_sys_dept_authority set del_flag = '0' where id=?")
@Where(clause = "del_flag = '1' ")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
@ApiModel(value = "机构权限")
public class DeptAuthority extends BaseEntity
{
    @ApiModelProperty(value = "父机构Id")
    @Column(columnDefinition = ("varchar(36) COMMENT '父机构Id'"))
    private String parentDeptId;

    @ApiModelProperty(value = "子机构Id")
    @Column(columnDefinition = ("varchar(36) COMMENT '子机构Id'"))
    private String deptId;
}
