package com.gdctjt.backstage.testdetect.projectregisterdept;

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
 * @date 2022/6/9 8:59
 */
@Entity
@Data
@ApiModel(value = "项目登记所属机构")
@Table(name = "bs_project_register_dept")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_project_register_dept set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_project_register_dept set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class ProjectRegisterDept extends BaseEntity
{
    @ApiModelProperty(value="项目登记Id")
    @Column(columnDefinition = ("varchar(64) COMMENT '项目登记Id'"))
    private String projectRegisterId;

    @ApiModelProperty(value="所属机构Id")
    @Column(columnDefinition = ("varchar(64) COMMENT '所属机构Id'"))
    private String deptId;

    @ApiModelProperty(value="所属机构名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '所属机构名称'"))
    private String deptName;
}
