package com.gdctjt.upload.upload.attachment;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
