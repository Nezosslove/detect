package com.gdctjt.feign.upload.minio;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 附件信息minio.
 * @author yekuncai
 * @date 2019-08-19 15:41:57
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class FileDTO
{
	/**
	 * 上传附件流
	 */
	private byte[] bytes;
	/**
	 *  附件名称
	 */
	private String name;
	/**
	 *  附件长度
	 */
	private long length;
}
