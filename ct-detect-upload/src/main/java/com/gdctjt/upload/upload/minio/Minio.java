package com.gdctjt.upload.upload.minio;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BaseButtonEntity;
import com.gdctjt.feign.upload.minio.MinioVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.util.Date;

/**
 * 附件信息实体.
 * @author yekuncai
 * @date 2019-08-19 15:37:54
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "sys_at_minio",
	indexes = {
		@Index(name = "group_node_preview_path_del_flag_index", columnList="groupNode,previewPath,delFlag"),
		@Index(name = "session_id_file_type_del_flag_index", columnList="sessionId,fileType,delFlag"),
		@Index(name = "user_id_file_type_del_flag_index", columnList="userId,fileType,delFlag"),
		@Index(name = "session_id_del_flag_index", columnList="sessionId,delFlag"),
		@Index(name = "identifier_del_flag_index", columnList="identifier,delFlag"),
		@Index(name = "file_name_del_flag_index", columnList="fileName,delFlag"),
		@Index(name = "model_dir_index", columnList="modelDir"),
		@Index(name = "session_id_index", columnList="sessionId")
	})
@SuppressWarnings("serial")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Minio extends BaseButtonEntity implements Cloneable
{
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format = "yyyy-MM-dd HH:mm:ss", name = "uploadTime")
	@Column(name = "uploadTime", columnDefinition = ("dateTime COMMENT '上传时间'"))
	private Date uploadTime;

	@Column(name = "fileName", columnDefinition = ("varchar(255) COMMENT '上传后文件名称'"))
	private String fileName;

	@Column(name = "fileSize", columnDefinition = ("INTEGER COMMENT '文件大小'"))
	private Long fileSize;

	@Column(name = "fileType", columnDefinition = ("varchar(255) COMMENT '文件类型'"))
	private String fileType;

	@Column(name = "originalFileName", columnDefinition = ("varchar(255) COMMENT '原始的文件名称'"))
	private String originalFileName;

	@Column(name = "filePath", columnDefinition = ("varchar(255) COMMENT '文件路径'"))
	private String filePath;

	@Column(name = "groupNode", columnDefinition = ("varchar(255) COMMENT '文件存储节点'"))
	private String groupNode;

	@Column(name = "modelDir", columnDefinition = ("varchar(255) COMMENT '所属模块'"))
	private String modelDir;

	@Column(name = "uploadFileType", columnDefinition = ("varchar(255) COMMENT '允许上传的文件类型'"))
	private String uploadFileType;

	@Column(name = "sessionId", columnDefinition = ("varchar(255) COMMENT '文件关联sessionId'"))
	private String sessionId;
	
	@Column(name="identifier",columnDefinition=("varchar(100) COMMENT 'md5标识.'"))
    private String identifier;

	@Column(name = "previewPath", columnDefinition = ("varchar(255) COMMENT '文件预览路径'"))
	private String previewPath;

	@Column(name = "previewNode", columnDefinition = ("varchar(255) COMMENT '预览存储节点'"))
	private String previewNode;

	@Column(name = "showFlag", columnDefinition = ("varchar(255) COMMENT '是否公开'"))
	private String showFlag = Constant.entity.NO;

	@Column(name = "userId", columnDefinition = ("varchar(255) COMMENT '上传人'"))
	private String userId;
	
	@Column(name = "isOriginalFile", columnDefinition = ("varchar(255) COMMENT '是否原始文件（用户标识审批文件原始文件和修订版文件  0-修订本 1-原始文件）'"))
	private String isOriginalFile;

	/**
	 * 为radioTree组件必须字段
	 */
	@Column(name = "dept", columnDefinition = ("text COMMENT '部门id'"))
	private String dept = "";

	@Column(name = "role", columnDefinition = ("text COMMENT '角色id'"))
	private String role = "";

	@Column(name = "user", columnDefinition = ("text COMMENT '用户id'"))
	private String user = "";

	@Column(name = "scopeType", columnDefinition = ("varchar(255) COMMENT '权限类型'"))
	private String scopeType = Constant.entity.NO;// 全部人员还是部分人员，'0':全部人员，'1':部分人员，'-1'
													// 不公开
	@Column(name="status",columnDefinition=("varchar(2) COMMENT '文件状态.'"))
	private String status;
	
	@Column(name="bpmAllHandlerIds",columnDefinition=("text COMMENT 'BPM所有处理人ids.'"))
	private String bpmAllHandlerIds;
	
	@Transient
	private String moduleName;// 模块名称，不存
	
	
	@Column(name = "isDownload", columnDefinition = ("varchar(255) COMMENT '下载权限类型'"))
	private String isDownload = Constant.entity.NO;// 全部人员还是部分人员，'0':不允许下载，'1':允许下载
	
	@Column(name = "fileId", columnDefinition = ("varchar(255) COMMENT '第三方(e签宝)文件Id'"))
	private String fileId;

    @Column(name = "hrefUrl", columnDefinition = ("varchar(255) COMMENT '所需要的外链地址'"))
	private String hrefUrl;

	public MinioVO toVO()
	{
		MinioVO attachmentVO = new MinioVO();
		attachmentVO.setId(getId());
		attachmentVO.setFileName(getFileName());
		attachmentVO.setFileSize(getFileSize());// 文件大小
		attachmentVO.setFileType(getFileType());// 文件类型
		attachmentVO.setOriginalFileName(getOriginalFileName());// 原文件名
		attachmentVO.setFilePath(getFilePath());// 文件路径
		attachmentVO.setGroupNode(getGroupNode());// 文件存储节点
		attachmentVO.setModelDir(getModelDir());// 文件所属模块
		attachmentVO.setSessionId(getSessionId());// 附件关联sessionId
		attachmentVO.setPreviewPath(getPreviewPath());// 预览文件路径
		attachmentVO.setPreviewNode(getPreviewNode());// 预览文件储存节点
        attachmentVO.setHrefUrl(getHrefUrl());
		return attachmentVO;
	}

	@Override
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}
