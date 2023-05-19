package com.gdctjt.backstage.testdetect.fieldplan.deptfield;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BackEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @ClassName: FieldDept
 * @Description: 外业计划机构关联表
 * @author durenniu
 * @date 2023-05-19 05:42:01
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("外业计划机构关联表")
@Table(name = "bs_field_plan_dept")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_field_dept set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_field_dept set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class FieldPlanDept extends BackEntity
{

	@NotBlank
    @ApiModelProperty(value = "单位id")
    @Column(columnDefinition = ("varchar(36) COMMENT '单位id'"))
    private String deptId;
	
	@NotBlank
    @ApiModelProperty(value = "外业计划id")
    @Column(columnDefinition = ("varchar(36) COMMENT '外业计划id'"))
    private String fieldPlanId;
	
}
