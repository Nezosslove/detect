package com.gdctjt.upload.upload.file;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.upload.base.service.IUploadService;
import com.gdctjt.upload.upload.attachment.Attachment;
import com.gdctjt.upload.upload.chunk.Chunk;
import com.gdctjt.upload.upload.chunk.IChunkService;

/**
 * 文件接口
 * @author chenguang
 * @date 2019-09-14 12:46:11
 */
public interface IFileService extends IUploadService<File> 
{

	/**
	 * 查询该文件是否已上传
	 * @author chenguang </p>
	 * @date 2019-09-15 15:03:11 </p>
	 * @param identifier </p>
	 */
	boolean checkFile(String identifier);

	/**
	 * 更新文件状态
	 * @author chenguang </p>
	 * @date 2019-10-23 14:04:51 </p>
	 * @param id
	 * @param fileVerify </p>
	 */
	void updateStatus(String id, String fileVerify);

	/**
	 *  文件上传至minio服务器
	 * @author chenguang
	 * @date 2021年8月28日上午9:45:47
	 */
	Attachment uploadFile(Attachment attachment, String location,String bucket, String objectName)throws Exception;

	/**
	 * 根据md5标识删除文件信息
	 * @author chenguang </p>
	 * @date 2019-10-23 15:09:32 </p>
	 * @param identifier </p>
	 */
	void deleteFile(String identifier);

	/**
	 * 获取文件流
	 * @author chenguang </p>
	 * @date 2019-10-23 20:09:36 </p>
	 * @param bucketName
	 * @param fileName
	 * @return </p>
	 */
	byte[] getDownloadByte(String bucketName, String fileName);

	/**
	 * 合并与校验文件
	 * @author chenguang </p>
	 * @date 2020-06-21 20:09:08 </p>
	 * @param chunk
	 * @param comfirmFlag
	 * @param sessionId
	 * @param bucket
	 * @param header </p>
	 */
	String MergeAndCheck(Chunk chunk, String comfirmFlag, String sessionId, String bucket, String objectName)throws Exception;

	/**
	 * 文件异步合并
	 * @author chenguang </p>
	 * @date 2020年2月12日下午2:47:51</p>
	 * @param chunkService
	 * @param fileService
	 * @param file 文件对象
	 * @param attachment 附件对象
	 * @param path 
	 * @param folder
	 * @param filename
	 * @param bucket
	 * @param uniqueId</p>
	 */
	void asyncMerge(IChunkService chunkService, IFileService fileService, File file, Attachment attachment, String path,
			String folder, String filename, String bucket, String objectName, String uniqueId);

	/**
	 * 检查文件是否存在
	 * @author chenguang </p>
	 * @date 2020年9月12日下午2:47:51</p>
	 * @param identifier 文件md5标识
	 */
	RestResult<?> exist(String identifier);

	/**
	 * 获取minio下载连接
	 * @author leiyunhong
	 * @date 2022-11-07 16:29:16
	 * @param attachment 附件信息
	 * @param expires 有效时间
	 */
	String getDownloadUrl(Attachment attachment, Integer expires);

}
