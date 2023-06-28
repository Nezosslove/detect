package com.gdctjt.upload.upload.file;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.*;

import cn.hutool.core.collection.CollectionUtil;
import com.gdctjt.upload.base.minio.MinioConfig;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.upload.base.util.FileUtil;
import com.gdctjt.upload.upload.attachment.Attachment;
import com.gdctjt.upload.upload.attachment.IAttachmentService;
import com.gdctjt.upload.upload.chunk.Chunk;
import com.gdctjt.upload.upload.chunk.IChunkService;

import cn.hutool.extra.spring.EnableSpringUtil;
import cn.hutool.extra.spring.SpringUtil;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;

/**
 * 文件 service
 * 
 * @author chenguang
 * @date 2019-09-14 12:45:55
 */
@Service
@Slf4j
@EnableSpringUtil
public class FileService extends BaseService<File> implements IFileService
{

	@Autowired
	private FileRepository fileRepository;
	@Autowired
	private MinioClient minioClient;
//	@Autowired
//	private MinioClient intranetMinioClient;
	@Autowired
	private MinioConfig minioConfig;
	@Autowired
	private IAttachmentService attachmentService;
	@Autowired
	private IChunkService chunkService;

	public boolean checkFile(String identifier)
	{
		String delFlag = Constant.operate.YES;
		File file = fileRepository.findByIdentifierAndDelFlag(identifier, delFlag);
		if (Util.blank.isNotBlank(file))
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	@Override
	public void updateStatus(String id, String status)
	{
		fileRepository.updateStatus(id, status);
	}

	@Override
	public Attachment uploadFile(Attachment attachment, String location, String bucket, String objectName)
			throws Exception
	{
		// 上传minio文件服务器
		String bucketName = bucket;
		minioClient.putObject(bucketName, objectName, location, null, null, null, "application/octet-stream");
		// 生成上传信息
		attachment.setFileName(objectName); // 上传后的文件名
		attachment.setBucketName(bucketName);// 文件存储节点
		attachmentService.updateAttachment(attachment.getId(), objectName, bucketName);// 更新文件信息
		return attachment;
	}

	@Override
	public void deleteFile(String identifier)
	{
		fileRepository.deleteByIdentifier(identifier);
	}

	@Override
	public byte[] getDownloadByte(String bucket, String fileName)
	{
		byte[] byteArray = null;
		try
		{
			// 获取原始文件内容
			String url = minioClient.presignedGetObject(bucket, fileName, 60 * 60 * 24);
			CloseableHttpClient httpclient = HttpClients.createDefault();
			HttpGet httpGet = new HttpGet(url);
			CloseableHttpResponse response = httpclient.execute(httpGet);
			HttpEntity httpEntity = response.getEntity();
			InputStream fis = httpEntity.getContent();
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			byte[] cache = new byte[1024];
			int n;
			while ((n = fis.read(cache)) != -1)
			{
				bos.write(cache, 0, n);
			}
			fis.close();
			bos.close();
			byteArray = bos.toByteArray();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return byteArray;
	}

	@Override
	@Async
	public void asyncMerge(IChunkService chunkService, IFileService fileService, File file, Attachment attachment,
			String path, String folder, String filename, String bucket, String objectName, String uniqueId)
	{
		try
		{
			log.error("异步开始");
			chunkService.deleteChunk(file.getIdentifier(), attachment.getUserId(), uniqueId); // 根据md5删除当前上传者上传的当前文件的所有分片信息
			String mergeIdentifier = FileUtil.mergeAndCheckMd5(path, folder, filename); // 合并文件和md5校验
			if (mergeIdentifier.equals(file.getIdentifier())) // 文件的md5校验
			{
				fileService.uploadFile(attachment, file.getLocation(), bucket, objectName); // 开始将文件上传至minio服务器
				fileService.updateStatus(file.getId(), Constant.file.FILE_FINISHED); // 文件状态设置为已完成
				attachmentService.updateStatus(attachment.getId(), Constant.file.FILE_FINISHED);// 附件状态设置为已完成
			}
			else
			{
				fileService.updateStatus(file.getId(), Constant.file.FILE_DAMAGE); // 文件状态设置为文件损坏
				attachmentService.updateStatus(attachment.getId(), Constant.file.FILE_DAMAGE); // 附件状态设置为文件损坏
			}
			FileUtil.deleteFile(folder); // 删除临时文件夹的所有文件,包括临时文件夹
		}
		catch (Exception e)
		{
			log.error(e.getMessage());
		}
		log.error("异步结束");
	}

	@Override
	public RestResult<?> exist(String identifier)
	{
		boolean flag = fileRepository.existsByIdentifierAndDelFlagAndStatus(identifier, Constant.operate.YES,
				Constant.file.FILE_FINISHED);
		if (flag)
		{ // 已存在,秒传
			return RestResult.ok(RestCode.FAST_UPLOAD, true);
		}
		else
		{ // 不存在,查询是否有已上传的分片
			// 注: 此处不开启
			// return RestResult.ok(chunkService.checkChunk(identifier));
			List<Integer> list = new ArrayList<Integer>();
			return RestResult.ok(list);
		}
	}

	@Override
	public String getDownloadUrl(Attachment attachment, Integer expires)
	{
		// 判断是否外网访问
		boolean isHostIp = false;
		Enumeration<String> headerNames = Util.request.getRequest().getHeaderNames();
		while (headerNames.hasMoreElements())
		{
			String hostIp = headerNames.nextElement();
			if ("outerip".equalsIgnoreCase(hostIp))
			{
				isHostIp = true;
				break;
			}
		}
		// 内外网标识
		boolean hostFlag = false;
		if (isHostIp)
		{
			String hostIp = Util.request.getRequest().getHeader("outerIp");
			if (minioConfig.getIntranetEndpoint().contains(hostIp))
			{
				hostFlag = true;
			}
		}
		String url = null;
		try
		{
//			if (hostFlag)
//			{
//				url = intranetMinioClient.presignedGetObject(attachment.getBucketName(), attachment.getFileName(), expires);
//			}
//			else
//			{
				url = minioClient.presignedGetObject(attachment.getBucketName(), attachment.getFileName(), expires);
//			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return url;
	}

	@Override
	public String MergeAndCheck(Chunk chunk, String confirmFlag, String sessionId, String bucket, String objectName)
			throws Exception
	{
		String userId = chunk.getUserId(); // 获取用户id
		String filename = chunk.getIdentifier() + chunk.getFileName().substring(chunk.getFileName().lastIndexOf("."));
		String path = FileUtil.getPath() + "/" + chunk.getIdentifier() + "/" + chunk.getUserId() + "/"
				+ chunk.getUniqueId() + "/" + chunk.getIdentifier()
				+ chunk.getFileName().substring(chunk.getFileName().lastIndexOf("."));
		String folder = FileUtil.getPath() + "/" + chunk.getIdentifier() + "/" + chunk.getUserId() + "/"
				+ chunk.getUniqueId();
		File file = new File();
		file.setTotalSize(chunk.getFileSize());
		file.setFilename(chunk.getFileName());
		file.setIdentifier(chunk.getIdentifier());
		file.setLocation(path);
		file.setUserId(chunk.getUserId());
		file.setType(file.getFilename().substring(file.getFilename().lastIndexOf(".") + 1).toLowerCase());
		file.setStatus(Constant.file.FILE_MERGE); // 文件状态设置成合并中
		Attachment attachment = new Attachment();
		// 生成上传信息
		attachment.setCreateDate(new Date()); // 上传时间
		attachment.setFileSize(file.getTotalSize()); // 文件大小
		attachment.setFileType(file.getType()); // 文件类型
		attachment.setOriginalFileName(file.getFilename()); // 原文件名
		attachment.setUploadTime(new Date()); // 上传时间
		attachment.setIdentifier(file.getIdentifier()); // 文件的md5标识
		attachment.setSessionId(sessionId); // 相关联sessionId
		attachment.setUserId(userId); // 用户Id
		attachment.setStatus(Constant.file.FILE_MERGE); // 附件状态设置成合并中
		attachment.setBucketName(bucket); // 文件桶名
		attachment.setConfirmFlag(confirmFlag); // 用户确认标识
		this.saveOrUpdate(file); // 将文件上传信息保存到数据库
		attachmentService.saveOrUpdate(attachment); // 将文件上传信息保存到数据库
		// @Async注解方法与控制类在同一个类中会导致没有走代理类，需要通过下面的方法去调用
		IFileService fileServiceProxy = SpringUtil.getBean(IFileService.class); // 不能用接口的实现类来转换Proxy的实现类,只能用接口去转换
		fileServiceProxy.asyncMerge(chunkService, this, file, (Attachment) attachment.clone(), path, folder, filename,
				bucket, objectName, chunk.getUniqueId());
		return attachment.getId();
	}

}
