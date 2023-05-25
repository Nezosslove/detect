package com.gdctjt.upload.upload.attachment;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.upload.upload.file.IFileService;
import io.minio.MinioClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户头像 controller
 * 
 * @author chenguang
 *         </p>
 * @date 2020年12月25日下午4:12:52
 *       </p>
 */
@RestController
@RequestMapping("/attachment")
@Api(tags = { "文件上传模块" })
public class AttachmentController extends BaseController<Attachment>
{

	@Autowired
	private IAttachmentService attachmentService;
	@Autowired
	private MinioClient minioClient;
	@Autowired
	private IFileService fileService;

	@PostMapping("findSessionIdByAttachmentId")
	@ApiOperation(value = "查询文件.")
	public RestResult<String> findSessionIdByAttachmentId(String attachmentId) throws Exception
	{
		Attachment attachment = this.attachmentService.getOne(attachmentId);
		return RestResult.ok(attachment.getSessionId());
	}

	/**
	 * 批量保存附件信息，提供feign调用
	 * @author leiyunhong
	 * @date 2021-10-21 10:57:02
	 * @param attachmentStringList
	 */
	@PostMapping(value = "saveOrUpdateAttachmentList")
	@ApiOperation(value = "批量保存附件信息", notes = "批量保存附件信息，提供feign调用")
	public RestResult saveOrUpdateAttachmentList(String attachmentStringList)
	{
		List<Attachment> attachmentList = JSONObject.parseArray(attachmentStringList, Attachment.class);
		if (Util.blank.isNotBlank(attachmentList))
		{
			attachmentList = attachmentService.saveAll(attachmentList);
		}
		return RestResult.ok(attachmentList.get(0).getId());
	}

	@DeleteMapping(value = "deleteBySessionId")
	@ResponseBody
	@ApiOperation(value = "删除文件")
	public RestResult deleteBySessionId(String sessionId)
	{
		List<Attachment> list = attachmentService.findBySessionId(sessionId);
		for (Attachment attachment : list)
		{
			String identifier;
			identifier = attachment.getIdentifier();
			int count;
			count = attachmentService.countByDelFlagAndIdentifier(identifier);
			if (count >= 2)                                                                               // 至少有两个关联附件依赖该文件，则不删除该文件，只删除附件信息
			{
				attachmentService.remove(attachment.getId());
			}
			else                                                                                         // 只有一个附件信息,则将文件信息、附件信息以及文件全部删除
			{
				try
				{
					this.minioClient.removeObject(attachment.getBucketName(), attachment.getFileName()); // 删除minio中的文件
					attachmentService.remove(attachment.getId());                                    // 删除附件信息
					fileService.deleteFile(identifier);                                                  // 删除文件信息
				}
				catch (Exception e)
				{
					return RestResult.failure(RestCode.REMOVE_FAILURE);
				}
			}
		}
		return RestResult.ok();
	}
}
