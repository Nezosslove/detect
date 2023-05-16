/**
 * 
 */
package com.gdctjt.backstage.sys.mobile.appupdate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseSortEntity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * APP强制更新提示设置影响范围
 * @author xiaoqiang
 * @date 2021年2月25日
 */
@SuppressWarnings("serial")
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "sys_bs_app_update")
@SQLDelete(sql = "update sys_bs_app_update set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update sys_bs_app_update set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
@ApiModel
public class AppUpdate extends BaseSortEntity
{
	@Column(columnDefinition = ("varchar(64) COMMENT 'ios或android版本管理表的id'"))
	@ApiModelProperty(value="ios或android版本管理表的id")
	private String objectId;
	
	@Column(columnDefinition = ("varchar(64) COMMENT 'ios/android'"))
	@ApiModelProperty(value="ios或者android")
	private String objectType;
	
	@Column(columnDefinition = ("varchar(64) COMMENT '用户id'"))
	@ApiModelProperty(value="用户id")
	private String userId;
	
	@Column(columnDefinition = ("varchar(64) COMMENT '授权的角色id'"))
	@ApiModelProperty(value="授权的角色id")
	private String roleId;

}
