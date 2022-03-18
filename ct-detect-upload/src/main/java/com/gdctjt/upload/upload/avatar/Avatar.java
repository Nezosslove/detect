package com.gdctjt.upload.upload.avatar;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户头像信息
 * 
 * @author chenguang
 *         </p>
 * @date 2020年12月25日下午4:07:44
 *       </p>
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_upload_avatar")
@org.hibernate.annotations.Table(appliesTo = "ct_upload_avatar", comment = "用户头像实体.")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class Avatar extends BaseEntity implements Cloneable
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name = "fileName", columnDefinition = ("varchar(255) COMMENT '上传后文件名称.'"))
	private String fileName;

	@Column(name = "bucketName", columnDefinition = ("varchar(255) COMMENT '文件存储节点.'"))
	private String bucketName;

	@Column(name = "userId", columnDefinition = ("varchar(36) COMMENT '用户Id.'"))
	private String userId;

	@Override
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}
