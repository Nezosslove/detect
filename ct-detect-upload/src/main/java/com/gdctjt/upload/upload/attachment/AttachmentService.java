package com.gdctjt.upload.upload.attachment;

import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import io.minio.MinioClient;

/**
 * 附件 service
 * 
 * @author chenguang
 * @date 2019-09-14 12:45:55
 */
@Service
public class AttachmentService extends BaseService<Attachment> implements IAttachmentService
{

	@Autowired
	private AttachmentRepository attachmentRepository;
	@Autowired
	private MinioClient minioClient;

	@Override
	public Attachment findByIdentifier(String identifier)
	{
		String delFlag = Constant.operate.YES;
		List<Attachment> listAttachment = attachmentRepository.findByIdentifierAndDelFlag(identifier, delFlag);
		return listAttachment.get(0);
	}

	@Override
	public void updateStatus(String id, String status)
	{
		attachmentRepository.updateStatus(id, status);
	}

	@Override
	public void updateAttachment(String id, String fileName, String bucketName)
	{
		attachmentRepository.updateAttachment(id, fileName, bucketName);
	}

	@Override
	public InputStream getDownloadInputStream(String bucketName, String objectName, long startByte, long length)
	{
		InputStream fis = null;
		try
		{
			fis = minioClient.getObject(bucketName, objectName, startByte, length);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return fis;
	}

	@Override
	public int countByDelFlagAndIdentifier(String identifier)
	{
		String delFlag = Constant.operate.YES;
		return attachmentRepository.countByDelFlagAndIdentifier(delFlag, identifier);
	}

	@Override
	public List<Attachment> findBySessionId(String sessionId)
	{
		String delFlag = Constant.operate.YES;
		String confirmFlag = Constant.operate.YES;
		return attachmentRepository.findByDelFlagAndSessionIdAndConfirmFlagOrderByUploadTimeDesc(delFlag, sessionId,
				confirmFlag);
	}

	@Override
	public void confirmAttachment(List<String> ids)
	{
		attachmentRepository.updateConfirmFlag(ids);
	}

	@Override
	public List<Attachment> getDetectAttachmentList(String sessionId)
	{
		return attachmentRepository.findBySessionIdAndDelFlag(sessionId, Constant.operate.YES);
	}

	@Override
	public List<Attachment> getDetectAttachmentList(List<String> sessionIdList)
	{
		return attachmentRepository.findBySessionIdInAndDelFlag(sessionIdList,Constant.operate.YES);
	}

	@Override
	public List<Attachment> saveAll(List<Attachment> attachmentList)
	{
		return this.attachmentRepository.saveAll(attachmentList);
	}
}
