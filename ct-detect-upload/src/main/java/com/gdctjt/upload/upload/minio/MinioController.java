package com.gdctjt.upload.upload.minio;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.upload.upload.attachment.Attachment;
import com.gdctjt.upload.upload.attachment.IAttachmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 附件信息controller（minio）.
 * 
 * @author yekuncai
 * @date 2019-08-19 15:35:46
 */
@Controller
@RequestMapping("/sys/at/minio")
@Api(tags = { "附件信息模块" })
public class MinioController extends BaseController<Minio>
{
	@Autowired
	private IMinioService minioService;
	@Autowired
	private IAttachmentService attachmentService;

	@ResponseBody
	@ApiOperation(value = "下载文件.")
	@GetMapping(value = "downloadBySessionId")
	public RestResult<List<byte[]>> downloadBySessionId(@RequestParam("sessionId") String sessionId)
	{
		List<byte[]> bytes = new ArrayList<>();
		if (StrUtil.isBlank(sessionId))
		{
			return RestResult.failure(bytes);
		}
		List<Attachment> list = attachmentService.getDetectAttachmentList(sessionId);
		for (Attachment attachment : list)
		{
			byte[] fileByte = this.minioService.getDownloadByte(attachment.getBucketName(), attachment.getFileName(),
					60 * 60 * 24);
			if (ArrayUtil.isNotEmpty(fileByte))
			{
				bytes.add(fileByte);
			}
		}
		return RestResult.ok(bytes);
	}

	@ResponseBody
	@ApiOperation(value = "下载文件.")
	@GetMapping(value = "downloadByAttachmentId")
	public RestResult<byte[]> downloadByAttachmentId(@RequestParam("attachmentId") String attachmentId)
	{
		byte[] fileByte = null;
		if (StrUtil.isBlank(attachmentId))
		{
			return RestResult.failure(fileByte);
		}
		Attachment attachment = attachmentService.getOne(attachmentId);
		fileByte = this.minioService.getDownloadByte(attachment.getBucketName(), attachment.getFileName(),
				60 * 60 * 24);

		return RestResult.ok(fileByte);
	}

	@ResponseBody
	@ApiOperation(value = "下载文件.")
	@GetMapping(value = "downloadBySessionIds")
	public RestResult<Map<String, List<byte[]>>> downloadBySessionIds(@RequestParam("sessionIds") List<String> sessionIds)
	{
		Map<String, List<byte[]>> map = new HashMap<>();

		if (CollectionUtil.isEmpty(sessionIds))
		{
			return RestResult.failure(map);
		}
		List<Attachment> attachmentList = attachmentService.getDetectAttachmentList(sessionIds);
		Map<String, List<Attachment>> sessionIdAttachmentListMap = attachmentList.stream().collect(Collectors.groupingBy(Attachment::getSessionId));
		for (String sessionId : sessionIdAttachmentListMap.keySet()) {
			List<Attachment> list = sessionIdAttachmentListMap.get(sessionId);
			List<byte[]> bytes = new ArrayList<>();
			for (Attachment attachment : list)
			{
				byte[] fileByte = this.minioService.getDownloadByte(attachment.getBucketName(), attachment.getFileName(), 60 * 60 * 24);
				if (ArrayUtil.isNotEmpty(fileByte))
				{
					bytes.add(fileByte);
				}
			}
			map.put(sessionId, bytes);
		}
		return RestResult.ok(map);
	}
}
