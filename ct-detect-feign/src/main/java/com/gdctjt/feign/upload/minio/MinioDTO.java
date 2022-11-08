package com.gdctjt.feign.upload.minio;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.File;
import java.util.List;

/**
 * 附件信息minio.
 * @author yekuncai
 * @date 2019-08-19 15:41:57
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MinioDTO
{
	/**
	 * 上传附件
	 */
	private List<File> files;
	/**
	 *  附件id
	 */
	private String sessionId;

	/**
	 * 上传附件
	 */
	private List<FileDTO> fileDTOs;
}
