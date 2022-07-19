package com.gdctjt.upload.upload.attachment;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 附件信息实体
 * 
 * @author chenguang
 * @date 2019-10-23 12:02:41
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ct_upload_attachment")
@org.hibernate.annotations.Table(appliesTo = "ct_upload_attachment", comment = "附件实体.")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class Attachment extends BaseEntity implements Cloneable
{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format = "yyyy-MM-dd HH:mm:ss", name = "uploadTime")
	@Column(name = "uploadTime", columnDefinition = ("dateTime COMMENT '上传时间.'"))
	private Date uploadTime;

	@Column(name = "fileName", columnDefinition = ("varchar(255) COMMENT '上传后文件名称.'"))
	private String fileName;

	@Column(name = "fileSize", columnDefinition = ("INTEGER COMMENT '文件大小.'"))
	private Long fileSize;

	@Column(name = "fileType", columnDefinition = ("varchar(30) COMMENT '文件类型.'"))
	private String fileType;

	@Column(name = "originalFileName", columnDefinition = ("varchar(255) COMMENT '原始的文件名称.'"))
	private String originalFileName;

	@Column(name = "bucketName", columnDefinition = ("varchar(255) COMMENT '文件存储桶名(minio桶名).'"))
	private String bucketName;

	@Column(name = "sessionId", columnDefinition = ("varchar(255) COMMENT '文件关联sessionId.'"))
	private String sessionId;

	@Column(name = "confirmFlag", columnDefinition = ("varchar(255) COMMENT '文件上传确认标识.'"))
	private String confirmFlag = Constant.operate.No;

	@Column(name = "identifier", columnDefinition = ("varchar(100) COMMENT 'md5标识.'"))
	private String identifier;

	@Column(name = "status", columnDefinition = ("varchar(2) COMMENT '文件状态.'"))
	private String status;

	@Column(name = "userId", columnDefinition = ("varchar(36) COMMENT '上传者Id.'"))
	private String userId;

	//桶是否为public
	@Transient
	private String isPublic = Constant.entity.NO;

	@Override
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}
