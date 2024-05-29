package com.gdctjt.upload.upload.file;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.upload.base.minio.MinioConfig;
import com.gdctjt.upload.base.util.FileUtil;
import com.gdctjt.upload.base.util.MinioUtil;
import com.gdctjt.upload.base.util.TokenUtil;
import com.gdctjt.upload.upload.attachment.Attachment;
import com.gdctjt.upload.upload.attachment.IAttachmentService;
import com.gdctjt.upload.upload.chunk.Chunk;
import com.gdctjt.upload.upload.chunk.IChunkService;
import com.google.gson.Gson;
import io.minio.MinioClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

/**
 * 文件controller
 * 
 * @author chenguang
 * @date 2019-09-14 12:45:06
 */
@RestController
@RequestMapping("/file")
@Api(tags = { "文件模块" })
@Slf4j
public class FileController extends BaseController<File>
{
	@Autowired
	private IFileService fileService;
	@Autowired
	private IChunkService chunkService;
	@Autowired
	private IAttachmentService attachmentService;
	@Autowired
	private MinioClient minioClient;
	@Autowired
	private TokenUtil tokenUtil;
	//获取桶为public的桶名
	@Value("${minio.bucketName.public}")
	private String publicBucketName;

	@Autowired
	private MinioUtil minioUtil;

	@PostMapping("exist")
	@ApiOperation(value = "检测该文件是否已存在")
	public RestResult<?> exist(String identifier)
	{
		return fileService.exist(identifier);
	}

	@PostMapping("upload")
	@ApiOperation(value = "文件分片上传方法")
	public RestResult<Map<String, Object>> upload(Chunk chunk, String confirmFlag, String sessionId, String bucket,
			HttpServletRequest request)
	{
		MultipartFile file = chunk.getFile();
		try
		{
			byte[] bytes = file.getBytes();
			chunk.setUserId(getUserId());
			if (FileUtil.checkChunkMd5(chunk)) // 检查当前文件分块的md5值
			{
				// Path path = Paths.get(FileUtil.generatePath("data/upload", chunk));
				Path path = Paths.get(FileUtil.generatePath(FileUtil.getPath(), chunk)); // 本地测试用这个，需要在resources文件夹建目录，具体进入FileUtil.getPath()查看
				Files.write(path, bytes);// 文件写入指定路径
				chunkService.saveChunk(chunk);
				int total = chunkService.getTotalSavedChunks(chunk.getIdentifier(), chunk.getUserId(),
						chunk.getUniqueId());
				if (total == chunk.getTotalChunks()
						&& Files.list(Paths.get(FileUtil.getPath() + "/" + chunk.getIdentifier() + "/"
								+ chunk.getUserId() + "/" + chunk.getUniqueId())).count() == chunk.getTotalChunks())
				{
					String objectName = "file-" + IdUtil.simpleUUID() + "."
							+ chunk.getFileName().substring(chunk.getFileName().lastIndexOf(".") + 1);
					log.info("开始合并");
					String id = fileService.MergeAndCheck(chunk, confirmFlag, sessionId, bucket, objectName);
					log.info("结束合并");
					RestResult<Map<String, Object>> restResult = RestResult.ok(RestCode.UPLOAD_MERGE);
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("identifier", chunk.getIdentifier());
					map.put("serverFilename", objectName);
					map.put("originalFileName", chunk.getFileName());
					map.put("id", id);
					restResult.setData(map);
					return restResult;
				}
				else
				{
					return RestResult.ok(RestCode.CHUNK_UPLOAD_SUCCESS);
				}
			}
			else
			{
				return RestResult.failure(RestCode.CHUNK_DAMAGE);
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
			return RestResult.failure(RestCode.UPLOAD_FAILD);
		}
	}

	@PostMapping("rapid")
	@ApiOperation(value = "文件秒传保存")
	public RestResult<Map<String, Object>> rapidUpload(String sessionId, String confirmFlag, String identifier, String filename)
	{
		Attachment hasUploadAttachment = attachmentService.findByIdentifier(identifier);
		Attachment attachment = new Attachment();
		attachment.setCreateDate(new Date()); // 上传时间
		attachment.setFileName(hasUploadAttachment.getFileName()); // 上传后的文件名
		attachment.setFileSize(hasUploadAttachment.getFileSize()); // 文件大小
		attachment.setFileType(filename.substring(filename.lastIndexOf(".") + 1).toLowerCase()); // 文件类型
		attachment.setOriginalFileName(filename); // 原文件名
		attachment.setBucketName(hasUploadAttachment.getBucketName()); // 文件存储桶名
		attachment.setUploadTime(new Date()); // 上传时间
		attachment.setIdentifier(identifier); // 文件的md5标识
		attachment.setStatus(Constant.file.FILE_FINISHED); // 状态设置为已完成
		attachment.setSessionId(sessionId); // 相关联sessionId
		attachment.setUserId(getUserId()); // 用户Id
		attachment.setConfirmFlag(confirmFlag); // 用户确认标识
		attachmentService.saveOrUpdate(attachment); // 将文件上传信息保存到数据库
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("identifier", identifier);
		map.put("serverFilename", hasUploadAttachment.getFileName());
		map.put("originalFileName", filename);
		map.put("id", attachment.getId());
		return RestResult.ok(map);
	}

	@PostMapping(value = "mobileUpload")
	@ResponseBody
	@ApiOperation(value = "上传文件.")
	public RestResult<List<Attachment>> uploadFile(@RequestPart(value = "files") MultipartFile file,
			String sessionId, String bucket, String confirmFlag) throws Exception
	{
		List<Attachment> attachmentList = new ArrayList<>();
		String originalFileName = file.getOriginalFilename();// 文件原始名
		String suffixFileName = originalFileName.substring(originalFileName.lastIndexOf('.') + 1).toLowerCase();// 文件后缀名
		InputStream fis = file.getInputStream();
		long size = file.getSize();// 获取文件大小
		String objectName = "file-" + IdUtil.simpleUUID() + "." + suffixFileName;
		this.minioClient.putObject(bucket, objectName, fis, size, null, null, "application/octet-stream");
		Attachment attachment = new Attachment();
		attachment.setCreateDate(new Date());                                          // 上传时间
		attachment.setFileName(objectName);                                            // 上传后的文件名
		attachment.setFileSize(size);                                                  // 文件大小
		attachment.setFileType(suffixFileName);                                        // 文件类型
		attachment.setOriginalFileName(originalFileName);                              // 原文件名
		attachment.setBucketName(bucket);                                              // 文件存储桶名
		attachment.setUploadTime(new Date());                                          // 上传时间
		attachment.setStatus(Constant.file.FILE_FINISHED);                             // 状态设置为已完成
		attachment.setSessionId(sessionId);                                            // 相关联sessionId
		attachment.setUserId(getUserId());                                             // 用户Id
		attachment.setConfirmFlag(confirmFlag);                                        // 用户确认标识
		java.io.File tempFile = java.io.File.createTempFile("tmp", null);
		file.transferTo(tempFile);
		fis = new FileInputStream(tempFile);
		String md5 = FileUtil.getMD5(fis);
		attachment.setIdentifier(md5);                                				   // 文件md5值
		attachmentService.saveOrUpdate(attachment);                                    // 将文件上传信息保存到数据库
		attachmentList.add(attachment);
		return RestResult.ok(attachmentList);
	}

	@PostMapping("removeChunk")
	@ApiOperation(value = "删除正在上传的文件.")
	public RestResult<String> removeChunkFile(String identifier, String uniqueId) throws Exception
	{
		chunkService.deleteChunk(identifier, getUserId(), uniqueId);
		FileUtil.deleteChunk(FileUtil.getPath() + "/" + identifier + "/" + getUserId());
		return RestResult.ok();
	}
	
	@PostMapping(value = "/open/getPreviewUrl")
	@ResponseBody
	@ApiOperation(value = "通过附件id生成预览路径")
	public RestResult<Map<String, Object>> getOpenPreviewUrl(String dt, String sessionId, String attachmentId)
	{
		if (StrUtil.isBlank(dt) || !tokenUtil.validateKey(dt))
		{
			return RestResult.customError("token校验失败！");
		}
		else 
		{
			if(StrUtil.isBlank(attachmentId)) 
			{
				List<Attachment> listAttachment = attachmentService.findBySessionId(sessionId);
				if(!listAttachment.isEmpty()) 
				{
					attachmentId = listAttachment.get(0).getId();
				}
			}
			return this.getPreviewUrl(attachmentId);
		}
	}

	@GetMapping("/download")
	@ApiOperation(value = "下载文件.")
	public void getDownload(String id, String dt, HttpServletRequest request, HttpServletResponse response)
			throws Exception
	{
		if (StrUtil.isBlank(dt) || !tokenUtil.validateKey(dt))
		{
			RestResult<String> restResult = RestResult.failure(RestCode.IVALID_DOWNLOAD_TOKEN);
			restResult.setMsg("invalid download token");
			String json = new Gson().toJson(restResult);
			response.setContentType("application/json");
			response.setCharacterEncoding("UTF-8");
			PrintWriter writer = response.getWriter();
			writer.write(json);
			writer.flush();
			writer.close();
		}
		else
		{
			Attachment attachment = attachmentService.getOne(id); // edge和火狐支持断点下载，迅雷下载可以，使用谷歌浏览器不行,360极速浏览器不行,https://bbs.csdn.net/topics/392458532
																	// https://bbs.csdn.net/topics/392163074
			String mimeType = "application/octet-stream";
			response.setContentType(mimeType);
			String headerKey = "Content-Disposition";
			String headerValue = "attachment;filename=\""
					+ new String(attachment.getOriginalFileName().getBytes("utf-8"), "ISO8859-1") + "\"";
			response.setHeader(headerKey, headerValue);
			response.setHeader("Accept-Ranges", "bytes"); // 解析断点续传相关信息
			response.setHeader("Content-Range",
					"bytes " + 0 + "-" + (attachment.getFileSize() - 1) + "/" + attachment.getFileSize());
			long downloadSize = attachment.getFileSize();
			long startByte = 0, endByte = 0, length = 0; // 开始下载位置，结束下载位置，请求长度
			if (request.getHeader("Range") == null)
			{
				response.setHeader("Content-Length", downloadSize + "");
				length = attachment.getFileSize();
			}
			else
			{
				response.setStatus(HttpServletResponse.SC_PARTIAL_CONTENT);// 若客户端传来Range，说明之前下载了一部分，设置206状态(SC_PARTIAL_CONTENT)
				String range = request.getHeader("Range");
				range = range.substring(range.lastIndexOf("=") + 1).trim();
				String ranges[] = range.split("-");
				try
				{
					// 判断range的类型
					if (ranges.length == 1)
					{
						// 类型一：bytes=-2343
						if (range.startsWith("-"))
						{
							endByte = Long.parseLong(ranges[0]);
							length = endByte + 1; // 流长度为结束位置加1
						}
						// 类型二：bytes=2343-
						else if (range.endsWith("-"))
						{
							startByte = Long.parseLong(ranges[0]);
							length = attachment.getFileSize() - startByte;
						}
					}
					// 类型三：bytes=22-2343
					else if (ranges.length == 2)
					{
						startByte = Long.parseLong(ranges[0]);
						endByte = Long.parseLong(ranges[1]);
						length = endByte - startByte + 1;
					}

				}
				catch (NumberFormatException e)
				{
					startByte = 0;
					endByte = attachment.getFileSize() - 1;
					length = attachment.getFileSize();
				}
				response.setHeader("Content-Length", length + "");
			}
			BufferedOutputStream outputStream = null;
			InputStream in = null;
			OutputStream out = null;
			try
			{
				in = this.attachmentService.getDownloadInputStream(attachment.getBucketName(), attachment.getFileName(),
						startByte, length);
				outputStream = new BufferedOutputStream(response.getOutputStream());
				int bufLen = (int) (downloadSize < 2048 ? downloadSize : 2048); // 缓冲区大小
				byte[] buffer = new byte[bufLen];
				int num;
				int count = 0; // 当前写到客户端的大小
				out = response.getOutputStream();
				while ((num = in.read(buffer)) != -1)
				{
					outputStream.write(buffer, 0, num);
					count += num;
					if (downloadSize - count < bufLen)
					{ // 处理最后一段，计算不满缓冲区的大小
						bufLen = (int) (downloadSize - count);
						if (bufLen == 0)
						{
							break;
						}
						buffer = new byte[bufLen];
					}

				}
				outputStream.flush();
				response.flushBuffer();
			}
			catch (IOException e)
			{
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
				e.printStackTrace();
				log.info("数据被暂停或中断1");
			}
			finally
			{
				if (null != out)
				{
					try
					{
						out.close();
					}
					catch (IOException e)
					{
						e.printStackTrace();
						log.info("数据被暂停或中断2");
					}
				}
				if (null != in)
				{
					try
					{
						in.close();
					}
					catch (IOException e)
					{
						e.printStackTrace();
						log.info("数据被暂停或中断3");
					}
				}
			}
		}
	}

	@PostMapping(value = "delete")
	@ApiOperation(value = "删除文件")
	public RestResult<String> delete(String id)
	{
		Attachment attachment = attachmentService.getOne(id);
		String identifier = null;
		identifier = attachment.getIdentifier();
		int count = 0;
		count = attachmentService.countByDelFlagAndIdentifier(identifier);
		if (count >= 2) // 至少有两个关联附件依赖该文件，则不删除该文件，只删除附件信息
		{
			attachmentService.removeByIds(Arrays.asList(id));
		}
		else // 只有一个附件信息,则将文件信息、附件信息以及文件全部删除
		{
			try
			{
				this.minioClient.removeObject(attachment.getBucketName(), attachment.getFileName()); // 删除minio中的文件
				attachmentService.removeByIds(Arrays.asList(id)); // 删除附件信息
				fileService.deleteFile(identifier); // 删除文件信息
			}
			catch (Exception e)
			{
				return RestResult.failure(RestCode.REMOVE_FAILURE);
			}
		}
		return RestResult.ok();
	}

	@PostMapping(value = "deleteByIds")
	@ApiOperation(value = "删除文件列表")
	public RestResult<String> deleteByIds(@RequestBody List<String> ids)
	{
		for (String id : ids)
		{
			Attachment attachment = attachmentService.getOne(id);
			String identifier = null;
			identifier = attachment.getIdentifier();
			int count = 0;
			count = attachmentService.countByDelFlagAndIdentifier(identifier);
			if (count >= 2) // 至少有两个关联附件依赖该文件，则不删除该文件，只删除附件信息
			{
				attachmentService.removeByIds(Arrays.asList(id));
			}
			else // 只有一个附件信息,则将文件信息、附件信息以及文件全部删除
			{
				try
				{
					this.minioClient.removeObject(attachment.getBucketName(), attachment.getFileName()); // 删除minio中的文件
					attachmentService.removeByIds(Arrays.asList(id)); // 删除附件信息
					fileService.deleteFile(identifier); // 删除文件信息
				}
				catch (Exception e)
				{
					return RestResult.failure(RestCode.REMOVE_FAILURE);
				}
			}
		}
		return RestResult.ok();
	}

	@PostMapping(value = "findBySessionId")
	@ResponseBody
	@ApiOperation(value = "通过sessionId查询关联文件", notes = "根据sessionId查询关联的附件信息")
	public RestResult<List<Attachment>> findBySessionId(String sessionId)
	{
		List<Attachment> listAttachment = attachmentService.findBySessionId(sessionId);
		log.info("publicBucketName值为{}", publicBucketName);
		if(Util.blank.isNotBlank(publicBucketName))
		{
			for(Attachment attachment : listAttachment)
			{
				if(publicBucketName.equals(attachment.getBucketName()))
				{
					attachment.setIsPublic(Constant.entity.YES);
				}
			}
		}
		return RestResult.ok(listAttachment);
	}

	@GetMapping(value = "findBySessionIds")
	@ApiOperation(value = "通过sessionIds查询关联文件", notes = "根据sessionId查询关联的附件信息")
	public RestResult<List<Attachment>> findBySessionIds(String sessionIds)
	{
		String[] sessionIdArr = sessionIds.split(",");
		List<Attachment> listAttachment = new ArrayList<>();
		for(String sessionId : sessionIdArr)
		{
			List<Attachment> list = attachmentService.findBySessionId(sessionId);
			if(Util.blank.isNotBlank(list))
			{
				listAttachment.addAll(list);
			}
		}

		log.info("publicBucketName值为{}", publicBucketName);
		if(Util.blank.isNotBlank(publicBucketName))
		{
			for(Attachment attachment : listAttachment)
			{
				if(publicBucketName.equals(attachment.getBucketName()))
				{
					attachment.setIsPublic(Constant.entity.YES);
				}
			}
		}
		return RestResult.ok(listAttachment);
	}

	@PostMapping(value = "getPreviewUrl")
	@ResponseBody
	@ApiOperation(value = "通过附件id生成预览路径")
	public RestResult<Map<String, Object>> getPreviewUrl(String attachmentId)
	{
		Attachment attachment = attachmentService.getOne(attachmentId);
		if (attachment.getStatus().equals(Constant.file.FILE_FINISHED))
		{
			String url = this.fileService.getDownloadUrl(attachment, 86400); // 默认一天
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("url", this.minioUtil.replaceIntranetEndpoint(url));
			map.put("item", attachment);
			return RestResult.ok(map);
		}
		else if (attachment.getStatus().equals(Constant.file.FILE_MERGE))
		{
			return RestResult.ok(RestCode.FILE_MERGE);
		}
		else
		{
			return RestResult.ok(RestCode.FILE_DAMAGE);
		}
	}

	@PostMapping(value = "check")
	@ResponseBody
	@ApiOperation(value = "查询文件状态")
	public RestResult<String> check(String id) throws Exception
	{
		Attachment attachment = attachmentService.getOne(id);
		if (attachment.getStatus().equals(Constant.file.FILE_FINISHED))
		{
			return RestResult.ok();
		}
		else if (attachment.getStatus().equals(Constant.file.FILE_MERGE))
		{
			return RestResult.ok(RestCode.FILE_MERGE);
		}
		else
		{
			return RestResult.ok(RestCode.FILE_DAMAGE);
		}
	}

	@PostMapping(value = "confirmAttachment")
	@ResponseBody
	@ApiOperation(value = "确认文件.")
	public RestResult<String> confirmAttachment(@RequestBody List<String> ids)
	{
		attachmentService.confirmAttachment(ids);
		return RestResult.ok();
	}

	@PostMapping(value = "token")
	@ResponseBody
	@ApiOperation(value = "生成下载文件的token.")
	public RestResult<String> token()
	{
		return RestResult.ok(RestCode.OK, tokenUtil.getToken());
	}

	@PostMapping(value = "/feign/getPreviewUrlMap")
	@ApiOperation(value = "根据sessionIdList获取urlMap")
	@ApiIgnore
	public RestResult<Map<String, List<String>>> getPreviewUrlMap(@RequestBody List<String> sessionIdList)
	{
		// Map<sessionId, List<url>>
		Map<String, List<String>> urlMap = new HashMap<>();
		for(String sessionId : sessionIdList)
		{
			List<String> urlList = new ArrayList<>();
			List<Attachment> attachmentList = attachmentService.findBySessionId(sessionId);
			if(Util.blank.isNotBlank(attachmentList))
			{
				for(Attachment attachment : attachmentList)
				{
					String url = this.fileService.getDownloadUrl(attachment, 86400); // 默认一天
					urlList.add(url);
				}
				urlMap.put(sessionId, urlList);
			}
		}
		return RestResult.ok(urlMap);
	}

	@GetMapping(value = "/getPublicUrl")
	@ApiOperation(value = "获取public文件路径")
	public RestResult getPublicUrl(String id)
	{
		Attachment attachment = attachmentService.getOne(id);
		if(ObjectUtil.isEmpty(attachment)){
			return new RestResult(RestCode.FAILURE.getCode(), "文件不存在");
		}
		String url = this.fileService.getDownloadUrl(attachment, 5*60);
		return RestResult.ok(url);
	}

	@ApiOperation(value = "批量获取文件外链")
	@ApiImplicitParams({ @ApiImplicitParam(name = "idList", value = "文件id集合", required = true, paramType = "path") })
	@ApiIgnore
	@GetMapping("/batchObjectUrl/{idList}")
	public RestResult<Map<String, List<String>>> getBatchObjectUrl(@PathVariable("idList") List<String> idList)
	{
		return RestResult.success(this.attachmentService.getBatchObjectUrl(idList));
	}

	/**
	 * 获取文件外链
	 *
	 * @author zhangke
	 * @date 2021/8/14 16:48
	 * @param id 文件id
	 * @return 文件外链
	 */
	@ApiOperation(value = "获取文件外链")
	@ApiImplicitParams({ @ApiImplicitParam(name = "id", value = "文件id", required = true, paramType = "path") })
	@ApiIgnore
	@GetMapping("/objectUrl/{id}")
	public RestResult<String> getObjectUrl(@PathVariable("id") String id)
	{
		String url = this.attachmentService.getObjectUrl(id);
		return RestResult.success(this.minioUtil.replaceIntranetEndpoint(url));
	}
}
