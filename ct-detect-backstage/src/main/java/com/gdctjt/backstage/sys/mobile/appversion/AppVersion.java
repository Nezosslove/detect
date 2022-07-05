package com.gdctjt.backstage.sys.mobile.appversion;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseEntity;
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
 * android版本管理
 * @author xiaoqiang
 * @date 2020年6月8日
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "sys_bs_app_version")
@SQLDelete(sql = "update sys_bs_app_version set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update sys_bs_app_version set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class AppVersion extends BaseEntity {

	@ApiModelProperty(value = "平台")
	@Column(columnDefinition = ("varchar(255) COMMENT '平台'"))
	private String platform;
	
	@ApiModelProperty(value = "版本号")
	@Column(columnDefinition = ("varchar(64) COMMENT '版本号'"))
	private String versionNum;
	
	@ApiModelProperty(value = "版本名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '版本名称'"))
	private String versionName;
	
	@ApiModelProperty(value = "更新内容")
	@Column(columnDefinition = ("varchar(500) COMMENT '更新内容'"))
	private String updateContent;
	
	@ApiModelProperty(value = "下载链接")
	@Column(columnDefinition = ("varchar(255) COMMENT '下载链接'"))
	private String downloadLink;
	
	@ApiModelProperty(value = "附件id")
	@Column(columnDefinition = ("varchar(255) COMMENT '附件id'"))
	private String sessionId;
	
	@Column(columnDefinition = ("varchar(255) COMMENT '文字 或者跳转URL'"))
	@ApiModelProperty(value = "名称")
	private String clickContentOrUrl;

	@ApiModelProperty(value="安装包地址")
	private String href;

	@Transient
	@ApiModelProperty(value="查看人范围类型,0代表全部人，1代表部分人")
	private String scopeType;

	@Transient
	@ApiModelProperty(value="授权的角色ids")
	private String roleIds;

	@Transient
	@ApiModelProperty(value="授权的人员ids")
	private String userIds;

}
