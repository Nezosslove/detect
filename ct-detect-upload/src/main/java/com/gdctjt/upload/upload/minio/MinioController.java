package com.gdctjt.upload.upload.minio;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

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
		List<Minio> list = minioService.findBySessionId(sessionId);
		for (Minio attachment : list)
		{
			byte[] fileByte = this.minioService.getDownloadByte(attachment.getGroupNode(), attachment.getFilePath(),
					60 * 60 * 24);
			if (ArrayUtil.isNotEmpty(fileByte))
			{
				bytes.add(fileByte);
			}
		}
		return RestResult.ok(bytes);
	}
}
