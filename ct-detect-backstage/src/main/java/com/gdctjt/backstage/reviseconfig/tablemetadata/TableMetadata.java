package com.gdctjt.backstage.reviseconfig.tablemetadata;

import com.gdctjt.backstage.core.entity.DetectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * 业务类型元数据.
 * @author liyuci
 * @date 2022-03-17 14:32:40
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_table_metadata", indexes = {@Index(name = "appName_delFlag_index", columnList = "appName,delFlag")})
public class TableMetadata extends DetectEntity
{
	@Column(name="code", columnDefinition=("varchar(200) COMMENT '检测记录表编号.'"))
  	private String code;

	@Column(name="name", columnDefinition=("varchar(200) COMMENT '检测记录表名称  .'"))
  	private String name;

	@Column(name="type", columnDefinition=("varchar(200) COMMENT '业务类型/类名.'"))
  	private String type;

	@Column(name="appName", columnDefinition=("varchar(200) COMMENT '系统名称.'"))
	private String appName;
	
	@Override
	public Object toVO()
	{
		return null;
	}

}
