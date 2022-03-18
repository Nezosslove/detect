package com.gdctjt.upload.upload.chunk;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 附件上传块实体
 * @author chenguang
 * @date 2019-09-14 11:59:26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_upload_chunk")
@org.hibernate.annotations.Table(appliesTo="ct_upload_chunk", comment="附件上传分块实体.")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Chunk extends BaseEntity 
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Column(name="chunkName",columnDefinition=("varchar(200) COMMENT '文件分块名.'"))
    private String chunkName;

	@Column(name="fileName",columnDefinition=("varchar(200) COMMENT '原文件名.'"))
    private String fileName;

	@Column(name="chunkNumber",columnDefinition=("INTEGER COMMENT '当前文件块索引,从0开始.'"))
    private Integer chunkNumber;

	@Column(name="chunkSize",columnDefinition=("INTEGER COMMENT '分块大小.'"))
    private Long chunkSize;

	@Column(name="fileSize",columnDefinition=("INTEGER COMMENT '原文件大小.'"))
    private Long fileSize;

	@Column(name="totalChunks",columnDefinition=("INTEGER COMMENT '总块数.'"))
    private Integer totalChunks;

	@Column(name="identifier",columnDefinition=("varchar(100) COMMENT '分块所属文件的鉴定标识(文件md5值).'"))
    private String identifier;

	@Column(name="chunkIdentifier",columnDefinition=("varchar(100) COMMENT '当前分块的鉴定标识(分块md5值).'"))
	private String chunkIdentifier;

	@Column(name="userId",columnDefinition=("varchar(100) COMMENT '上传用户id.'"))
	private String userId;

	@Column(name="relativePath",columnDefinition=("varchar(200) COMMENT '相对路径.'"))
    private String relativePath;
	
	/**
	 * 标明此次上传的唯一id
	 */
	@Column(name="uniqueId",columnDefinition=("varchar(200) COMMENT '上传的唯一id.'"))
	private String uniqueId;

    @Transient
    private MultipartFile file;
}
