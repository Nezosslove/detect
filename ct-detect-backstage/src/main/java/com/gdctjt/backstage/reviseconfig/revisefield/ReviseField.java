package com.gdctjt.backstage.reviseconfig.revisefield;

import com.gdctjt.backstage.core.entity.DetectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 修订字段（填写过数据的字段）.
 * @author liyuci
 * @date 2022-03-20 10:58:09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_revise_field")
public class ReviseField extends DetectEntity
{

	@Column(name="fieldNames", columnDefinition=("text COMMENT '字段名称.'"))
  	private String fieldNames;

	@Column(name="objId", columnDefinition=("varchar(64) COMMENT '业务id.'"))
  	private String objId;

	@Column(name="type", columnDefinition=("varchar(200) COMMENT '业务类型/类名.'"))
  	private String type;               
	
	@Override
	public Object toVO()
	{
		return null;
	}

}
