package com.gdctjt.feign.upload.minio;

import cn.com.chengtech.core.constant.Constant;
import cn.com.chengtech.feign.common.vo.BaseSortEntityVO;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
 * 附件信息minio.
 * @author yekuncai
 * @date 2019-08-19 15:41:57
 */
@Data
@EqualsAndHashCode(callSuper = false)
@SuppressWarnings("serial")
public class MinioVO extends BaseSortEntityVO
{

	/*
	 * 上传时间
	 */
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format = "yyyy-MM-dd", name = "uploadTime")
//	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date uploadTime;

	/*
	 * 上传后文件名称
	 */
	private String fileName;

	/*
	 * 文件大小
	 */
	private Long fileSize;

	/*
	 * 文件类型
	 */
	private String fileType;

	/*
	 * 原始的文件名称
	 */
	private String originalFileName;

	/*
	 * 文件路径
	 */
	private String filePath;

	/*
	 * 文件存储节点
	 */
	private String groupNode;

	/*
	 * 所属模块
	 */
	private String modelDir;

	/*
	 * 允许上传的文件类型
	 */
	private String uploadFileType;

	/**
	 * 附件关联sessionId
	 */
	private String sessionId;

	/*
	 * 文件预览路径
	 */
	private String previewPath;

	/*
	 * 预览存储节点
	 */
	private String previewNode;
	
	/**
	 * 为radioTree组件必须字段
	 */
	// 权限部门
	private String dept = "";

	//权限角色
	private String role = "";

	//权限用户
	private String user = "";

	
	private String scopeType = Constant.entity.NO;// 全部人员还是部分人员，'0':全部人员，'1':部分人员，'-1'
													// 不公开

	private String status;
	
	//流程处理人
	private String bpmAllHandlerIds;

	// 所需要的外链地址
	private String hrefUrl;

	private List<String> sessionList;

	private String userId;

	private String contentImage;
}
