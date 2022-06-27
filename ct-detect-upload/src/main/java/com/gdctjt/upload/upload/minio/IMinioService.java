package com.gdctjt.upload.upload.minio;

import com.gdctjt.upload.base.service.IUploadService;

import java.util.List;

/**
 * 附件信息iservice（minio）.
 * 
 * @author yekuncai
 * @date 2019-08-19 15:36:13
 */
public interface IMinioService extends IUploadService<Minio> {

	/**
	 * 通过sessionId查询关联文件 (20190718修改，根据用户权限查询)
	 *
	 * @author yekuncai
	 * @date 2019-08-19 15:36:43
	 * @param sessionId
	 * @return
	 */
	List<Minio> findBySessionId(String sessionId);

	/**
	 * 获取文件字节数组.
	 *
	 * @author yekuncai
	 * @date 2019-08-18 12:34:50
	 * @param bucketName
	 *            存储桶名
	 * @param objectName
	 *            文件名
	 * @param expires
	 *            有效时间(不超过7天)
	 * @return
	 */
	byte[] getDownloadByte(String bucketName, String objectName, Integer expires);
}
