package com.gdctjt.upload.upload.attachment;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.backstage.user.IUserFeign;
import com.gdctjt.upload.upload.avatar.Avatar;
import com.gdctjt.upload.upload.avatar.IAvatarService;
import com.gdctjt.upload.upload.file.IFileService;
import io.minio.MinioClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Base64;
import java.util.Base64.Encoder;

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

	@PostMapping("findSessionIdByAttachmentId")
	@ApiOperation(value = "查询文件.")
	public RestResult<String> findSessionIdByAttachmentId(String attachmentId) throws Exception
	{
		Attachment attachment = this.attachmentService.getOne(attachmentId);
		return RestResult.ok(attachment.getSessionId());
	}

}
