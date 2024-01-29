package com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel;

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
 * @ClassName: FieldPlan
 * @Description: 外业计划通道关联表
 * @author durenniu
 * @date 2023-05-17 11:28:04
 */
@SuppressWarnings("serial")
@Entity
@Data
@ApiModel("外业计划通道关联表")
@Table(name = "bs_field_plan_channel")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_field_plan_channel set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_field_plan_channel set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class FieldPlanChannel extends BackEntity
{

	@NotBlank
    @ApiModelProperty(value = "录像机通道id")
    @Column(columnDefinition = ("varchar(36) COMMENT '录像机通道id'"))
    private String channelId;
	
	@NotBlank
    @ApiModelProperty(value = "easycvr通道id")
    @Column(columnDefinition = ("varchar(64) COMMENT 'easycvr通道id'"))
    private String easycvrChannelId;
	
	@NotBlank
    @ApiModelProperty(value = "外业计划id")
    @Column(columnDefinition = ("varchar(36) COMMENT '外业计划id'"))
    private String fieldPlanId;
	
}
