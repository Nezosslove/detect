/**
 * 
 */
package com.gdctjt.backstage.sys.mobile.appupdate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseSortEntity;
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

/**
 * APP强制更新提示设置影响范围
 * @author xiaoqiang
 * @date 2021年2月25日
 */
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
	
	@Column(columnDefinition = ("varchar(255) COMMENT '版本号'"))
	@ApiModelProperty(value="版本号")
	private String versionNum;
	
	@Column(columnDefinition = ("varchar(64) COMMENT '用户id'"))
	@ApiModelProperty(value="用户id")
	private String userId;
	
	@Column(columnDefinition = ("varchar(2) COMMENT '查看人范围类型,0代表全部人，1代表部分人'"))
	@ApiModelProperty(value="查看人范围类型,0代表全部人，1代表部分人")
	private String scopeType;
	
	@Column(columnDefinition = ("varchar(64) COMMENT '授权的角色id'"))
	@ApiModelProperty(value="授权的角色id")
	private String roleId;

	@Transient
	@ApiModelProperty(value="授权的角色ids")
	private String roleIds;

	@Transient
	@ApiModelProperty(value="授权的人员ids")
	private String userIds;

}
