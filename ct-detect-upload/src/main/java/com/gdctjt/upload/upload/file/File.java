package com.gdctjt.upload.upload.file;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件实体
 * @author chenguang
 * @date 2019-09-14 11:59:26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_upload_file")
@org.hibernate.annotations.Table(appliesTo="ct_upload_file", comment="文件实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class File extends BaseEntity 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name="filename",columnDefinition=("varchar(200) COMMENT '文件名.'"))
    private String filename;

	@Column(name="identifier",columnDefinition=("varchar(60) COMMENT '鉴定标识.'"))
    private String identifier;

	@Column(name="totalSize",columnDefinition=("INTEGER COMMENT '文件大小.'"))
    private Long totalSize;

	@Column(name="type",columnDefinition=("varchar(40) COMMENT '文件类型.'"))
    private String type;

	@Column(name="location",columnDefinition=("TEXT COMMENT '位置.'"))
    private String location;

	@Column(name="status",columnDefinition=("varchar(2) COMMENT '文件状态.'"))
	private String status;

	@Column(name="userId",columnDefinition=("varchar(100) COMMENT '上传者用户id.'"))
	private String userId;

}
